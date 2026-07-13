package com.mycompany.ActSemana2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/** * * @author Simón Torres Franco 
 *      @date: 2026/07/12
 *      @NRC: NRC-93985-Seguridad en el Desarrollo de Software
 *      @tema: Criptosistemas de clave privada, Semana 2
 */
public class ActSemana2 {

    private static SecretKeySpec crearClave(String clave) throws Exception {
        byte[] key = clave.getBytes(StandardCharsets.UTF_8);
        MessageDigest sha = MessageDigest.getInstance("SHA-256");
        key = sha.digest(key);
        key = Arrays.copyOf(key, 16); // AES-128
        return new SecretKeySpec(key, "AES");
    }

    public static String encriptar(String texto, String clave) throws Exception {
        SecretKeySpec secretKey = crearClave(clave);
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        return Base64.getEncoder()
                .encodeToString(cipher.doFinal(texto.getBytes(StandardCharsets.UTF_8)));
    }

    public static String desencriptar(String textoEncriptado, String clave) throws Exception {
        SecretKeySpec secretKey = crearClave(clave);
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.DECRYPT_MODE, secretKey);

        byte[] texto = Base64.getDecoder().decode(textoEncriptado);

        return new String(cipher.doFinal(texto), StandardCharsets.UTF_8);
    }

    public static void main(String[] args) {

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        try {

            System.out.println("1. Cifrar");
            System.out.println("2. Descifrar");
            System.out.print("Seleccione una opción: ");

            int opcion = Integer.parseInt(teclado.readLine());

            System.out.print("Ingrese la clave secreta: ");
            String clave = teclado.readLine();

            if (opcion == 1) {

                System.out.print("Ingrese el texto a cifrar: ");
                String texto = teclado.readLine();

                String cifrado = encriptar(texto, clave);

                System.out.println("--------------------------------");
                System.out.println("Texto original : " + texto);
                System.out.println("Texto cifrado  : " + cifrado);

            } else if (opcion == 2) {

                System.out.print("Ingrese el texto cifrado: ");
                String texto = teclado.readLine();

                String descifrado = desencriptar(texto, clave);

                System.out.println("--------------------------------");
                System.out.println("Texto descifrado : " + descifrado);

            } else {

                System.out.println("Opción no válida.");

            }

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}