package com.zplus.kessebohmer.dto.req;

import lombok.*;

import javax.annotation.security.DenyAll;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class FreeLiftConfiguratorReq {

  private String freeLiftId;

  private String openingType;

  private String frontType;

  private Double frontPanelHeight;

  private Double frontPanelWidth;

  private Double frontPanelThickness;

  private String material;

  private Double weight;

  private Boolean additionalFeature;

//  private Double profileThickness;
//
//  private String profileMaterial;


}
