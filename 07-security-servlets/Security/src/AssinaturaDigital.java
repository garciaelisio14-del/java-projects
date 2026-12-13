import java.security.*;
import java.util.Base64;

//Assinatura Digitais
public class AssinaturaDigital {
    static void main(String[] args) throws Exception{

        KeyPairGenerator geradorPar = KeyPairGenerator.getInstance("RSA");
        geradorPar.initialize(2048);
        KeyPair par = geradorPar.generateKeyPair();

        PrivateKey chavePrivada = par.getPrivate();
        PublicKey chavePublica = par.getPublic();
        String mensagem = "Contrato de emprestimo: 5000 kz, prazo 12 meses";

        Signature assinador = Signature.getInstance("SHA256withRSA");
        assinador.initSign(chavePrivada);
        assinador.update(mensagem.getBytes("UTF-8"));
        byte[] assinatura = assinador.sign();

        System.out.println("Assinatura: " + Base64.getEncoder().encodeToString(assinatura));

        Signature verificador = Signature.getInstance("SHA256withRSA");
        verificador.initVerify(chavePublica);
        verificador.update(mensagem.getBytes("UTF-8"));

        boolean valida = verificador.verify(assinatura);
        System.out.println("Assinatura válida ? " + valida);

        Signature verificadorFraude = Signature.getInstance("SHA256withRSA");
        verificadorFraude.initVerify(chavePublica);
        verificador.update("Contrato de empréstimo: 50000 kz, prazo 12 meses".getBytes("UTF-8"));
        boolean fraudeDetectada = verificadorFraude.verify(assinatura);
        System.out.println("Mensagem adulterada válida? " + fraudeDetectada);
    }
}
