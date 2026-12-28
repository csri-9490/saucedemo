package com.sauce.tests;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.sauce.base.BaseTest;
public class DbJdbconnectionTest extends BaseTest {
    // public static void main(String[] args) throws SQLException {
    @Test
    public void testDatabaseConnection() {
        String host = "localhost";
        String port = "3306";
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isEmpty()) {
            throw new IllegalStateException("Set the DB_PASSWORD environment variable before running this program.");
        }

        String url = "jdbc:mysql://" + host + ":" + port + "/QAdbt";
        // WebDriver driver = new ChromeDriver();
        driver.get("https://login.salesforce.com/?login=1");
        try (Connection conn = DriverManager.getConnection(url, "root", password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Employeeinfo")) {
            while (rs.next()) {
                System.out.println(rs.getString("name"));
                driver.findElement(By.xpath("//input[@id='username']")).sendKeys(rs.getString("name"));
            }

        }catch (SQLException e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
      
        
        
    }
}