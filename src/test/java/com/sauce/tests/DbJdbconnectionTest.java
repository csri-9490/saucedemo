package com.sauce.tests;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.sauce.base.BaseTest;

public class DbJdbconnectionTest extends BaseTest {

    @Test
    public void testDatabaseConnection() throws SQLException {
        String host = "localhost";
        String port = "3306";
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isEmpty()) {
            throw new IllegalStateException("Set the DB_PASSWORD environment variable before running this test.");
        }

        String url = "jdbc:mysql://" + host + ":" + port + "/QAdbt";
        getDriver().get("https://login.salesforce.com/?login=1");
        try (Connection conn = DriverManager.getConnection(url, "root", password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Employeeinfo")) {
            while (rs.next()) {
                System.out.println(rs.getString("name"));
                getDriver().findElement(By.xpath("//input[@id='username']")).sendKeys(rs.getString("name"));
            }
        }
    }
}