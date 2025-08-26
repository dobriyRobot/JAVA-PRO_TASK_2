package org.semennikov.common;

public class Employee {
    private String name;
    private Integer age;
    private String jobPosition;

    public Employee(String name, Integer age, String jobPosition) {
        this.name = name;
        this.age = age;
        this.jobPosition = jobPosition;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getJobPosition() {
        return jobPosition;
    }

    public void setJobPosition(String jobPosition) {
        this.jobPosition = jobPosition;
    }
}
