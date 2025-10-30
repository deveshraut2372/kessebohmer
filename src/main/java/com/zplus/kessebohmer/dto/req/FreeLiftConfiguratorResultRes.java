package com.zplus.kessebohmer.dto.req;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FreeLiftConfiguratorResultRes {

  private String image;

  private String image1;

  private Double heightMax;

  private Double heightMin;

  private String description;

  private String sets;

  private String modelNo;

  private String typologie;

  private Double weightMax;

  private Double weightMin;

}
