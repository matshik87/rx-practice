package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

public class Operation{
    public static void main(String[] args) {
        Observable.just(12, 5, 35, 0, 98, 26)
                .filter(i -> i > 20)
                .sorted()
                .subscribe(i -> System.out.printf("Number: %d%n", i));
    }
}
