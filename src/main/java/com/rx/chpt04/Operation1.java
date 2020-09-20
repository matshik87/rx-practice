package com.rx.chpt04;

import io.reactivex.rxjava3.core.Observable;

import java.util.Comparator;
import java.util.List;

public class Operation1 {
    public static void main(String[] args) {
        Observable<Employee> employees = Observable.just(
                new Employee(1L, "Marco Polo", 6000, 5.6D),
                new Employee(2L, "Alexa", 60000, 4.2D),
                new Employee(3L, "Me", 600, 2.2D),
                new Employee(4L, "Mieszko I", 40000, 5.1D),
                new Employee(5L, "Helmut", 66666, 7.1D),
                new Employee(6L, "Mamba", 75000, 6.5D),
                new Employee(7L, "DnD", 55000, 5.5D)
        );
        employees.filter(Operation1::higher)
                .sorted(Comparator.comparingDouble(Employee::getRanking).reversed())
                .map(Employee::getName)
                .take(5)
                .toList()
                .subscribe(System.out::println);

        List<Integer> expenses = List.of(200, 500, 300340, 129, 234, 999, 1030, 3400, 890, 996, 789);
        int month = 1;
        Observable<Integer> expensesObs = Observable.fromIterable(expenses);
        expensesObs.zipWith(Observable.range(1, month), (exp, nbr) -> exp)
                .scan(0, Integer::sum)
                .last(0)
                .subscribe(System.out::println);
    }

    private static boolean higher(Employee emp) {
        return emp.getRanking() > 5.2D;
    }
}
