package com.rx.chpt06;

import io.reactivex.Observable;

import java.util.concurrent.TimeUnit;

public class Exp01 {
    public static void main(String[] args) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        Observable.interval(7, TimeUnit.MILLISECONDS)
                .timestamp()
                .sample(1, TimeUnit.SECONDS)
                .map(ts -> ts.time() - startTime + "ms: " + ts.value())
                .take(5)
                .subscribe(System.out::println);
        Thread.sleep(15000);
    }
}