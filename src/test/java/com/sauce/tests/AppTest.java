package com.sauce.tests;

import org.testng.annotations.Test;

import com.sauce.base.BaseTest;

public class AppTest extends BaseTest {


    @Test
    public void shouldOpenSauceDemo() {
        driver.get().get("https://www.saucedemo.com/");
    }

  
}