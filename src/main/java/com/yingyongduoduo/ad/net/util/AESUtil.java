package com.yingyongduoduo.ad.net.util;

import android.os.Build;

import androidx.annotation.RequiresApi;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/**
 * AES 算法加密工具类
 */
public class AESUtil {
    private static final String ALGORITHM = "AES";
    private static final String TRANSFORMATION = "AES/ECB/PKCS5Padding";

    /**
     * 生成 AES 密钥
     *
     * @return Base64 编码后的密钥字符串
     * @throws Exception 生成密钥过程中可能出现的异常
     */
    public static String generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(ALGORITHM);
        keyGenerator.init(128); // 密钥长度可以是 128、192 或 256 位
        SecretKey secretKey = keyGenerator.generateKey();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return Base64.getEncoder().encodeToString(secretKey.getEncoded());
        } else {
            return Base64Utils.encode(secretKey.getEncoded());
        }
    }

    /**
     * 使用 AES 加密字符串
     *
     * @param plainText 待加密的明文
     * @param key       Base64 编码后的密钥字符串
     * @return Base64 编码后的密文
     * @throws Exception 加密过程中可能出现的异常
     */
    public static String encrypt(String plainText, String key) throws Exception {
        byte[] decodedKey = new byte[0];
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            decodedKey = Base64.getDecoder().decode(key);
        } else {
            decodedKey = Base64Utils.decode(key);
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(decodedKey, ALGORITHM);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.ENCRYPT_MODE, secretKeySpec);
        byte[] encryptedBytes = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } else {
            return Base64Utils.encode(encryptedBytes);
        }
    }

    /**
     * 使用 AES 解密字符串
     *
     * @param cipherText Base64 编码后的密文
     * @param key        Base64 编码后的密钥字符串
     * @return 解密后的明文
     * @throws Exception 解密过程中可能出现的异常
     */
    public static String decrypt(String cipherText, String key) throws Exception {
        byte[] decodedKey = new byte[0];
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            decodedKey = Base64.getDecoder().decode(key);
        } else {
            decodedKey = Base64Utils.decode(key);
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(decodedKey, ALGORITHM);
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        cipher.init(Cipher.DECRYPT_MODE, secretKeySpec);
        byte[] decodedCipherText = new byte[0];
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            decodedCipherText = Base64.getDecoder().decode(cipherText);
        } else {
            decodedCipherText = Base64Utils.decode(cipherText);
        }
        byte[] decryptedBytes = cipher.doFinal(decodedCipherText);
        return new String(decryptedBytes, StandardCharsets.UTF_8);
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public static void main(String[] args) {
      /*  try {
            String str = "3. 实现刷新 Token 的方法\n" +
                    "使用 Java 的 HttpClient 来发送刷新 Token 的请求，并处理响应。";
            String s1 = org.apache.commons.codec.binary.Base64.encodeBase64String(str.getBytes(StandardCharsets.UTF_8));
            String s2 = Base64.getEncoder().encodeToString(str.getBytes(StandardCharsets.UTF_8));
            System.out.println(s1);
            System.out.println(s2);


            // 生成密钥
            String key = generateKey();
            System.out.println("生成的密钥: " + key);

            String encryptedKey = RSAUtil.encrypt(key, AppKeys.publicKey);
            System.out.println("加密后的密钥: " + encryptedKey);


            // 待加密的明文
            String plainText = "Hello, AES Encryption!";
            System.out.println("明文: " + plainText);

            // 加密
            String cipherText = encrypt(plainText, key);
            System.out.println("加密后的密文: " + cipherText);

            // 解密
            String decryptedText = decrypt(cipherText, key);
            System.out.println("解密后的明文: " + decryptedText);

            String encrypt = RSAUtil.encrypt(key, AppKeys.publicKey);
            System.out.println("AES密码加密后的密文：" + encrypt);

            String decrypt = RSAUtil.decrypt(encrypt, AppKeys.privateKey);
            System.out.println("AES密码解密后的密文：" + decrypt);

            String token = "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiIyMyIsImFwcGxpY2F0aW9uIjoiV09SRF9FRElUT1IiLCJhcHBQYWNrYWdlIjoiY29tLnhpYW9iYXFpLnhicWRlbW8iLCJ1c2VyTmFtZSI6ImxocCIsInVzZXJJZCI6MjMsImlzQXV0b1VzZXIiOmZhbHNlLCJ0b2tlblR5cGUiOiJSRUZSRVNIIiwiZXhwIjoxNzQ5Mjg4NzE2fQ.GVss1YYqTHNsBwGYnjIFuXXg_-HI2LrricQCWaQ2o1ZaWr8WpupDq1KT_5zN1oyOqTodbGNaift3W5IBwoIsnw";
            String cipherToken = encrypt(token, key);
            System.out.println("加密后的token：" + cipherToken);
        } catch (Exception e) {
            e.printStackTrace();
        }*/
    }
}