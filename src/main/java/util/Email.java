package util;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Date;
import java.util.Properties;

public class Email {
    // Email
    // Password
    static final String email = "longtran302004@gmail.com";
    static final String password = "tfyq ebwq hpcw oicq";

    public static boolean sendEmail(String to, String tieuDe ,String noiDung) {
        // Properties : khai báo các thuộc tính
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com"); // SMTP HOST
        props.put("mail.smtp.port", "587"); // TLS 587 SSL 465
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        // crate Authenticator
        Authenticator auth = new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(email, password);
            }
        };

        // phiên làm việc
        Session session = Session.getInstance(props, auth);

        // Gửi email
        final String to1 = "longtran302004@gmail.com";

        // Tạo 1 tin nhắn
        MimeMessage msg = new MimeMessage(session);

        try {
            // người gửi
            msg.setFrom(new InternetAddress(email));

            // Người nhận
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(to, false));

            // Tiêu đề email
            msg.setSubject(tieuDe + System.currentTimeMillis(), "UTF-8");

            // Quy định ngày gửi
            msg.setSentDate(new Date());

            // QUy định email nhận phản hồi
            //msg.setReplyTo(InternetAddress.parse(from, false)); -> set cái địa chỉ

            // Nội dung
            msg.setContent(noiDung, "text/html; charset=UTF-8");

            // Gửi email
            Transport.send(msg);
            System.out.println("Gửi email thành công");
            return true;
        } catch (Exception e) {
            System.out.println("Gặp lỗi trong quá trình gửi email");
            e.printStackTrace();
            return false;
        }
    }

    public static void main(String[] args) {
        Email.sendEmail("longtran302004@gmail.com", "Hi", "HHHHH");
    }


}
