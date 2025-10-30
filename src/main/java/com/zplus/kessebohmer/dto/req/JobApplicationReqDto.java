package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class JobApplicationReqDto {

    private Integer jobApplicationId;

    private String firstName;

    private String lastName;

    private String mobileNo;

    private String address;

    private String emailId;

    private String resume;

    private String jobProfile;

    private String linkedinProfile;

    private String noticePeriod;
}
