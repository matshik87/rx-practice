package com.rx.chpt03;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;

import java.util.concurrent.TimeUnit;

public class DisposableTries {

    public static void main(String[] args) throws InterruptedException {
        Observable<Long> src = Observable.interval(100, TimeUnit.MILLISECONDS);


        //first
        Disposable handler = src.subscribe(i -> System.out.println("Fst: "+i));

        src.subscribe(i -> System.out.println("Snd: "+i));
        Thread.sleep(2500);
        handler.dispose();
        Thread.sleep(5000);
    }
}
