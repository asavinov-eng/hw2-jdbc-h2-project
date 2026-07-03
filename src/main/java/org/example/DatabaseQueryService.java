package org.example;

import org.example.model.MaxProjectCountClient;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    public List<MaxProjectCountClient> findMaxProjectsClient() throws Exception {
        Connection connection = Database.getInstance().getConnection();

        String sql = new String(
                Files.readAllBytes(Paths.get("sql/find_max_projects_client.sql"))
        );

        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);

        List<MaxProjectCountClient> result = new ArrayList<>();

        while (rs.next()) {
            result.add(
                    new MaxProjectCountClient(
                            rs.getString("name"),
                            rs.getInt("project_count")
                    )
            );
        }

        return result;
    }

    public static void main(String[] args) throws Exception {
        DatabaseQueryService service = new DatabaseQueryService();

        List<MaxProjectCountClient> clients =
                service.findMaxProjectsClient();

        clients.forEach(System.out::println);
    }
}