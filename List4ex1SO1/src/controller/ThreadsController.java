package controller;

public class ThreadsController extends Thread {

    public ThreadsController() {}

    @Override
    public void run() {
        System.out.println((int)threadId());
    }
}
