package com.rx.chpt06;

import io.reactivex.Observable;

import java.util.concurrent.TimeUnit;

public class Exmaple03 {
    public static void main(String[] args) throws InterruptedException {
        Observable<String> variousNames = Observable.just("Mary", "Patricia", "Linda",
                "Barbara",
                "Elizabeth", "Jennifer", "Maria", "Susan",
                "Margaret", "Dorothy");
        Observable<Long> absoluteMillis = Observable.just(0.1, 0.6, 0.9,3.3, 3.4, 3.5, 3.6,4.4, 4.8)
                .map(d -> (long)(d * 1_000));

        Observable<String> delayedNames = variousNames.zipWith(absoluteMillis, (name, delay) -> Observable.just(name).delay(delay, TimeUnit.MILLISECONDS))
                .flatMap(o -> o);

        delayedNames
                .throttleFirst(1, TimeUnit.SECONDS)
                .subscribe(System.out::println);

        Thread.sleep(25000);
    }
}
