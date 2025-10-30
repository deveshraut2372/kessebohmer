package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter@Setter
public class CareerPortalReqDto {

    private Integer careerId;

    private String designation;

    private String experience;

    private String keySkill;

    private String jobDescription;

    private String Package;

    private String postDate;

    private String status;
    private String images;
}
