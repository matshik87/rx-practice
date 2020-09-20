package com.rx.chpt02;

import io.reactivex.rxjava3.core.Observable;

public class HiRxJava {
    public static void main(String[] args) {
        Observable<String> source = Observable.create(s -> {
            s.onNext("Hello");
            s.onNext("RxJava");
            s.onNext("From Main");
            s.onComplete();
        });

        source.subscribe(e -> System.out.println("Observer1 - received: " + e), Throwable::printStackTrace, () -> System.out.println("Observer1 - all finished"));
        source.subscribe(e -> System.out.println("Observer2 - received: " + e), Throwable::printStackTrace, () -> System.out.println("Observer2 - all finished"));
        source.subscribe(e -> System.out.println("Observer3 - received: " + e), Throwable::printStackTrace, () -> System.out.println("Observer3 - all finished"));
    }
}
