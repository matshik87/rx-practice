package com.rx.chpt04;

public class Employee {
    private final Long id;
    private final String name;
    private final Integer salary;
    private final Double ranking;

    public Employee(Long id, String name, Integer salary, Double ranking) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.ranking = ranking;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getSalary() {
        return salary;
    }

    public Double getRanking() {
        return ranking;
    }
}
