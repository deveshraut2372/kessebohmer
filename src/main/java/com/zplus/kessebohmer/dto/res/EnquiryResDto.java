package com.zplus.kessebohmer.dto.res;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter@AllArgsConstructor
public class EnquiryResDto {

    private Integer enquiryId;

    private String fullName;

    private String phoneNo;

    private String emailId;

    private String status;

    private Date date;

    private Integer serviceId;

    public EnquiryResDto() {

    }
}
