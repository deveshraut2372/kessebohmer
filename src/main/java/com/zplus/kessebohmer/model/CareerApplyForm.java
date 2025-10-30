package com.zplus.kessebohmer.model;//package com.zplus.kessebohmer.model;
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//
//import javax.persistence.*;
//import java.util.Date;
//
//@Getter
//@Setter
//@AllArgsConstructor
//@NoArgsConstructor
//@Entity
//@Table(name = "CareerApplyForm")
//public class CareerApplyForm {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer careerApplyFormId;
//
//
//    private String name;
//
//
//    private String contactNo;
//
//
//    private String emailId;
//
//
//    private String experience;
//
//
//    private String resumeUrl;
//
//
//    private String message;
//
//
//    private String status;
//
//    @Temporal(TemporalType.DATE)
//    private Date date;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "Career_Id")
//    private CareerMaster careerMaster;
//}
