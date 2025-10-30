package com.zplus.kessebohmer.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
//@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
//@Table(name = "footer_Master")

@Document(collection = "footer_Master")
public class FooterMaster {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String footerId;

    private String Address;

    private String phoneNo1;


    private String phoneNo2;


    private String email1;


    private String email2;


    private String Description;


    private String faceBookLink;


    private String instagramLink;


    private String linkedinLink;


    private String twitterLink;


    private String status;


    private String date;


}
