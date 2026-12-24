package com.banking.models;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class Customer {
    private String name;
    private String accountNumber;
    private final byte[] salt = new byte[16];
    private final byte[] passwordHash;

    public Customer(String name, String accountNumber, String password) {
        this.name = name;
        this.accountNumber = accountNumber;
        new SecureRandom().nextBytes(salt);
        passwordHash = derive(password);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    private byte[] derive(String password) {
        char[] chars = password.toCharArray();
        PBEKeySpec spec = new PBEKeySpec(chars, salt, 600_000, 256);
        Arrays.fill(chars, '\0');
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("Password hashing unavailable", e);
        } finally {
            spec.clearPassword();
        }
    }

    public boolean validatePassword(String password) {
        return password != null && MessageDigest.isEqual(passwordHash, derive(password));
    }
}
