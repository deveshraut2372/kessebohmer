package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class JobApplicationResDto {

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

    public JobApplicationResDto() {

    }
}
