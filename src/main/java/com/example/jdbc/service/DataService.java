package com.example.jdbc.service;

import com.example.jdbc.dao.DepartmentDao;
import com.example.jdbc.dao.PersonDao;
import com.example.jdbc.model.Department;
import com.example.jdbc.model.Person;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class DataService {
    private final DepartmentDao departmentDao;
    private final PersonDao personDao;

    public DataService(Connection connection) {
        this.departmentDao = new DepartmentDao(connection);
        this.personDao = new PersonDao(connection);
    }

    public void seed() throws SQLException {
        int engineeringId = departmentDao.save("Engineering");
        int operationsId = departmentDao.save("Operations");
        personDao.save("Phill Test", "Phill12@gmail.com", engineeringId);
        personDao.save("John Peter", "JohnPeter12@gmail.com", engineeringId);
        personDao.save("Don Tim", "DonTim@gmail.com", operationsId);
    }

    public Map<String, List<Person>> loadDirectory() throws SQLException {
        return departmentDao.findAll().stream()
            .collect(Collectors.toMap(Department::getName, department -> {
                try {
                    return personDao.findByDepartmentName(department.getName());
                } catch (SQLException exception) {
                    throw new RuntimeException(exception);
                }
            }));
    }

    public List<Person> findContacts(String departmentName) throws SQLException {
        return personDao.findByDepartmentName(departmentName);
    }
}
