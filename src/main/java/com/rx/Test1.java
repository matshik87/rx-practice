package com.rx;

import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.schedulers.Schedulers;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class Test1 {
    public static void main(String[] args) throws InterruptedException {
        Observable.interval(100, TimeUnit.MILLISECONDS)
                .zipWith(Observable.range(0, 9999), (v1, v2) -> v1 + ":" + v2)
                .subscribeOn(Schedulers.computation())
                .window(10, TimeUnit.SECONDS)
                .flatMap(obj -> obj.reduceWith(HashSet<Pair>::new, (list, str)-> { list.add(new Pair(str)); return list;}).toObservable())
//                .distinct()
                .subscribe(System.out::println);
        Thread.sleep(55000);

    }

    private static List<Long> add(List<Long> list, Long l) {
        return list;
    }

    private static class Pair {
        private Long fst;
        private Long last;

        public Pair(String str) {
            String[] args = str.split(":");
            this.fst = Long.parseLong(args[0]);
            this.last = Long.parseLong(args[1]);
        }

        public Long getFst() {
            return fst;
        }

        public Long getLast() {
            return last;
        }

        @Override
        public int hashCode() {
            return Objects.hash(fst, last);
        }

        @Override
        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }

            if (!(obj instanceof Pair)) {
                return false;
            }

            Pair pair = (Pair) obj;
            return (last % 3 == 0 && pair.last % 3 == 0) || (last % 5 == 0 && pair.last % 5 == 0) || (last % 4 == 0 && pair.last % 4 == 0);
        }

        @Override
        public String toString() {
            return String.format("%s:%s", fst,last);
        }
    }
}
