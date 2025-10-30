package com.zplus.kessebohmer.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class HeightCheckReq {

  private String openingType;

  private Double frontPanelHeight;

}
