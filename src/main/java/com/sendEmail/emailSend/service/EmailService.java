package com.sendEmail.emailSend.service;

import org.springframework.web.multipart.MultipartFile;

import com.sendEmail.emailSend.request.SimpleEmailRequest;
import com.sendEmail.emailSend.response.EmailResponse;


public interface  EmailService {

   EmailResponse sendEmail(SimpleEmailRequest req);

   EmailResponse sendEmailAttachment(SimpleEmailRequest req,MultipartFile file);

   EmailResponse sendEmailHtml(SimpleEmailRequest req);
   


}
