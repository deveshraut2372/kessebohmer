package com.zplus.kessebohmer.dto.req;


import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class CareerApplyFormReqDto {

    private Integer CareerApplyFormId;

    private String name;

    private String contactNo;

    private String emailId;

    private String experience;

    private String resumeUrl;

    private String message;

    private String status;

    private String date;

    private Integer careerId;
}
