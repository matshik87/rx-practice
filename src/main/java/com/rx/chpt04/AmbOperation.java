package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class AmbOperation {
    public static void main(String[] args) throws InterruptedException {
        Observable<String> obs1 = Observable.interval(1, TimeUnit.SECONDS).map(e -> "Obs1: "+ e);
        Observable<String> obs2 = Observable.interval(100, TimeUnit.MILLISECONDS).map(e -> "Obs2: "+ e);

        Observable.amb(List.of(obs1, obs2))
                .subscribe(System.out::println);
        Thread.sleep(3500);
    }
}
