# 07 — Segurança e Servlets

| Pasta | Conteúdo |
|---|---|
| `Security/src/CriptografiaModerna.java` | Cifra simétrica **AES-GCM** (256 bits): geração de chave, IV aleatório, cifrar e decifrar mensagens em Base64 |
| `Security/src/AssinaturaDigital.java` | **Assinatura digital** com par de chaves RSA e `SHA256withRSA`: assinar, verificar e detetar adulteração da mensagem |
| `Servlet/` | Servlet `BoasVindasServlet` (`/boasvindas`) com Jakarta Servlet 6; empacotado como WAR |

## Como executar
```bash
cd Security/src
javac *.java
java CriptografiaModerna
java AssinaturaDigital
```
Servlet (necessita de um servidor compatível com Jakarta EE 10, por exemplo Tomcat 10.1+):
```bash
cd Servlet
mvn package        # gera target/Servlet-1.0-SNAPSHOT.war para colocar em webapps/
```

## Em desenvolvimento
JSP e RMI ainda não estão incluídos.
