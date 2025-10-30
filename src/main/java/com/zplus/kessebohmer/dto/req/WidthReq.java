package com.zplus.kessebohmer.dto.req;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class WidthReq {

  private Double widthMax;

  private Double widthMin;

  private String parentItemCode;

  private List<FreeFoldReq> freeFoldReqs;

  private Double mrp;





}
