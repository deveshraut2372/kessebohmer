package com.zplus.kessebohmer.dto.req;

//import com.amazonaws.services.dynamodbv2.xspec.S;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class ProductMasterReq {

  private String productId;

  private String image;

  private String foldType;

  private Double heightmin;

  private Double heightMax;

  private WidthReq widthReq;
}
