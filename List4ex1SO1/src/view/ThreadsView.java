package view;

import controller.ThreadsController;

public class ThreadsView {
    public static void main(String[] args) {
        for (byte i = 0; i < 5; i++) {
            Thread t = new ThreadsController();
            t.start();
        }
    }
}
