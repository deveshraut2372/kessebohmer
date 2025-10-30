package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TestimonialMasterReqDto {

    private Integer testimonialId;

    private String name;

    private String img;

    private String description;

    private String designation;

    private String status;
}
