package com.rx.chpt06;

import io.reactivex.Observable;

public class Example05 {
    public static void main(String[] args) throws InterruptedException {
        Observable.range(1,100)
                .buffer(3,2)
                .subscribe(System.out::println);
        Thread.sleep(15000);
    }
}
