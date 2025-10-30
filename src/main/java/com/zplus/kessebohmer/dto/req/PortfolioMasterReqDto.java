package com.zplus.kessebohmer.dto.req;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class PortfolioMasterReqDto {

    private Integer portfolioId;

    private String projectName;

    private String projectDescription;

    private String projectImage;

    private String projectType;

    private String status;

    private Date date;
}
