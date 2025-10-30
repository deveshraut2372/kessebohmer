package com.zplus.kessebohmer.dto.res;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectStatisticsResDto {

    private Integer projectStatisticsId;

    private Integer happyClientCount;

    private Integer projectDoneCount;

    private Integer employeeSizeCount;

    private  String status;

    private Date date;
}
