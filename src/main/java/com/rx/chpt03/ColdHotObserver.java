package com.rx.chpt03;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class ColdHotObserver {
    public static void main(String[] args) throws InterruptedException {
        Observable<Long> coldSource = Observable.interval(100L, TimeUnit.MILLISECONDS)
                .publish().autoConnect();

        coldSource.subscribe(i-> System.out.println("Witam1: "+ i));
        Thread.sleep(400L);
        coldSource.subscribe(i-> System.out.println("Witam2: "+ i));

        Thread.sleep(7000L);
    }
}
