package com.zplus.kessebohmer.dto.res;

import com.zplus.kessebohmer.dto.req.ChartweightModel;
import com.zplus.kessebohmer.dto.req.FreeLiftConfiguratorResultRes;
import com.zplus.kessebohmer.model.AccessoryMaster;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
public class FreeLiftConfiguratorRes {

  private String openingType;

  private String frontType;

  private Double frontPanelHeight;

  private Double frontPanelWidth;

  private Double frontPanelThickness;

  private String material;

  private Double weight;

  private List list;

  private List<FreeLiftConfiguratorResultRes> freeLiftConfiguratorResultResList;

  private Boolean additionalFeature;

//  private  AccesoryResultRes accesoryResultRes;

  // new Devesh
  private List<AccessoryMaster> accessoryMasterList;




//  List<ChartweightModel> chartweightModelList;


}
