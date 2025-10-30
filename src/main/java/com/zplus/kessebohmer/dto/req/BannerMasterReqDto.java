package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter@Setter
public class BannerMasterReqDto {

    private String bannerId;

    private String bannerTitle;

//    private String bannerDescription;

    private String ImagePath;

    private String status;

    private String Date;

}
