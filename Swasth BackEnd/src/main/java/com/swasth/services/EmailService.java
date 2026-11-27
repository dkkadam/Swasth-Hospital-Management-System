
package com.swasth.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    // Inject sender email from application configuration
    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendDoctorCredentials(String toEmail, String plainPassword) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("Your Doctor Account Has Been Created");

        message.setText(
                "Dear Doctor,\n\n" +
                "Your doctor account has been created successfully.\n\n" +
                "Registered Email: " + toEmail + "\n\n" +
                "For security reasons, your password is not included in this email.\n" +
                "Please use the secure password setup or reset process to set your password.\n\n" +
                "Regards,\nHospital Team"
        );

        mailSender.send(message);
    }

    public void sendAppointmentConfirmation(
            String patientEmail,
            String doctorName,
            String appointmentDate,
            String appointmentTime) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(fromEmail);
        message.setTo(patientEmail);
        message.setSubject("Appointment Confirmation");

        message.setText(
                "Dear Patient,\n\n" +
                "Your appointment with Dr. " + doctorName +
                " has been scheduled on " + appointmentDate +
                " at " + appointmentTime + ".\n\n" +
                "Thank you for choosing our services.\n\n" +
                "Regards,\nHospital Team"
        );

        mailSender.send(message);
    }
}
