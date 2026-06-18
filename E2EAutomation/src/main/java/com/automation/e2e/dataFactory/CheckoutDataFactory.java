package com.automation.e2e.dataFactory;

import com.github.javafaker.Faker;

import static com.automation.e2e.utils.Constants.EMAIL_DOMAIN;

public class CheckoutDataFactory {
    private static final Faker faker = new Faker();
    public static String generateFirstName() {
        return faker.name().firstName();
    }
    public static String generateLastName() {
        return faker.name().lastName();
    }
    public static String generateZipCode() {return faker.number().digits(5);
    }

}
