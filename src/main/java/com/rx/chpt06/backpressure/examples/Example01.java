package com.rx.chpt06.backpressure.examples;

import com.rx.chpt06.backpressure.Dish;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

public class Example01 {
    public static void main(String[] args) throws InterruptedException {
        Observable<Dish> dishes = Observable.range(1, 1_000_000_00)
                .map(Dish::new);
        dishes
                .observeOn(Schedulers.computation())
                .subscribe(x -> {
            System.out.printf("Washing: %s%n", x);
            Thread.sleep(50);
        }, Throwable::printStackTrace);

        Thread.sleep(25_000);
    }
}
