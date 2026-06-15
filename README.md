# JDBC Project

## Getting Started

1. Install Java 17 and Maven.
2. Open the project root in your terminal:
   ```bash
   cd project file path
   ```
3. Update database connection settings in `src/main/java/com/example/jdbc/config/DatabaseConfig.java`:
   - `URL`
   - `USERNAME`
   - `PASSWORD`

## Build

Run the Maven build:

```bash
mvn clean package
```

## Run

Start the app with Maven:

```bash
mvn exec:java -Dexec.mainClass="com.example.jdbc.App"
```

If `exec-maven-plugin` is not configured, run the compiled classes directly after packaging:

```bash
mvn package
java -cp target/classes;path\to\postgresql-42.6.0.jar com.example.jdbc.App
```

