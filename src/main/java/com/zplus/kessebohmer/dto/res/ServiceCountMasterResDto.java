package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ServiceCountMasterResDto {

    private Integer serviceCountId;

    private Integer softwareDevelopCount;

    private Integer websiteDevelopCount;

    private Integer appsDevelopCount;

    private Integer projectDeliverCount;

    private  String status;

//    private Integer serviceId;
}

