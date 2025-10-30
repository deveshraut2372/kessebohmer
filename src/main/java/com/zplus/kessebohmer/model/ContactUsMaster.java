package com.zplus.kessebohmer.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
@Getter
@Setter
//@Entity
//@Table(name = "contact_us_portal")

@Document(collection = "contact_us_portal")
public class ContactUsMaster {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
    private String contactId;

  private String userfirstName;

  private String userLastName;

  private String userEmail;

  private String  userMessage;

  private String contactNo;


    private String status;

    private String date;

}
