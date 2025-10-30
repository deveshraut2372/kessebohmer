package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

@Getter@Setter
public class VideoMasterReqDto {

    private Integer videoId;

    private String videoName;

    private String videoPath;

    private String videoDescription;

    private String videoStatus;
}
