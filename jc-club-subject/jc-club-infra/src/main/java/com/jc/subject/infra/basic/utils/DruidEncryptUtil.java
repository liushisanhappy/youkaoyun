package com.jc.subject.infra.basic.utils;

import com.alibaba.druid.filter.config.ConfigTools;

import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;

public class DruidEncryptUtil {
    private static String publicKey;

    private static String privateKey;


    static {
        try {
            String[] keyPair = ConfigTools.genKeyPair(512);
            privateKey  = keyPair[1];
            System.out.println("privateKey:"+privateKey);
            publicKey  = keyPair[0];
            System.out.println("publicKey:"+publicKey);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (NoSuchProviderException e) {
            throw new RuntimeException(e);
        }
    }

    public static String encrypt(String encryptText) throws Exception {
        String encrypt = ConfigTools.encrypt(publicKey, encryptText);
        System.out.println("encrypt:"+encrypt);
        return encrypt;
    }

    public static String decrypt(String decryptText) throws Exception {
        String decrypt = ConfigTools.decrypt(privateKey, decryptText);
        System.out.println("decrypt:"+decrypt);
        return decrypt;
    }

    public static void main(String[] args) {
        try {
            String encrypt = encrypt("Wing1Q2W#E");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
