package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ProjectStatisticsReqDto {

    private Integer projectStatisticsId;

    private Integer happyClientCount;

    private Integer projectDoneCount;

    private Integer employeeSizeCount;

    private  String status;

    private Date date;

}
