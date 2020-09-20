package com.rx.chpt03;

import io.reactivex.rxjava3.core.Observable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class CreateThatShit {
    public static void main(String[] args) throws InterruptedException {
        Observable<String> obserStr = Observable.fromIterable(Arrays.asList("Marko","Polo","Krol","Polszy"));
        obserStr.subscribe(System.out::println);

        Observable<Integer> longObservable = Observable.range(3, 10);
        longObservable.subscribe(System.out::println);

        Observable<Long> interwals = Observable.defer(() -> Observable.interval(100, TimeUnit.MILLISECONDS));
        interwals.take(20).subscribe(System.out::println);

        Thread.sleep(5000L);

        List<String> persons = new ArrayList<>(Arrays.asList("MArk", "Jubran"));
        Observable<String> stringi = Observable.defer(() -> Observable.fromIterable(persons));
        stringi.subscribe(System.out::println);

        persons.add("Nesli");

        stringi.subscribe(System.out::println);
    }
}
