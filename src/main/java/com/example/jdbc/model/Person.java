package com.example.jdbc.model;

public final class Person {
    private final int id;
    private final String name;
    private final String email;
    private final int departmentId;

    public Person(int id, String name, String email, int departmentId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.departmentId = departmentId;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getDepartmentId() {
        return departmentId;
    }
}
