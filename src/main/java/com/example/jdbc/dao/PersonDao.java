package com.example.jdbc.dao;

import com.example.jdbc.mapper.RowMapper;
import com.example.jdbc.model.Person;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public final class PersonDao {
    private final Connection connection;
    private final RowMapper<Person> mapper = resultSet -> new Person(resultSet.getInt("id"), resultSet.getString("name"), resultSet.getString("email"), resultSet.getInt("department_id"));

    public PersonDao(Connection connection) {
        this.connection = connection;
    }

    public int save(String name, String email, int departmentId) throws SQLException {
        try (CallableStatement statement = connection.prepareCall("{ ? = call create_person(?,?,?) }")) {
            statement.registerOutParameter(1, Types.INTEGER);
            statement.setString(2, name);
            statement.setString(3, email);
            statement.setInt(4, departmentId);
            statement.execute();
            return statement.getInt(1);
        }
    }

    public List<Person> findByDepartmentName(String departmentName) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT id,name,email,department_id FROM get_persons_by_department(?)")) {
            statement.setString(1, departmentName);
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Person> persons = new ArrayList<>();
                while (resultSet.next()) {
                    persons.add(mapper.map(resultSet));
                }
                return persons;
            }
        }
    }
}
