package com.rx.chpt01;

public class Exampla {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Main thread");
        Thread th = new Thread(() -> new Exampla().runAsynch(new CallBack()));
        th.start();
        Thread.sleep(2000);
        System.out.println("Main: onExit");
    }

    void runAsynch(CallBack callBack) {
        System.out.println("Runnint at: " + Thread.currentThread().getName());
        sleep(1000);
        callBack.run();
        System.out.println("Koniec");
    }

    public void sleep(long time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private static class CallBack {
        public void run() {
            System.out.println("Done Amigo!s");
        }
    }
}
