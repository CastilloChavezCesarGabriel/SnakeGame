package core;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public final class ObjectGraph {
    private static final List<String> PROJECT = List.of("domain.", "application.", "infrastructure.", "presentation.", "core.");
    private static final List<String> PLATFORM = List.of("java.", "javax.", "jdk.", "sun.", "com.sun.");
    private static final String PACKAGE = ".";
    private static final String LAMBDA = "$$";
    private static final String LAMBDA_LABEL = " lambda";
    private static final String ARROW = " -> ";
    private final List<Object> roots;

    public ObjectGraph(List<Object> roots) {
        this.roots = roots;
    }

    public List<String> trace() throws IllegalAccessException {
        List<Object> objects = discover();
        List<List<Integer>> edges = connect(objects);
        DirectedGraph graph = new DirectedGraph(edges);
        Set<String> cycles = new TreeSet<>();
        for (Set<Integer> component : graph.group()) {
            for (int node : component) {
                List<Integer> cycle = graph.close(node, component);
                cycles.add(describe(cycle, objects));
            }
        }

        return new ArrayList<>(cycles);
    }

    private List<Object> discover() throws IllegalAccessException {
        IdentityHashMap<Object, Boolean> seen = new IdentityHashMap<>();
        Deque<Object> pending = new ArrayDeque<>(roots);
        List<Object> objects = new ArrayList<>();
        while (!pending.isEmpty()) {
            Object value = pending.removeFirst();
            if (seen.put(value, true) != null) {
                continue;
            }

            if (isWired(value)) {
                objects.add(value);
            }

            List<Object> contents = open(value);
            pending.addAll(contents);
        }

        return objects;
    }

    private List<List<Integer>> connect(List<Object> objects) throws IllegalAccessException {
        IdentityHashMap<Object, Integer> indices = new IdentityHashMap<>();
        for (int index = 0; index < objects.size(); index++) {
            indices.put(objects.get(index), index);
        }

        List<List<Integer>> edges = new ArrayList<>();
        for (Object owner : objects) {
            List<Integer> targets = new ArrayList<>();
            for (Object held : hold(owner)) {
                int target = indices.get(held);
                if (!targets.contains(target)) {
                    targets.add(target);
                }
            }

            edges.add(targets);
        }

        return edges;
    }

    private List<Object> hold(Object owner) throws IllegalAccessException {
        List<Object> held = new ArrayList<>();
        for (Object value : read(owner)) {
            keep(value, held);
        }

        return held;
    }

    private void keep(Object value, List<Object> held) {
        if (isWired(value)) {
            held.add(value);
            return;
        }

        if (isContainer(value)) {
            for (Object element : unpack(value)) {
                keep(element, held);
            }
        }
    }

    private List<Object> open(Object value) throws IllegalAccessException {
        if (isContainer(value)) {
            return unpack(value);
        }

        return read(value);
    }

    private List<Object> read(Object value) throws IllegalAccessException {
        List<Object> values = new ArrayList<>();
        Class<?> type = value.getClass();
        while (type != null && !isPlatform(type)) {
            for (Field field : type.getDeclaredFields()) {
                if (!Modifier.isStatic(field.getModifiers()) && !field.getType().isPrimitive()) {
                    field.setAccessible(true);
                    Object content = field.get(value);
                    if (content != null) {
                        values.add(content);
                    }
                }
            }

            type = type.getSuperclass();
        }

        return values;
    }

    private List<Object> unpack(Object value) {
        List<Object> elements = new ArrayList<>();
        if (value instanceof Collection<?> collection) {
            elements.addAll(collection);
        }

        if (value instanceof Map<?, ?> map) {
            elements.addAll(map.keySet());
            elements.addAll(map.values());
        }

        if (value instanceof Object[] array) {
            elements.addAll(Arrays.asList(array));
        }

        elements.removeAll(Collections.singleton(null));
        return elements;
    }

    private boolean isPlatform(Class<?> type) {
        for (String prefix : PLATFORM) {
            if (type.getName().startsWith(prefix)) {
                return true;
            }
        }

        return false;
    }

    private boolean isContainer(Object value) {
        return value instanceof Collection<?> || value instanceof Map<?, ?> || value instanceof Object[];
    }

    private boolean isWired(Object value) {
        for (String prefix : PROJECT) {
            if (value.getClass().getName().startsWith(prefix)) {
                return true;
            }
        }

        return false;
    }

    private String describe(List<Integer> cycle, List<Object> objects) {
        List<String> labels = new ArrayList<>();
        for (int node : cycle) {
            labels.add(label(objects.get(node)));
        }

        String firstLabel = Collections.min(labels);
        int first = labels.indexOf(firstLabel);
        List<String> rotated = new ArrayList<>(labels.subList(first, labels.size()));
        rotated.addAll(labels.subList(0, first));
        rotated.add(rotated.getFirst());
        return String.join(ARROW, rotated);
    }

    private String label(Object value) {
        String qualified = value.getClass().getName();
        String name = qualified.substring(qualified.lastIndexOf(PACKAGE) + 1);
        if (name.contains(LAMBDA)) {
            return name.substring(0, name.indexOf(LAMBDA)) + LAMBDA_LABEL;
        }

        return name;
    }
}