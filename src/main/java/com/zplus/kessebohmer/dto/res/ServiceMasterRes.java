package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter@Setter@AllArgsConstructor
public class ServiceMasterRes {

    private Integer serviceId;

    private String serviceName;

    private String description;

    private String image;

    private String status;

    public ServiceMasterRes() {

    }
}
