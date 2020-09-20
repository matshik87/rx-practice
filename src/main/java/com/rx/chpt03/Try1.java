package com.rx.chpt03;

import io.reactivex.rxjava3.core.Observable;

public class Try1 {
    public static void main(String[] args) {
        Observable<Integer> number = Observable.create(src -> {
            try {
                src.onNext(11);
                src.onNext(12);
                src.onNext(13);
                src.onNext(14);
                src.onNext(15);
                src.onComplete();
            } catch (Exception ex) {
                src.onError(ex);
            }
        });

        number.subscribe(Try1::consume, Try1::consumeEx, Try1::end);
    }

    private static void consume(Integer value) {
        System.out.println(value);
    }

    private static void consumeEx(Throwable th) {
        System.err.println(th.getMessage());
    }

    private static void end() {
        System.out.println("Koniec");
    }
}
