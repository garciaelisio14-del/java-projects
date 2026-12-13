import javax.crypto.*;
import javax.crypto.spec.*;
import java.security.SecureRandom;
import java.util.Base64;

//Cifrar e decifrar com AES-GCM
public class CriptografiaModerna {

    private static final int  TAMANHO_CHAVE_AES = 256;
    private static final int  TAMANHO_IV = 12;
    private static final int TAMANHO_TAG = 128;

    //Gerar uma chave AES aleatoria e segura
    public static SecretKey gerarChave()throws Exception{
        KeyGenerator geradorChave = KeyGenerator.getInstance("AES");
        geradorChave.init(TAMANHO_CHAVE_AES);
        return geradorChave.generateKey();
    }

    //Cifrar uma mensagem
    public static String cifrar(String textoOriginal, SecretKey chave)throws Exception{
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");

        byte[] iv = new byte[TAMANHO_IV];
        new SecureRandom().nextBytes(iv);
        GCMParameterSpec parametrosGcm = new GCMParameterSpec(TAMANHO_TAG, iv);
        cipher.init(Cipher.ENCRYPT_MODE,chave,parametrosGcm);

        byte[] textoCifrado = cipher.doFinal(textoOriginal.getBytes("UTF-8"));
        byte[] resultado = new byte[iv.length + textoCifrado.length];
        System.arraycopy(iv, 0, resultado,0, iv.length);
        System.arraycopy(textoCifrado, 0, resultado, iv.length, textoCifrado.length);

        return Base64.getEncoder().encodeToString(resultado);
    }

    //Decifrar
    public static String decifrar(String textoCifradoBase64, SecretKey chave)throws Exception{
        byte[] dados = Base64.getDecoder().decode(textoCifradoBase64);

        byte[] iv = new byte[TAMANHO_IV];
        System.arraycopy(dados, 0, iv,0, iv.length);
        byte[] textoCifrado = new byte[dados.length - TAMANHO_IV];
        System.arraycopy(dados, iv.length, textoCifrado, 0, textoCifrado.length);

        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec parameterGcm = new GCMParameterSpec(TAMANHO_TAG, iv);
        cipher.init(Cipher.DECRYPT_MODE,chave,parameterGcm);

        byte[] textoDecifrado = cipher.doFinal(textoCifrado);
        return new String(textoDecifrado, "UTF-8");
    }

    static void main(String[] args) throws Exception{
        SecretKey chave = gerarChave();

        String mensagem = "Transferir 500 kz para a conta 12345";
        String cifrado = cifrar(mensagem,chave);
        System.out.println("Cifrado: " + cifrado);

        String decifrado = decifrar(cifrado,chave);
        System.out.println("Decifrado: " + decifrado);
    }
}
