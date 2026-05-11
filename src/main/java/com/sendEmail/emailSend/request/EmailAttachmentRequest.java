package com.sendEmail.emailSend.request;



import org.springframework.web.multipart.MultipartFile;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmailAttachmentRequest  {

    private String emailFrom;
    private String emailTo ;
    private String emailBody;
    private String emailSubject;
    private MultipartFile attachment;

}