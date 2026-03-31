package com.simple.calculator;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculationTest extends BaseTest {

    @Test
    public void addShouldSucceed() {
        driver.findElement(By.id("com.google.android.calculator:id/digit_9")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/op_add")).click();

        driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

        String result = driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText();
        Assert.assertEquals(result, "120");
        takeScreenshot();

    }

    @Test
    public void subShouldSucceed() {
        driver.findElement(By.id("com.google.android.calculator:id/digit_9")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/op_sub")).click();

        driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

        String result = driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText();
        Assert.assertEquals(result, "60");
        takeScreenshot();
    }

    @Test
    public void multiShouldSucceed() {
        driver.findElement(By.id("com.google.android.calculator:id/digit_9")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/op_mul")).click();

        driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

        String result = driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText();
        Assert.assertEquals(result, "2700");
        takeScreenshot();
    }

    @Test
    public void divShouldSucceed() {
        driver.findElement(By.id("com.google.android.calculator:id/digit_9")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/op_div")).click();

        driver.findElement(By.id("com.google.android.calculator:id/digit_3")).click();
        driver.findElement(By.id("com.google.android.calculator:id/digit_0")).click();

        driver.findElement(By.id("com.google.android.calculator:id/eq")).click();

        String result = driver.findElement(By.id("com.google.android.calculator:id/result_final")).getText();
        Assert.assertEquals(result, "3");
        takeScreenshot();
    }


}