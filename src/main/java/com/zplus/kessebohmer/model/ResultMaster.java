package com.zplus.kessebohmer.model;

import com.zplus.kessebohmer.dto.res.AccesoryResultReq;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "Result_Master")
public class ResultMaster {

  @Id
  private String resultId;

  private String openingType;

  private String frontType;

  private List<AccessoryMaster> accessoryMasterList;

  private String status;

  private  String date;

//  private String resultImage1;
//
//  private String resultImage2;
//
//  private String resultFrameImage1;
//
//  private String resultFrameImage2;
//
//  private String resultEtouchImage1;
//
//  private String resultEtouchImage2;



}
