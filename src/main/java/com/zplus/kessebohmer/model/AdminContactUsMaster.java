package com.zplus.kessebohmer.model;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Getter
@Setter
//@Entity
//@Table(name = "admin_ContactUsMaster")

@Document(collection = "admin_contact_us_master")
public class AdminContactUsMaster {

  @Id
//  @GeneratedValue(strategy = GenerationType.AUTO)
  private String adminContactUsId;

  private String shopName;

  private String contactAddress;

  private String contactNo;

  private String contactEmail;

  private String contactWebsite;

  private String status;

  private String date;

  private String facebook;

  private String linkedin;

  private String youtube;

  private String instagram;

  private String xing;

}
