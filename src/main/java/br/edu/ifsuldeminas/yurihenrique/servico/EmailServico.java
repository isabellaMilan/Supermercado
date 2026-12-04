package br.edu.ifsuldeminas.yurihenrique.servico;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * Envio de e-mail de recuperação de senha.
 *
 * HONESTO: só envia de verdade se houver SMTP configurado por variáveis de ambiente
 * (MAIL_HOST, MAIL_PORT, MAIL_USER, MAIL_PASSWORD, MAIL_FROM, MAIL_SMTP_AUTH, MAIL_SMTP_STARTTLS).
 * Sem MAIL_HOST, NÃO envia nada: apenas registra no log e retorna <code>false</code>.
 * O link de recuperação SEMPRE também é devolvido à tela e o token fica no banco,
 * então a recuperação funciona mesmo sem SMTP. Não há mais "finge que enviou".
 */
public class EmailServico {

    public static boolean enviarEmailRecuperacao(String destinatario, String linkRecuperacao) {
        String host = env("MAIL_HOST", "");

        // Sem SMTP configurado: não envia; honesto + link exposto + token no banco.
        if (host == null || host.isBlank()) {
            System.out.println("==================================================");
            System.out.println("[RECUPERAÇÃO DE SENHA - SUPERMERCADO] (e-mail NÃO configurado: nada enviado)");
            System.out.println("Para: " + destinatario);
            System.out.println("Link de Redefinição: " + linkRecuperacao);
            System.out.println("Validade: 30 minutos");
            System.out.println("==================================================");
            return false;
        }

        try {
            int port = Integer.parseInt(env("MAIL_PORT", "587"));
            String user = env("MAIL_USER", "");
            String password = env("MAIL_PASSWORD", "");
            String from = env("MAIL_FROM", user.isBlank() ? "nao-responder@supermercado.com" : user);
            boolean auth = Boolean.parseBoolean(env("MAIL_SMTP_AUTH", "true"));
            boolean starttls = Boolean.parseBoolean(env("MAIL_SMTP_STARTTLS", "true"));

            Properties props = new Properties();
            props.put("mail.smtp.host", host);
            props.put("mail.smtp.port", String.valueOf(port));
            props.put("mail.smtp.auth", String.valueOf(auth));
            props.put("mail.smtp.starttls.enable", String.valueOf(starttls));

            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(user, password);
                }
            });

            MimeMessage message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.addRecipient(Message.RecipientType.TO, new InternetAddress(destinatario));
            message.setSubject("Supermercado - Recuperação de senha");
            message.setText("Você solicitou a redefinição de senha.\n\n"
                    + "Use este link (válido por 30 minutos):\n" + linkRecuperacao
                    + "\n\nSe não foi você, ignore este e-mail.", "UTF-8");

            Transport.send(message);
            System.out.println("[RECUPERAÇÃO DE SENHA] e-mail enviado para " + destinatario);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            // Falhou enviar e-mail: NÃO dizer que enviou; link + token continuam válidos.
            System.out.println("[RECUPERAÇÃO DE SENHA] FALHA ao enviar e-mail; use o link exibido. Motivo: " + e.getMessage());
            return false;
        }
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        if (value == null) {
            value = System.getProperty(name);
        }
        return value != null ? value : defaultValue;
    }
}
