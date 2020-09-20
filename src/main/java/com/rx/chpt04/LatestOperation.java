package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class LatestOperation {
    public static void main(String[] args) throws InterruptedException {
        Observable<String> values = Observable.just("Marek","Franek","Pranek","Stanek").zipWith(Observable.interval(200L, TimeUnit.MILLISECONDS), (s,l)-> s);
        Observable.combineLatest(values, Observable.interval(100, TimeUnit.MILLISECONDS), (s,l)-> s+l)
                .subscribe(System.out::println);

        Thread.sleep(7500);
    }
}
