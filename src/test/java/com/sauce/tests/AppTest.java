package com.sauce.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.sauce.base.BaseTest;

public class AppTest extends BaseTest {


    @Test
    public void shouldOpenSauceDemo() {
         String actualTitle = getDriver().getTitle();

        Assert.assertEquals(actualTitle, "Swag Labs");
    }

  
}