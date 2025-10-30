package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class NewsMasterReqDto {

    private Integer newsId;
    private String heading;
    private String description;
    private String status;
    private String image1;

}
