package domain;

public interface GameListener {
    void onAdvance();
    void onEnd();
    void onWin();
}