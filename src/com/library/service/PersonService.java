
package com.library.service;

import com.library.entity.Person;

public class PersonService {

    public void displayPersonDetails(Person person) {

        if (person == null) {
            throw new IllegalArgumentException(
                    "Person cannot be null."
            );
        }

        System.out.println("\n========== PERSON DETAILS ==========");
        System.out.println("Name: " + person.getName());
        System.out.println("Email: " + person.getEmail());
        System.out.println("Phone: " + person.getPhone());
        System.out.println("Role: " + person.getRole());
        System.out.println("====================================");
    }
}
