package org.example;

import com.example.PasswordGenerator;

public class Main {
    public static void main(String[] args) {
        String pass = PasswordGenerator.generatePassword(15);
        System.out.println("Мій новий пароль: " + pass);
    }
}   