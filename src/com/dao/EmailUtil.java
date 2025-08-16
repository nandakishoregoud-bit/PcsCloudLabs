package com.dao;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

import com.dao.pojo.Demo;

public class EmailUtil {

	public static String sendemail(String recipientEmail, Demo demo) throws MessagingException {
	    final String senderEmail = "yvvnandak@gmail.com";
	    final String senderPassword = "wnka efwa zdkj qght"; // App password

	    Properties props = new Properties();
	    props.put("mail.smtp.host", "smtp.gmail.com");
	    props.put("mail.smtp.port", "587");
	    props.put("mail.smtp.auth", "true");
	    props.put("mail.smtp.starttls.enable", "true");
	    props.put("mail.smtp.ssl.protocols", "TLSv1.2"); // ✅ Force secure protocol

	    Session session = Session.getInstance(props, new Authenticator() {
	        protected PasswordAuthentication getPasswordAuthentication() {
	            return new PasswordAuthentication(senderEmail, senderPassword);
	        }
	    });

	    Message message = new MimeMessage(session);
	    message.setFrom(new InternetAddress(senderEmail));
	    message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
	    message.setSubject("PCS Global Demo Class – Registration Received");
	    String htmlBody = "<p>Dear <strong>" + demo.getName() + "</strong>,</p>"
                + "<p>We are pleased to inform you that your demo booking for the course <strong>\"" + demo.getCourse() + "\"</strong> has been successfully received.</p>"
                + "<p>Our team will schedule your demo class shortly. You will receive a follow-up email with the date, time, and further instructions once the class is scheduled.</p>"
                + "<p>Thank you for choosing <strong>PCS GLOBAL Pvt Ltd</strong>. We look forward to assisting you in your learning journey.</p>"
                + "<br>"
                + "<p>Best regards,<br>PCS GLOBAL Pvt Ltd</p>";

	    message.setContent(htmlBody, "text/html; charset=utf-8");

	    Transport.send(message); // 📤 Send the email
	    String success = "email send successfully";
	    return success;
	}

}
