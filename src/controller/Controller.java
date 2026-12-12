package controller;

import model.Direction;
import model.SnakeGame;
import view.IViewImplementation;
import view.IGameView;
import view.IGameCanvas;
import view.IGameTimer;
import view.IRenderCallback;
import view.ITimerCallback;
import observer.IGameListener;

public final class Controller implements IGameListener, IGameView, IRenderCallback, ITimerCallback {
    private static final int TICK_DELAY = 100;
    private final SnakeGame model;
    private final IViewImplementation view;
    private IGameTimer timer;

    public Controller(SnakeGame model, IViewImplementation view) {
        this.model = model;
        this.view = view;
        this.model.register(this);
        this.view.add((IGameView) this);
        this.view.add((IRenderCallback) this);
    }

    @Override
    public void onTick() {
        model.update();
    }

    @Override
    public void onStateChanged() {
        view.refresh();
    }

    @Override
    public void onGameOver() {
        timer.stop();
        view.finish();
    }

    @Override
    public void onStartRequested() {
        launch();
    }

    @Override
    public void onRestartRequested() {
        model.reset();
        view.focus();
        launch();
    }

    private void launch() {
        view.start();
        schedule();
    }

    private void schedule() {
        timer = view.schedule(TICK_DELAY, this);
        timer.start();
    }

    @Override
    public void onExitRequested() {
        System.exit(0);
    }

    @Override
    public void onUpPressed() {
        model.change(Direction.UP);
    }

    @Override
    public void onDownPressed() {
        model.change(Direction.DOWN);
    }

    @Override
    public void onLeftPressed() {
        model.change(Direction.LEFT);
    }

    @Override
    public void onRightPressed() {
        model.change(Direction.RIGHT);
    }

    @Override
    public void delegate(IGameCanvas canvas) {
        model.inspect(new SnakeRenderer(canvas));
        model.survey(new FoodRenderer(canvas));
        model.tally(new ScoreRenderer(canvas));
    }
}