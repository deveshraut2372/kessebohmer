package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class GalleryMasterReqDto {

    private Integer galleryId;

    private  String image;

    private String status;

    private Date date;
}
