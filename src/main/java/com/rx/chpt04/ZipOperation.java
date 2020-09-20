package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class ZipOperation {
    public static void main(String[] args) throws InterruptedException {
        Observable<String> values = Observable.just("Marek","Franek","Pranek","Stanek");
        Observable.interval(100, TimeUnit.MILLISECONDS).zipWith(values, (l,s) -> s+l)
                .subscribe(System.out::println);

        Thread.sleep(5000);
    }
}
