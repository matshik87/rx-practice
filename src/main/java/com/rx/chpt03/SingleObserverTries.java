package com.rx.chpt03;

import io.reactivex.rxjava3.core.Observable;

public class SingleObserverTries {
    public static void main(String[] args) {
        Observable<String> source = Observable.just("Marko", "Polo", "Król", "Disco", "Polo");

        source.first("Bruuuuuuum")
                .subscribe(System.out::println);

        //Maybe
        Observable<String> src2 = Observable.empty();
        src2.firstElement().subscribe(System.out::println, Throwable::printStackTrace, () -> System.out.println("Done - Maybe"));
    }
}
