package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class AchievementReqDto {
    private Integer achievementId;

    private String name;


    private String images;
    private String status;

    private String description;
}
