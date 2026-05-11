package com.sendEmail.emailSend.service;

import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import com.sendEmail.emailSend.request.SimpleEmailRequest;
import com.sendEmail.emailSend.response.EmailResponse;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Service
@Getter
@Setter
@RequiredArgsConstructor
public class EmailServiceImp implements EmailService{

     private final JavaMailSender emailSender;

     private final SpringTemplateEngine templateEngine;

    @Override
    public EmailResponse sendEmail(SimpleEmailRequest req) {
        SimpleMailMessage message = new SimpleMailMessage();
        try{
            message.setFrom(req.getEmailFrom());
            message.setTo(req.getEmailTo());
            message.setSubject(req.getEmailSubject());
            message.setText(req.getEmailBody());

            emailSender.send(message);
            return  EmailResponse.builder()
                                .code(200)
                                .status(true)
                                .message("Message send successfuly ")
                                .build();
           
    
        }catch(MailException ex){
             System.out.println(ex.getMessage());
        }
         return null;
    }

    @Override
    public EmailResponse sendEmailAttachment(SimpleEmailRequest req,MultipartFile file) {

         try{
             MimeMessage message = emailSender.createMimeMessage();
             MimeMessageHelper helper = new MimeMessageHelper(message , true);

             helper.setFrom(req.getEmailFrom());
             helper.setTo(req.getEmailTo());
             helper.setSubject(req.getEmailSubject());
             helper.setText(req.getEmailBody());
             helper.addAttachment(file.getOriginalFilename(),file);

            emailSender.send(message);
            return  EmailResponse.builder()
                                .code(200)
                                .status(true)
                                .message("Message send successfuly ")
                                .build();

        
        }catch(MessagingException ex){
             System.out.println(ex.getMessage());
        }
         return null;

    }

    @Override
    public EmailResponse sendEmailHtml(SimpleEmailRequest req) {
          
          try{
                MimeMessage mimeMessage = emailSender.createMimeMessage();

               MimeMessageHelper message = new MimeMessageHelper(mimeMessage, true, "UTF-8");
               message.setFrom(req.getEmailFrom());
               message.setTo(req.getEmailTo());
               message.setSubject(req.getEmailSubject());

                // 👇 Thymeleaf Context
               Context context = new Context();
               context.setVariable("name", req.getEmailTo());
               context.setVariable("message", req.getEmailBody());

               // 👇 Render HTML template
               String html = templateEngine.process("email", context);

               message.setText(html, true);

               emailSender.send(mimeMessage);
               return  EmailResponse.builder()
                                   .code(200)
                                   .status(true)
                                   .message("Message send successfuly ")
                                   .build();
               
     
          }catch(MailException | MessagingException ex){
               System.out.println(ex.getMessage());
          }
          return null;
     
    }



}
