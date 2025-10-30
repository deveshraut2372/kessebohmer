package com.zplus.kessebohmer.model;//package com.zplus.kessebohmer.model;
//
//import lombok.Getter;
//import lombok.Setter;
//import lombok.ToString;
//
//import javax.persistence.*;
//import java.util.Date;
//
//@Getter
//@Setter
//@Entity
//@Table(name = "enquiry_master")
//@ToString
//public class EnquiryMaster {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer enquiryId;
//
//
//    private String fullName;
//
//
//    private String phoneNo;
//
//
//    private String emailId;
//
//
//    private String status;
//
//
//    @Temporal(TemporalType.TIMESTAMP)
//    private Date date;
//
//    @ManyToOne(fetch = FetchType.EAGER)
//    @JoinColumn(name = "service_id")
//    private ServiceMaster serviceMaster;
//
//}
//
////
////    private String businessDescription;
