package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class ServiceReqDto {

    private Integer serviceId;

    private String serviceName;

    private String description;

    private String image;

    private String status;
}
