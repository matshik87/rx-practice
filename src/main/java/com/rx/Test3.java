package com.rx;

import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

import java.util.HashSet;
import java.util.concurrent.TimeUnit;

public class Test3 {
    public static void main(String[] args) throws InterruptedException {
        Observable<Long> longObservable = Observable.create(source -> {
            Observable.interval(100, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).subscribe(source::onNext);
        });

        longObservable
                .toFlowable(BackpressureStrategy.MISSING).onBackpressureDrop()
                .window(4, TimeUnit.SECONDS)
                .subscribeOn(Schedulers.computation())
                .flatMap(observables -> observables.reduceWith(HashSet<Long>::new, (set, item) -> {
                    set.add(item);
                    return set;
                }).toFlowable())
                .subscribe(System.out::println);
        Thread.sleep(25000);
    }
}
