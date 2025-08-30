package main;

@FunctionalInterface
public interface OnTaskDoneListener {
    void onDone(String result);
}