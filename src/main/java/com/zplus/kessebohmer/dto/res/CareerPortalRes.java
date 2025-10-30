package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter@Setter@AllArgsConstructor
public class CareerPortalRes {
    private Integer careerId;

    private String designation;

    private String experience;

    private String keySkill;

    private String jobDescription;

    private String Package;

    private Date postDate;

    private String status;

    private String images;

    public CareerPortalRes() {

    }
}
