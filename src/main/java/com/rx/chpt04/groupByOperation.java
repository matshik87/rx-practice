package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

public class groupByOperation {
    public static void main(String[] args) throws InterruptedException {
        Observable<Employee> employees = Observable.just(
                new Employee(1L, "Marco Polo", 6000, 5.6D),
                new Employee(2L, "Alexa", 60000, 4.2D),
                new Employee(3L, "Me", 600, 2.2D),
                new Employee(4L, "Mieszko I", 40000, 5.6D),
                new Employee(5L, "Helmut", 66666, 2.2D),
                new Employee(6L, "Mamba", 75000, 4.2D),
                new Employee(8L, "Bronek", 80000, 7.1D),
                new Employee(7L, "DnD", 55000, 5.6D)
        );

        employees.groupBy(Employee::getRanking).flatMapSingle(e -> e.toMultimap(Employee::getRanking, Employee::getName))
                .subscribe(System.out::println);
        Thread.sleep(5000);
    }
}
