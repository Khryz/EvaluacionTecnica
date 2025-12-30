package com.evaluaciontecnica.EvaluacionTecnica.services;

import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.CifradoRespuestaDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.DescifraCadenaRequestDTO;
import com.evaluaciontecnica.EvaluacionTecnica.beans.cifrado.DescifradoResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

@Service
public class CifradoService {

    private final SecretKey secretKey;

    public CifradoService(@Value("${crypto.aes.key}") String key) {
        this.secretKey = new SecretKeySpec(key.getBytes(), "AES");
    }

    public CifradoRespuestaDTO cifrainformacion(String cadena) throws Exception {
        CifradoRespuestaDTO cifradoRespuestaDTO = new CifradoRespuestaDTO();

        // generar IV aleatorio
        byte[] ivBytes = new byte[16];
        new SecureRandom().nextBytes(ivBytes);
        IvParameterSpec iv = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, secretKey, iv);

        byte[] encrypted = cipher.doFinal(cadena.getBytes());

        // concatenar IV + texto cifrado
        byte[] ivAndCipher = new byte[ivBytes.length + encrypted.length];
        System.arraycopy(ivBytes, 0, ivAndCipher, 0, ivBytes.length);
        System.arraycopy(encrypted, 0, ivAndCipher, ivBytes.length, encrypted.length);

        cifradoRespuestaDTO.setCadenaCifrada(Base64.getEncoder().encodeToString(ivAndCipher));

        return cifradoRespuestaDTO;
    }

    public DescifradoResponseDTO descifraInformacion(@Valid DescifraCadenaRequestDTO requestDTO) throws Exception {
        DescifradoResponseDTO responseDTO = new DescifradoResponseDTO();

        byte[] decoded = Base64.getDecoder().decode(requestDTO.getCadenaCifrada());

        byte[] ivBytes = new byte[16];
        byte[] cipherBytes = new byte[decoded.length - 16];

        System.arraycopy(decoded, 0, ivBytes, 0, 16);
        System.arraycopy(decoded, 16, cipherBytes, 0, cipherBytes.length);

        IvParameterSpec iv = new IvParameterSpec(ivBytes);

        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");

        cipher.init(Cipher.DECRYPT_MODE, secretKey, iv);

        byte[] decrypted = cipher.doFinal(cipherBytes);

        responseDTO.setCadenaDescifrada(new String(decrypted));

        return responseDTO;
    }
}
