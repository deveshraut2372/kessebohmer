package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;

@Data
public class MaterialMasterReq {

  private String materialId;

  private String material;

  private String materialImg;

  private Double density;

  private String status;

  private Date date;

}
