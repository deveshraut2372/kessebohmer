package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter@Setter
public class ContactUsReqDto {

  private String contactId;

  private String userfirstName;

  private String userLastName;

  private String userEmail;

  private String  userMessage;

  private String contactNo;


  private String status;

  private String date;
}
