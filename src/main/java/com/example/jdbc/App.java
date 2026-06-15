package com.example.jdbc;

import com.example.jdbc.config.DatabaseConfig;
import com.example.jdbc.db.DatabaseSetup;
import com.example.jdbc.model.Person;
import com.example.jdbc.service.DataService;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public final class App {
    public static void main(String[] args) throws SQLException {
        try (Connection connection = DatabaseConfig.openConnection()) {
            DatabaseSetup.initialize(connection);

            DataService service = new DataService(connection);
            service.seed();

            Map<String, List<Person>> directory = service.loadDirectory();
            directory.forEach((department, people) -> System.out.println(department + " -> " + people.stream().map(Person::getName).sorted().toList()));
            
            List<Person> engineering = service.findContacts("Engineering");
            System.out.println("Engineering contacts: " + engineering.stream().map(person -> person.getName() + "<" + person.getEmail() + ">" ).sorted().toList());
        }
    }
}
