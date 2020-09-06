package com.rx.chpt06.backpressure.examples;

import com.rx.chpt06.backpressure.Dish;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

import java.util.concurrent.TimeUnit;

public class Example1a {
    public static void main(String[] args) throws InterruptedException {
        Observable<Dish> dishes = Observable.create(subscriber -> {
            for (int i = 0; i < 1_000_000_000; i++) {
                subscriber.onNext(new Dish(i));
            }
            subscriber.onComplete();
        });
        dishes
                .toFlowable(BackpressureStrategy.BUFFER)
                .onBackpressureBuffer(256, () -> System.out.println("Buffer overflow"))
                .subscribeOn(Schedulers.computation())
                .window(2, TimeUnit.SECONDS)
                .subscribe(list -> list.forEach(Example1a::process), Throwable::printStackTrace);

        Thread.sleep(25_000);
    }

    public static void process(Dish dish) throws InterruptedException {
        System.out.printf("Washing: %s%n", dish);
        Thread.sleep(50);
    }
}
