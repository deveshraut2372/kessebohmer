package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class ServiceCountMasterReqDto {

    private Integer serviceCountId;

    private Integer softwareDevelopCount;

    private Integer websiteDevelopCount;

    private Integer appsDevelopCount;

    private Integer projectDeliverCount;

    private  String status;

//    private Integer serviceId;

}
