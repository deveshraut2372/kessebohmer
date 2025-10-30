package com.zplus.kessebohmer.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
@Getter
@Setter
@Document(collection = "banner_master")
public class BannerMaster {

    @Id
    private String bannerId;

    private String bannerTitle;

    private String ImagePath;

    private String status;

    private String date;


}
