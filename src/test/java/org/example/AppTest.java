package org.example;


import net.datafaker.Faker;

public class AppTest {
    Faker faker = new Faker();
public void testGenerateFullName() {
    String fullName = faker.name().fullName();
    System.out.println("Full Name : " + fullName);
}
public void testGenerateAddress() {
    String address = faker.address().fullAddress();
    System.out.println("Address: " + faker.address().fullAddress());
}

}

