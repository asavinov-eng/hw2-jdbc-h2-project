package org.example;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.Statement;

public class DatabasePopulateService {
    public static void main(String[] args) throws Exception {
        Connection connection = Database.getInstance().getConnection();

        String sql = new String(Files.readAllBytes(Paths.get("sql/populate_db.sql")));

        Statement statement = connection.createStatement();
        statement.execute(sql);

        System.out.println("Database populated!");
    }
}