package com.asymetric.encrypt;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

import javax.xml.bind.DatatypeConverter;

public class Asymmetric {
    private static final String RSA = "RSA";

    // Gerando chave publica e privada usando algoritmo RSA
    public static KeyPair generateRSAKeyPair() throws NoSuchAlgorithmException {
        SecureRandom secureRandom = new SecureRandom();
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(RSA);
        keyPairGenerator.initialize(2048, secureRandom);
        return keyPairGenerator.generateKeyPair();
    }
    
    // Teste
    public static void main(String[] args) throws NoSuchAlgorithmException {
        KeyPair keyPair = generateRSAKeyPair();
        System.out.println("Chave publica: " + DatatypeConverter.printHexBinary(keyPair.getPublic().getEncoded()));
        System.out.println();
        System.out.println("Chave privada: " + DatatypeConverter.printHexBinary(keyPair.getPrivate().getEncoded()));
    }
}
