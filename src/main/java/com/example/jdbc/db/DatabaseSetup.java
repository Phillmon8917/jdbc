package com.example.jdbc.db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class DatabaseSetup {
    private DatabaseSetup() {
    }

    public static void initialize(Connection connection) throws SQLException {
        createSchema(connection);
        createProcedures(connection);
    }

    private static void createSchema(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS department (id SERIAL PRIMARY KEY, name TEXT UNIQUE NOT NULL)");
            statement.executeUpdate("CREATE TABLE IF NOT EXISTS person (id SERIAL PRIMARY KEY, name TEXT NOT NULL, email TEXT UNIQUE NOT NULL, department_id INT REFERENCES department(id))");
        }
    }

    private static void createProcedures(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("CREATE OR REPLACE FUNCTION create_department(department_name TEXT) RETURNS INT AS $$ DECLARE result INT; BEGIN INSERT INTO department(name) VALUES (department_name) ON CONFLICT (name) DO UPDATE SET name=EXCLUDED.name RETURNING id INTO result; RETURN result; END; $$ LANGUAGE plpgsql");
            statement.executeUpdate("CREATE OR REPLACE FUNCTION create_person(person_name TEXT, person_email TEXT, dept_id INT) RETURNS INT AS $$ DECLARE result INT; BEGIN INSERT INTO person(name,email,department_id) VALUES (person_name, person_email, dept_id) RETURNING id INTO result; RETURN result; END; $$ LANGUAGE plpgsql");
            statement.executeUpdate("CREATE OR REPLACE FUNCTION get_persons_by_department(department_name TEXT) RETURNS TABLE(id INT, name TEXT, email TEXT, department_id INT) AS $$ BEGIN RETURN QUERY SELECT p.id,p.name,p.email,p.department_id FROM person p JOIN department d ON p.department_id=d.id WHERE d.name=department_name; END; $$ LANGUAGE plpgsql");
        }
    }
}
