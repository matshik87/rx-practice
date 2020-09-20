package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

import java.util.concurrent.TimeUnit;

public class Operations02 {
    public static void main(String[] args) throws InterruptedException {
        Observable<String> names1 = Observable.interval(100L, TimeUnit.MILLISECONDS).zipWith(Observable.just("Marko", "Margot"), (l, v)-> v);
        Observable<String> names2 = Observable.interval(50L, TimeUnit.MILLISECONDS).zipWith(Observable.just("Sumo", "Judo", "Billard bat"), (l,v)->v);

        //co wpadnie to leci do downstream'a
        Observable.merge(names1, names2)
                .subscribe(e -> System.out.printf("Rec1: %s%n", e));

        System.out.println("New");
        //wyczerpywanie źródeł po kolei
        Observable.concat(names1, names2)
                .subscribe(e -> System.out.printf("Rec2: %s%n", e));

        Thread.sleep(5000L);
    }
}
