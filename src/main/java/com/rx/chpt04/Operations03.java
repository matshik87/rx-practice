package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.schedulers.Schedulers;

import java.util.List;

public class Operations03 {
    public static void main(String[] args) throws InterruptedException {
        List<String> strings = List.of("Witaj", "W", "Krolestwie", "bez", "krola");
        Observable.fromIterable(strings)
                .flatMap(i -> Observable.fromArray(i.split("")))
                .subscribe(System.out::println);

        Thread.sleep(7500);
        System.out.println("nowe\n");
        Observable.fromIterable(strings)
                .subscribeOn(Schedulers.computation())
                .subscribe(System.out::println);
        Thread.sleep(7500);
    }
}
