package com.rx.chpt06;

import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

public class Example04 {
    public static void main(String[] args) throws InterruptedException {
        Observable.range(1, 50)
                .buffer(3)
                .subscribeOn(Schedulers.computation())
//                .flatMap(list -> Observable.just(list.stream().reduce(0, (v1, v2) -> v1 + v2)))
                .subscribe(System.out::println);
        Thread.sleep(15000);
    }
}
