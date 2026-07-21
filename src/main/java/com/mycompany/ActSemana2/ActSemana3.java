package com.mycompany.ActSemana2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Signature;
import java.util.Base64;

/**
 *
 * @author Simón Torres Franco
 * @date: 2026/07/20
 * @NRC: NRC-93985 - Seguridad en el Desarrollo de Software
 * @tema: Criptosistemas de clave pública - Firma Digital con RSA
 *
 */
public class ActSemana3 {

    public static void main(String[] args) {

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        try {

            System.out.println("===============================================");
            System.out.println(" CRIPTOGRAFÍA DE CLAVE PÚBLICA - FIRMA DIGITAL ");
            System.out.println("===============================================\n");

            // 1. Generar par de claves RSA
            KeyPairGenerator generador = KeyPairGenerator.getInstance("RSA");
            generador.initialize(2048);

            KeyPair claves = generador.generateKeyPair();

            System.out.println("Par de claves RSA generado correctamente.\n");

            // 2. Solicitar mensaje
            System.out.print("Ingrese el mensaje a firmar: ");
            String mensaje = teclado.readLine();

            // 3. Firmar mensaje
            Signature firma = Signature.getInstance("SHA256withRSA");

            firma.initSign(claves.getPrivate());

            firma.update(mensaje.getBytes(StandardCharsets.UTF_8));

            byte[] firmaDigital = firma.sign();

            String firmaBase64 = Base64.getEncoder().encodeToString(firmaDigital);

            System.out.println("\n-------------------------------------------");
            System.out.println("MENSAJE");
            System.out.println("-------------------------------------------");
            System.out.println(mensaje);

            System.out.println("\n-------------------------------------------");
            System.out.println("FIRMA DIGITAL (BASE64)");
            System.out.println("-------------------------------------------");
            System.out.println(firmaBase64);

            // 4. Verificar firma
            Signature verificador = Signature.getInstance("SHA256withRSA");

            verificador.initVerify(claves.getPublic());

            verificador.update(mensaje.getBytes(StandardCharsets.UTF_8));

            boolean valida = verificador.verify(firmaDigital);

            System.out.println("\n-------------------------------------------");
            System.out.println("VERIFICACIÓN");
            System.out.println("-------------------------------------------");

            if (valida) {

                System.out.println("Firma VÁLIDA");
                System.out.println("✓ Se garantiza la autenticidad.");
                System.out.println("✓ Se garantiza la integridad.");

            } else {

                System.out.println("Firma INVÁLIDA");

            }

            // 5. Simular alteración del mensaje
            String mensajeAlterado = mensaje + " (modificado)";

            Signature verificador2 = Signature.getInstance("SHA256withRSA");

            verificador2.initVerify(claves.getPublic());

            verificador2.update(mensajeAlterado.getBytes(StandardCharsets.UTF_8));

            boolean validaAlterado = verificador2.verify(firmaDigital);

            System.out.println("\n-------------------------------------------");
            System.out.println("SIMULACIÓN DE ALTERACIÓN");
            System.out.println("-------------------------------------------");

            System.out.println("Mensaje original : " + mensaje);
            System.out.println("Mensaje alterado : " + mensajeAlterado);

            if (validaAlterado) {

                System.out.println("\nLa firma sigue siendo válida.");

            } else {

                System.out.println("\nLa firma ya NO es válida.");
                System.out.println("El sistema detectó que el mensaje fue modificado.");
                System.out.println("Esto demuestra cómo la firma digital protege la integridad de la información.");

            }

            System.out.println("\n===============================================");
            System.out.println(" FIN DE LA DEMOSTRACIÓN ");
            System.out.println("===============================================");

        } catch (Exception e) {

            System.out.println("\nError: " + e.getMessage());

        }

    }

}