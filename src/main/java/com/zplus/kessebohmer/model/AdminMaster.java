package com.zplus.kessebohmer.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Getter@Setter
//@Entity@Table(name = "admin_master")
@Document(collection = "admin_master")
public class AdminMaster {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
    private String adminId;

    private String adminName;

    private String mobileNo;

    private String emailId;

    private String status;

    private String address;

    private String password;

    private Integer otp;
}
