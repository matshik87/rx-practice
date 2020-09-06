package com.rx.chpt06;

import io.reactivex.Observable;

import java.util.Random;
import java.util.stream.Collectors;

public class Example06 {
    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        Observable.just(random.nextGaussian())
                .repeat(10000)
                .buffer(100, 1)
                .map(list -> list.stream().collect(Collectors.averagingDouble(x->x)))
                .subscribe(System.out::println);

        Thread.sleep(15000);
    }
}
