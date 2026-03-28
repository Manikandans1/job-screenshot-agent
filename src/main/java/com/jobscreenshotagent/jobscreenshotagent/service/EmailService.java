package com.jobscreenshotagent.jobscreenshotagent.service;


import com.jobscreenshotagent.jobscreenshotagent.model.JobResult;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.*;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendResults(List<JobResult> results) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setTo("manikandan3777s@gmail.com");
            helper.setSubject("Job Screenshot Agent Report");

            StringBuilder body = new StringBuilder();

            body.append("=== SUCCESS ===\n");

            for (JobResult r : results) {
                if (r.isSuccess()) {
                    body.append(r.getUrl()).append("\n");

                    helper.addAttachment(
                            new File(r.getScreenshotPath()).getName(),
                            new File(r.getScreenshotPath())
                    );
                }
            }

            body.append("\n=== FAILED ===\n");

            for (JobResult r : results) {
                if (!r.isSuccess()) {
                    body.append(r.getUrl())
                            .append(" -> ")
                            .append(r.getErrorMessage())
                            .append("\n");
                }
            }

            helper.setText(body.toString());

            mailSender.send(message);

        } catch (Exception e) {
            throw new RuntimeException("Email sending failed", e);
        }
    }
}