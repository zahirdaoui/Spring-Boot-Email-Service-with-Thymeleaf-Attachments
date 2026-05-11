package com.sendEmail.emailSend.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.sendEmail.emailSend.request.SimpleEmailRequest;
import com.sendEmail.emailSend.response.EmailResponse;
import com.sendEmail.emailSend.service.EmailService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/send-email")
public class EmailController {
   
    private final EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<EmailResponse> sendEmail(@RequestBody SimpleEmailRequest req){
      EmailResponse email = this.emailService.sendEmail(req);
      return ResponseEntity.ok().body(email);
    }

    @PostMapping(value="/send-attachment", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<EmailResponse> sendEmailAttach(@RequestPart("data") SimpleEmailRequest data,
                                                         @RequestPart("file") MultipartFile file
                                                        ){
      EmailResponse email = this.emailService.sendEmailAttachment(data , file);
      return ResponseEntity.ok().body(email);
    }

    @PostMapping("/send-html")
    public ResponseEntity<EmailResponse> sendEmilHtml(@RequestBody SimpleEmailRequest data){
      EmailResponse email =this.emailService.sendEmailHtml(data);
      return ResponseEntity.ok().body(email);
    }
    
}
