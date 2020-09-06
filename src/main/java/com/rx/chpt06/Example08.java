package com.rx.chpt06;

import io.reactivex.Observable;

import java.util.concurrent.TimeUnit;

public class Example08 {
    public static void main(String[] args) throws InterruptedException {
        Observable.interval(10, TimeUnit.MILLISECONDS)
                .window(1, TimeUnit.SECONDS)
                .flatMap(list -> list.count().toObservable())
                .subscribe(System.out::println);

        Thread.sleep(15000);
    }
}
