package com.rx;

import io.reactivex.Observable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Test2 {
    public static void main(String[] args) {
        Observable.fromCallable(Test2::list)
                .window(1, TimeUnit.SECONDS)
                .map(items -> items.reduceWith(HashSet<String>::new, (set, list)-> {set.addAll(list); return set;}))
        .subscribe(System.out::println);
    }

    private static List<String> list() {
        return new ArrayList<>();
    }
}
