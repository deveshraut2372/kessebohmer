package com.zplus.kessebohmer.dto.req;


import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter@Setter
public class EnquiryMasterReqDto {

    private Integer enquiryId;

    private String fullName;

    private String phoneNo;

    private String emailId;

    private String status;

    private String date;

    private Integer serviceId;

}
