package com.example.jdbc.dao;

import com.example.jdbc.mapper.RowMapper;
import com.example.jdbc.model.Department;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public final class DepartmentDao {
    private final Connection connection;
    private final RowMapper<Department> mapper = resultSet -> new Department(resultSet.getInt("id"), resultSet.getString("name"));

    public DepartmentDao(Connection connection) {
        this.connection = connection;
    }

    public int save(String name) throws SQLException {
        try (CallableStatement statement = connection.prepareCall("{ ? = call create_department(?) }")) {
            statement.registerOutParameter(1, Types.INTEGER);
            statement.setString(2, name);
            statement.execute();
            return statement.getInt(1);
        }
    }

    public List<Department> findAll() throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT id,name FROM department")) {
            try (ResultSet resultSet = statement.executeQuery()) {
                List<Department> departments = new ArrayList<>();
                while (resultSet.next()) {
                    departments.add(mapper.map(resultSet));
                }
                return departments;
            }
        }
    }
}
