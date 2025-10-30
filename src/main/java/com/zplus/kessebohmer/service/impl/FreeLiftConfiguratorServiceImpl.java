package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.Exception.FreeLiftException;
import com.zplus.kessebohmer.dao.*;
import com.zplus.kessebohmer.dto.HeightCheckReq;
import com.zplus.kessebohmer.dto.req.*;
import com.zplus.kessebohmer.dto.res.AccesoryResultRes;
import com.zplus.kessebohmer.dto.res.FreeLiftConfiguratorRes;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.*;
import com.zplus.kessebohmer.service.FreeLiftConfiguratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FreeLiftConfiguratorServiceImpl implements FreeLiftConfiguratorService {

  @Autowired
  private FreeLiftConfiguratorDao freeLiftConfiguratorDao;
  @Autowired
  private MaterialMasterDao materialMasterDao;
  @Autowired
  private FrontTypeMasterDao frontTypeMasterDao;

  @Autowired
  private ChartMasterDao chartMasterDao;
  @Autowired
  private FreeSlideChartDao freeSlideChartDao;
  @Autowired
  private FreeFlapMiniChartDao freeFlapMiniChartDao;
  @Autowired
  private FreeSwingChartDao freeSwingChartDao;
  @Autowired
  private FreeForteChartDao freeForteChartDao;
  @Autowired
  private ResultMasterDao resultMasterDao;
  @Autowired
  private OpeningTypeMasterDao openingTypeMasterDao;
  @Autowired
  private FreeSpaceChartMasterDao freeSpaceChartMasterDao;
  @Autowired
  private AccessoryMasterDao accessoryMasterDao;


  @Override
  public Double findFreeLiftConfigurator(FreeLiftConfiguratorReq freeLiftConfiguratorReq) {


    System.out.println("   hii  ffffffff called  ");
    MaterialMaster materialMaster = new MaterialMaster();
    materialMaster = materialMasterDao.findByMaterial(freeLiftConfiguratorReq.getMaterial());

    Double height = freeLiftConfiguratorReq.getFrontPanelHeight();
    Double width = freeLiftConfiguratorReq.getFrontPanelWidth();
    Double thickness = freeLiftConfiguratorReq.getFrontPanelThickness();
    Double density = materialMaster.getDensity();
    Double weight = 0.0;

    Double hat = height * width * thickness * (density / 1000);
    weight = hat / 1000000;

    System.out.println(" weight =" + weight);
    return weight;
  }

  @Override
  public FreeLiftConfiguratorRes findFreeLiftConfigurators(FreeLiftConfiguratorReq freeLiftConfiguratorReq) throws FreeLiftException {
    System.out.println(" freeLiftConfiguratorReq -==" + freeLiftConfiguratorReq.toString());
    FreeLiftConfiguratorRes freeLiftConfiguratorRes = new FreeLiftConfiguratorRes();
    if(freeLiftConfiguratorReq.getAdditionalFeature())
    {
      freeLiftConfiguratorRes.setAdditionalFeature(true);
    }else{
      freeLiftConfiguratorRes.setAdditionalFeature(false);
    }

    List<FreeLiftConfiguratorResultRes> freeLiftConfiguratorResultResList=new ArrayList<>();

    MaterialMaster materialMaster = new MaterialMaster();
    materialMaster = materialMasterDao.findByMaterial(freeLiftConfiguratorReq.getMaterial());

    Double density =0.0;
    Double height = freeLiftConfiguratorReq.getFrontPanelHeight();
    Double width = freeLiftConfiguratorReq.getFrontPanelWidth();
    Double thickness = freeLiftConfiguratorReq.getFrontPanelThickness();

    if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
      density = 2500.0;
//      freeLiftConfiguratorRes.setMaterial("Glass");
    }else {
      density = materialMaster.getDensity();
//      freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
    }

    Double weight = 0.0;

//    Double profileThickness=freeLiftConfiguratorReq.getProfileThickness();


    if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront"))
    {
      System.out.println("  frame Front ");
//      weight =weight+(height*2)+(width*2)*0.0004;

      weight=((height*2)+(width*2))*0.0004+(height*width*thickness*(2.5)/1000000);
//      Double weight1=0.0;
//      weight1=(height*width*thickness*(2500 / 1000));
//      Double weight2 =0.0;
//      weight2=(height*2)+(width*2)*0.0004;
//      weight=(weight1+weight2)/1000000;

      weight=Math.round(weight * 10000.0) / 10000.0;
      System.out.println(" weight =="+weight);
    }else{
      System.out.println("  Full Front ");
      Double hat = height * width * thickness * (density / 1000);
      weight = hat / 1000000;
      weight=Math.round(weight * 10000.0) / 10000.0;
      System.out.println(" weight =="+weight);
    }

    switch (freeLiftConfiguratorReq.getOpeningType()) {
      case "FREEfold":
        List<FreeFoldChartMaster> freeFoldChartMasterList = new ArrayList<>();
        freeFoldChartMasterList = chartMasterDao.findAllByStatus("Active");
        System.out.println(" chartMasterList =" + freeFoldChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());

        //height sorting
        List<FreeFoldChartMaster> freeFoldChartMasters = freeFoldChartMasterList.stream().filter(chartMaster -> height <= chartMaster.getKhMax() && height > chartMaster.getKhMin() && thickness <= chartMaster.getKValue()).collect(Collectors.toList());
        System.out.println("  chart Masters =" + freeFoldChartMasters.toString());

        List<ChartweightModel> chartweightModelList = new ArrayList<>();
        for (FreeFoldChartMaster freeFoldChartMaster : freeFoldChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          //weight sorting
            chartweightModelList = freeFoldChartMaster.getChartweightModels().stream().filter(chartweightModel -> finalWeight >= chartweightModel.getWeightMin() && finalWeight <= chartweightModel.getWeightMax()).collect(Collectors.toList());
          for (ChartweightModel chartweightModel : freeFoldChartMaster.getChartweightModels()) {
            if (finalWeight >= chartweightModel.getWeightMin() && finalWeight <= chartweightModel.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

                List<OpeningTypeMaster> openingTypeMasters=new ArrayList<>();
                openingTypeMasters=openingTypeMasterDao.findAllByOpeningType("FREEfold");
                OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
                openingTypeMaster=openingTypeMasters.get(0);


//              if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMaster.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMaster.getHeightMax())
//              {
//               throw new FreeLiftException("Height is it between "+openingTypeMaster.getHeightMin()+" - "+openingTypeMaster.getHeightMax(),"Error","400");
//              }
//
//              if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMaster.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMaster.getWidthMax())
//              {
//                throw new FreeLiftException("Width is it between "+openingTypeMaster.getWidthMin()+" - "+openingTypeMaster.getWidthMax(),"Error","400");
//              }

              freeLiftConfiguratorResultRes.setImage(openingTypeMaster.getResultImg1());
              freeLiftConfiguratorResultRes.setHeightMax(freeFoldChartMaster.getKhMax());
              freeLiftConfiguratorResultRes.setHeightMin(freeFoldChartMaster.getKhMin());
              freeLiftConfiguratorResultRes.setDescription(openingTypeMaster.getDescription());
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(chartweightModel.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(chartweightModel.getForceType());
              freeLiftConfiguratorResultRes.setWeightMax(chartweightModel.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(chartweightModel.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }
        List<AccessoryMaster> accessoryMasterList = new ArrayList<>();
        List<AccessoryMaster> accessoryMasterFrameList = new ArrayList();
        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FullFront")) {
          // full Front
//          List<AccessoryMaster> accessoryMasterList = new ArrayList<>();
          accessoryMasterList = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FullFront", false);

          List<AccessoryMaster> removeListf = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterList) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeListf.add(accessoryMaster);
              }
            }
          }
          accessoryMasterList.removeAll(removeListf);
        }else if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
//          List<AccessoryMaster> accessoryMasterFrameList = new ArrayList();
//        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          accessoryMasterFrameList = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),"FrameFront", false);
//        }
          List<AccessoryMaster> removeListf = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterFrameList) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeListf.add(accessoryMaster);
              }
            }
          }
          accessoryMasterFrameList.removeAll(removeListf);
          accessoryMasterList.addAll(accessoryMasterFrameList);
        }

        List list=new ArrayList();
        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          list = accessoryMasterDao.findAllByOpeningTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getAdditionalFeature());
        }

        accessoryMasterList.addAll(list);
        System.out.println("  accessoryMasterList  ==="+accessoryMasterList.toString());
        if(freeLiftConfiguratorReq.getAdditionalFeature())
        {
              List<AccessoryMaster> deleteList=accessoryMasterList.stream().filter(accessoryMaster -> accessoryMaster.getAccessoryName().equalsIgnoreCase("Cover cap")).collect(Collectors.toList());;
              accessoryMasterList.removeAll(deleteList);
        }
        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        List<OpeningTypeMaster> openingTypeMasters=new ArrayList<>();
        openingTypeMasters=openingTypeMasterDao.findAllByOpeningType("FREEfold");
        OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters.get(0);

        AccesoryResultRes accesoryResultRes=new AccesoryResultRes();

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

//        freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());

        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(chartweightModelList);

//        freeLiftConfiguratorRes.setChartweightModelList(chartweightModelList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        break;
      case "FREEslide":
        Double lh = height - (2 * thickness);
        System.out.println("  lh ="+lh);
        List<FreeSlideChartMaster> freeSlideChartMasterList = new ArrayList<>();
        freeSlideChartMasterList = freeSlideChartDao.findAllByStatus("Active");
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeSlideChartMaster> freeSlideChartMasters = freeSlideChartMasterList.stream().filter(freeSlideChartMaster -> height <= freeSlideChartMaster.getKhMax() && height > freeSlideChartMaster.getKhMin() && lh >= freeSlideChartMaster.getLhValue()).collect(Collectors.toList());
        List<FreeSlideSub> freeSlideSubList = new ArrayList<>();
        for (FreeSlideChartMaster freeSlideChartMaster : freeSlideChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSlideSubList = freeSlideChartMaster.getFreeSlideSubList().stream().filter(freeSlideSub -> finalWeight >= freeSlideSub.getWeightMin() && finalWeight <= freeSlideSub.getWeightMax()).collect(Collectors.toList());
          for (FreeSlideSub freeSlideSub : freeSlideChartMaster.getFreeSlideSubList()) {
            FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();
            if (finalWeight >= freeSlideSub.getWeightMin() && finalWeight <= freeSlideSub.getWeightMax()) {

              List<OpeningTypeMaster> openingTypeMasterslides=new ArrayList<>();
              openingTypeMasterslides=openingTypeMasterDao.findAllByOpeningType("FREEslide");
              OpeningTypeMaster openingTypeMasterslide=new OpeningTypeMaster();
              openingTypeMasterslide=openingTypeMasterslides.get(0);

//              if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMasterslide.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMasterslide.getHeightMax())
//              {
//                throw new FreeLiftException("Height is it between "+openingTypeMasterslide.getHeightMin()+" - "+openingTypeMasterslide.getHeightMax(),"Error","400");
//              }
//              if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMasterslide.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMasterslide.getWidthMax())
//              {
//                throw new FreeLiftException("Width is it between "+openingTypeMasterslide.getWidthMin()+" - "+openingTypeMasterslide.getWidthMax(),"Error","400");
//              }

              freeLiftConfiguratorResultRes.setImage(openingTypeMasterslide.getResultImg1());
              freeLiftConfiguratorResultRes.setHeightMax(freeSlideChartMaster.getKhMax());
              freeLiftConfiguratorResultRes.setHeightMin(freeSlideChartMaster.getKhMin());
              freeLiftConfiguratorResultRes.setDescription(openingTypeMasterslide.getDescription());
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeSlideSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSlideSub.getModelName());
              freeLiftConfiguratorResultRes.setWeightMax(freeSlideSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSlideSub.getWeightMin());

              Boolean freeSlide=false;
              for (FreeLiftConfiguratorResultRes liftConfiguratorResultRes : freeLiftConfiguratorResultResList) {
                if(liftConfiguratorResultRes.getTypologie().equalsIgnoreCase(freeLiftConfiguratorResultRes.getTypologie()))
                {
                  freeSlide=true;
                }
              }

              if(!freeSlide) {
                freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
              }

            }
          }
        }

        System.out.println(" getFrontType "+freeLiftConfiguratorReq.getFrontType()+"  getOpeningType "+freeLiftConfiguratorReq.getOpeningType());


        // full Front
        List<AccessoryMaster> accessoryMasterList1=new ArrayList<>();
        List<AccessoryMaster> accessoryMasterFrameList1 = new ArrayList();

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FullFront")) {
          accessoryMasterList1 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FullFront", false);
          List<AccessoryMaster> removeList = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterList1) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList.add(accessoryMaster);
              }
            }
          }
          accessoryMasterList1.removeAll(removeList);
        } else if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
//          if (freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
            accessoryMasterFrameList = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FrameFront", false);
//          }

          List<AccessoryMaster> removeList = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterFrameList) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList.add(accessoryMaster);
              }
            }
          }
          accessoryMasterFrameList.removeAll(removeList);
           accessoryMasterList1.addAll(accessoryMasterFrameList);
        }

        List list1=new ArrayList();
        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          list1 = accessoryMasterDao.findAllByOpeningTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getAdditionalFeature());
        }
        accessoryMasterList1.addAll(list1);
        if(freeLiftConfiguratorReq.getAdditionalFeature())
        {
          List<AccessoryMaster> deleteList=accessoryMasterList1.stream().filter(accessoryMaster -> accessoryMaster.getAccessoryName().equalsIgnoreCase("Cover cap")).collect(Collectors.toList());;
          accessoryMasterList1.removeAll(deleteList);
        }
        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList1);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }


        System.out.println("  freeSlideSubList  =" + freeSlideSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSlideSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;

      case "FREEflap":

        System.out.println(" freeLiftConfiguratorReq   "+freeLiftConfiguratorReq.toString());
        List<FreeFlapMiniChartMaster> freeFlapMiniChartMasterList = new ArrayList<>();
        freeFlapMiniChartMasterList = freeFlapMiniChartDao.findAllByStatus("Active");
        System.out.println(" freeFlapMiniChartMasterList =" + freeFlapMiniChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeFlapMiniChartMaster> freeFlapMiniChartMasters = freeFlapMiniChartMasterList.stream().filter(freeFlapMiniChartMaster -> height <= freeFlapMiniChartMaster.getHeight() && height >=freeFlapMiniChartMaster.getHeightMin()).collect(Collectors.toList());
        System.out.println("  freeFlapMiniChart Masters =" + freeFlapMiniChartMasters.toString());
        List<FreeFlapMiniSub> freeFlapMiniSubList = new ArrayList<>();
        for (FreeFlapMiniChartMaster freeFlapMiniChartMaster : freeFlapMiniChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeFlapMiniSubList = freeFlapMiniChartMaster.getFreeFlapMiniSubList().stream().filter(freeFlapMiniSub -> finalWeight >= freeFlapMiniSub.getWeightMin() && finalWeight <= freeFlapMiniSub.getWeightMax()).collect(Collectors.toList());
          for (FreeFlapMiniSub freeFlapMiniSub : freeFlapMiniChartMaster.getFreeFlapMiniSubList()) {
            if (finalWeight >= freeFlapMiniSub.getWeightMin() && finalWeight <= freeFlapMiniSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMasterFlaps=new ArrayList<>();
              openingTypeMasterFlaps=openingTypeMasterDao.findAllByOpeningType("FREEflap");
              OpeningTypeMaster openingTypeMasterFlap=new OpeningTypeMaster();
              openingTypeMasterFlap=openingTypeMasterFlaps.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterFlap.getResultImg1());

//              if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMasterFlap.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMasterFlap.getHeightMax())
//              {
//                throw new FreeLiftException("Height is it between "+openingTypeMasterFlap.getHeightMin()+" - "+openingTypeMasterFlap.getHeightMax(),"Error","400");
//              }
//              if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMasterFlap.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMasterFlap.getWidthMax())
//              {
//                throw new FreeLiftException("Width is it between "+openingTypeMasterFlap.getWidthMin()+" - "+openingTypeMasterFlap.getWidthMax(),"Error","400");
//              }

              freeLiftConfiguratorResultRes.setHeightMax(freeFlapMiniChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeFlapMiniChartMaster.getHeightMin());
              freeLiftConfiguratorResultRes.setDescription(openingTypeMasterFlap.getDescription());
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeFlapMiniSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeFlapMiniSub.getModelAlphabate());
              freeLiftConfiguratorResultRes.setWeightMax(freeFlapMiniSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeFlapMiniSub.getWeightMin());

              Boolean freeFlapFlag=false;
              for (FreeLiftConfiguratorResultRes liftConfiguratorResultRes : freeLiftConfiguratorResultResList) {
                if(liftConfiguratorResultRes.getTypologie().equalsIgnoreCase(freeLiftConfiguratorResultRes.getTypologie()))
                {
                  freeFlapFlag=true;
                }
              }

              if(!freeFlapFlag) {
                freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
              }

//              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);

            }
          }
        }
        /////////////

        List<AccessoryMaster> accessoryMasterList2 = new ArrayList<>();
        List<AccessoryMaster> accessoryMasterFrameList2 = new ArrayList();
        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FullFront")) {
          // full Front
          System.out.println("  Opeing type =" + freeLiftConfiguratorReq.getOpeningType());
          accessoryMasterList2 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FullFront", false);

          List<AccessoryMaster> removeList2 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterList2) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList2.add(accessoryMaster);
              }
            }
          }
          accessoryMasterList2.removeAll(removeList2);
        } else if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          // FRame Front
//          if (freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
            accessoryMasterFrameList2 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FrameFront", false);
//          }

          List<AccessoryMaster> removeList2 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterFrameList2) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList2.add(accessoryMaster);
              }
            }
          }
          accessoryMasterFrameList2.removeAll(removeList2);
          accessoryMasterList2.addAll(accessoryMasterFrameList2);
        }

        List list2=new ArrayList();
        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          list2 = accessoryMasterDao.findAllByOpeningTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getAdditionalFeature());
        }

        accessoryMasterList2.addAll(list2);

        if(freeLiftConfiguratorReq.getAdditionalFeature())
        {
          List<AccessoryMaster> deleteList=accessoryMasterList2.stream().filter(accessoryMaster -> accessoryMaster.getAccessoryName().equalsIgnoreCase("Cover cap")).collect(Collectors.toList());;
          accessoryMasterList2.removeAll(deleteList);
        }
        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList2);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        List<OpeningTypeMaster> openingTypeMasters3=new ArrayList<>();
        openingTypeMasters3=openingTypeMasterDao.findAllByOpeningType("FREEflap");
        OpeningTypeMaster openingTypeMaster3=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters3.get(0);

        System.out.println("  freeFlapMiniSubList  =" + freeFlapMiniSubList.toString());

        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeFlapMiniSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;
      case "FREEswing":
        List<FreeSwingChartMaster> freeSwingChartMasterArrayList = new ArrayList<>();
        freeSwingChartMasterArrayList = freeSwingChartDao.findAllByStatus("Active");
        System.out.println(" freeSwingChartMasterArrayList =" + freeSwingChartMasterArrayList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeSwingChartMaster> freeSwingChartMasters = freeSwingChartMasterArrayList.stream().filter(freeSwingChartMaster -> height <= freeSwingChartMaster.getHeight() && height>=freeSwingChartMaster.getHeightMin()).collect(Collectors.toList());
        System.out.println("  free Swing Chart Masters  =" + freeSwingChartMasters.toString());
        List<FreeSwingSub> freeSwingSubList = new ArrayList<>();
        for (FreeSwingChartMaster freeSwingChartMaster : freeSwingChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSwingSubList = freeSwingChartMaster.getFreeSwingSubList().stream().filter(freeSwingSub -> finalWeight >= freeSwingSub.getWeightMin() && finalWeight <= freeSwingSub.getWeightMax()).collect(Collectors.toList());
          for (FreeSwingSub freeSwingSub : freeSwingChartMaster.getFreeSwingSubList()) {
            if ( finalWeight >= freeSwingSub.getWeightMin() && finalWeight <= freeSwingSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMasterswing=new ArrayList<>();
              openingTypeMasterswing=openingTypeMasterDao.findAllByOpeningType("FREEswing");
              OpeningTypeMaster openingTypeMastersing=new OpeningTypeMaster();
              openingTypeMastersing=openingTypeMasterswing.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMastersing.getResultImg1());

//              if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMastersing.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMastersing.getHeightMax())
//              {
//                throw new FreeLiftException("Height is it between "+openingTypeMastersing.getHeightMin()+" - "+openingTypeMastersing.getHeightMax(),"Error","400");
//              }
//              if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMastersing.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMastersing.getWidthMax())
//              {
//                throw new FreeLiftException("Width is it between "+openingTypeMastersing.getWidthMin()+" - "+openingTypeMastersing.getWidthMax(),"Error","400");
//              }



              freeLiftConfiguratorResultRes.setHeightMax(freeSwingChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeSwingChartMaster.getHeightMin());
              freeLiftConfiguratorResultRes.setDescription(openingTypeMastersing.getDescription());
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeSwingSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSwingSub.getModelName());
              freeLiftConfiguratorResultRes.setWeightMax(freeSwingSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSwingSub.getWeightMin());

              Boolean freeSwingFlag=false;
              for (FreeLiftConfiguratorResultRes liftConfiguratorResultRes : freeLiftConfiguratorResultResList) {
                if(liftConfiguratorResultRes.getTypologie().equalsIgnoreCase(freeLiftConfiguratorResultRes.getTypologie()))
                {
                  freeSwingFlag=true;
                }
              }

              if(!freeSwingFlag) {
                freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
              }


//              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<AccessoryMaster> accessoryMasterList3 = new ArrayList<>();
        List<AccessoryMaster> accessoryMasterFrameList3 = new ArrayList();
        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FullFront")) {
          // full Front
          accessoryMasterList3 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FullFront", false);
//
          System.out.println(" accessoryMasterList3  size ====== " + accessoryMasterList3.size());
//        System.out.println(" accessoryMasterList3 ="+accessoryMasterList3.toString());

          List<AccessoryMaster> removeList1 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterList3) {

            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList1.add(accessoryMaster);
              }
            }
          }
          accessoryMasterList3.removeAll(removeList1);
        }else if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          // FRame Front
//          if (freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
            accessoryMasterFrameList3 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FrameFront", false);
//          }

          List<AccessoryMaster> removeList1 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterFrameList3) {

            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList1.add(accessoryMaster);
              }
            }
          }
          accessoryMasterFrameList3.removeAll(removeList1);
          accessoryMasterList3.addAll(accessoryMasterFrameList3);
        }

        List list3=new ArrayList();
        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          list3 = accessoryMasterDao.findAllByOpeningTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getAdditionalFeature());
        }
        accessoryMasterList3.addAll(list3);
        if(freeLiftConfiguratorReq.getAdditionalFeature())
        {
          List<AccessoryMaster> deleteList=accessoryMasterList3.stream().filter(accessoryMaster -> accessoryMaster.getAccessoryName().equalsIgnoreCase("Cover cap")).collect(Collectors.toList());;
          accessoryMasterList3.removeAll(deleteList);
        }

        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList3);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        List<OpeningTypeMaster> openingTypeMasters4=new ArrayList<>();
        openingTypeMasters4=openingTypeMasterDao.findAllByOpeningType("FREEswing");
        OpeningTypeMaster openingTypeMaster4=new OpeningTypeMaster();
        openingTypeMaster4=openingTypeMasters4.get(0);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        System.out.println("  freeSwingSubList  =" + freeSwingSubList.toString());
//        freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSwingSubList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        break;

      case "FREEforte":
        List<FreeForteChartMaster> freeForteChartMasterList = new ArrayList<>();
        freeForteChartMasterList = freeForteChartDao.findAllByStatus("Active");
        System.out.println(" freeForteChartMasterList =" + freeForteChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeForteChartMaster> freeForteChartMasters = freeForteChartMasterList.stream().filter(freeForteChartMaster -> height < freeForteChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  freeForteChartMasters  =" + freeForteChartMasters.toString());
        List<FreeForteSub> freeForteSubList = new ArrayList<>();
        for (FreeForteChartMaster freeForteChartMaster : freeForteChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeForteSubList = freeForteChartMaster.getFreeForteSubList().stream().filter(freeForteSub -> finalWeight >= freeForteSub.getWeightMin() && finalWeight <= freeForteSub.getWeightMax()).collect(Collectors.toList());
          for (FreeForteSub freeForteSub : freeForteChartMaster.getFreeForteSubList()) {
            if ( finalWeight >= freeForteSub.getWeightMin() && finalWeight <= freeForteSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMastersForte=new ArrayList<>();
              openingTypeMastersForte=openingTypeMasterDao.findAllByOpeningType("FREEforte");
              OpeningTypeMaster openingTypeMasterForte=new OpeningTypeMaster();
              openingTypeMasterForte=openingTypeMastersForte.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterForte.getResultImg1());

//              if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMasterForte.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMasterForte.getHeightMax())
//              {
//                throw new FreeLiftException("Height is it between "+openingTypeMasterForte.getHeightMin()+" - "+openingTypeMasterForte.getHeightMax(),"Error","400");
//              }
//              if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMasterForte.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMasterForte.getWidthMax())
//              {
//                throw new FreeLiftException("Width is it between "+openingTypeMasterForte.getWidthMin()+" - "+openingTypeMasterForte.getWidthMax(),"Error","400");
//              }


              freeLiftConfiguratorResultRes.setHeightMax(freeForteChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeForteChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription(openingTypeMasterForte.getDescription());
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeForteSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeForteSub.getModelAlphabate());
              freeLiftConfiguratorResultRes.setWeightMax(freeForteSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeForteSub.getWeightMin());

              Boolean FreeForteFlag=false;
              for (FreeLiftConfiguratorResultRes liftConfiguratorResultRes : freeLiftConfiguratorResultResList) {
                if(liftConfiguratorResultRes.getTypologie().equalsIgnoreCase(freeLiftConfiguratorResultRes.getTypologie()))
                {
                  FreeForteFlag=true;
                }
              }

              if(!FreeForteFlag) {
                freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
              }

//              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<AccessoryMaster> accessoryMasterList4=new ArrayList<>();
        List<AccessoryMaster> accessoryMasterFrameList4 = new ArrayList();
        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FullFront")) {
          // full Front
          accessoryMasterList4 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FullFront", false);
          List<AccessoryMaster> removeList4 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterList4) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList4.add(accessoryMaster);
              }
            }
          }
          accessoryMasterList4.removeAll(removeList4);

        } else if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          // FRame Front
//          if (freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
            accessoryMasterFrameList3 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FrameFront", false);
//          }
          List<AccessoryMaster> removeList4 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterFrameList3) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList4.add(accessoryMaster);
              }
            }
          }
          accessoryMasterFrameList3.removeAll(removeList4);
          accessoryMasterList4.addAll(accessoryMasterFrameList3);
        }

        List list4=new ArrayList();
        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          list4 = accessoryMasterDao.findAllByOpeningTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getAdditionalFeature());
        }
        accessoryMasterList4.addAll(list4);

        if(freeLiftConfiguratorReq.getAdditionalFeature())
        {
          List<AccessoryMaster> deleteList=accessoryMasterList4.stream().filter(accessoryMaster -> accessoryMaster.getAccessoryName().equalsIgnoreCase("Cover cap")).collect(Collectors.toList());;
          accessoryMasterList4.removeAll(deleteList);
        }


        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList4);
        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        List<OpeningTypeMaster> openingTypeMasters5=new ArrayList<>();
        openingTypeMasters4=openingTypeMasterDao.findAllByOpeningType("FREEswing");
        OpeningTypeMaster openingTypeMaster5=new OpeningTypeMaster();
        openingTypeMaster5=openingTypeMasters5.get(0);

//        if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMaster5.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMaster5.getHeightMax())
//        {
//          throw new FreeLiftException("Height is it between "+openingTypeMaster5.getHeightMin()+" - "+openingTypeMaster5.getHeightMax(),"Error","400");
//        }
//        if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMaster5.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMaster5.getWidthMax())
//        {
//          throw new FreeLiftException("Width is it between "+openingTypeMaster5.getWidthMin()+" - "+openingTypeMaster5.getWidthMax(),"Error","400");
//        }



        if(materialMaster!=null)
        {

          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        System.out.println("  freeForteSubList  =" + freeForteSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());

        freeLiftConfiguratorRes.setList(freeForteSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);

        break;
      case "FREEspace":
        List<FreeSpaceChartMaster> freeSpaceChartMasterArrayList = new ArrayList<>();
        freeSpaceChartMasterArrayList = freeSpaceChartMasterDao.findAllByStatus("Active");
      List<FreeSpaceChartMaster> freeSpaceChartMasters = freeSpaceChartMasterArrayList.stream().filter(freeSpaceChartMaster -> height <= freeSpaceChartMaster.getHeight() && height>= freeSpaceChartMaster.getHeightMin() ).collect(Collectors.toList());
        List<FreeSpaceWeightReq> freeSpaceWeightReqList = new ArrayList<>();
        for (FreeSpaceChartMaster freeSpaceChartMaster : freeSpaceChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSpaceWeightReqList = freeSpaceChartMaster.getFreeSpaceWeightReqList().stream().filter(freeSpaceWeightReq -> finalWeight >= freeSpaceWeightReq.getWeightMin() && finalWeight <= freeSpaceWeightReq.getWeightMax()).collect(Collectors.toList());
          for (FreeSpaceWeightReq freeSpaceWeightReq : freeSpaceChartMaster.getFreeSpaceWeightReqList()) {
            FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();
            if (finalWeight >= freeSpaceWeightReq.getWeightMin() && finalWeight <= freeSpaceWeightReq.getWeightMax()) {

              List<OpeningTypeMaster> openingTypeMasterSpaces=new ArrayList<>();
              openingTypeMasterSpaces=openingTypeMasterDao.findAllByOpeningType("FREEspace");
              OpeningTypeMaster openingTypeMasterspace=new OpeningTypeMaster();
              openingTypeMasterspace=openingTypeMasterSpaces.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterspace.getResultImg1());

//              if(freeLiftConfiguratorReq.getFrontPanelHeight()>openingTypeMasterspace.getHeightMin()&&freeLiftConfiguratorReq.getFrontPanelHeight()<openingTypeMasterspace.getHeightMax())
//              {
//                throw new FreeLiftException("Height is it between "+openingTypeMasterspace.getHeightMin()+" - "+openingTypeMasterspace.getHeightMax(),"Error","400");
//              }
//              if(freeLiftConfiguratorReq.getFrontPanelWidth()>openingTypeMasterspace.getWidthMin()&&freeLiftConfiguratorReq.getFrontPanelWidth()<openingTypeMasterspace.getWidthMax())
//              {
//                throw new FreeLiftException("Width is it between "+openingTypeMasterspace.getWidthMin()+" - "+openingTypeMasterspace.getWidthMax(),"Error","400");
//              }

              freeLiftConfiguratorResultRes.setHeightMax(freeSpaceChartMaster.getHeight().doubleValue());
              freeLiftConfiguratorResultRes.setHeightMin(freeSpaceChartMaster.getHeightMin().doubleValue());
              freeLiftConfiguratorResultRes.setDescription(openingTypeMasterspace.getDescription());
              freeLiftConfiguratorResultRes.setSets(" 1 ");

              ///////// Model No
              System.out.println("  freeSpaceWeightReq ="+freeSpaceWeightReq.toString());
              freeLiftConfiguratorResultRes.setModelNo(freeSpaceWeightReq.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSpaceWeightReq.getAlphabates());
              freeLiftConfiguratorResultRes.setWeightMax(freeSpaceWeightReq.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSpaceWeightReq.getWeightMin());

              Boolean FreeSpaceFlag=false;
              for (FreeLiftConfiguratorResultRes liftConfiguratorResultRes : freeLiftConfiguratorResultResList) {
                if(liftConfiguratorResultRes.getTypologie().equalsIgnoreCase(freeLiftConfiguratorResultRes.getTypologie()))
                {
                  FreeSpaceFlag=true;
                }
              }

              if(!FreeSpaceFlag) {
                freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
              }

//              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<AccessoryMaster> accessoryMasterList5=new ArrayList<>();
        List<AccessoryMaster> accessoryMasterFrameList5 = new ArrayList();
        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FullFront")) {
          // full Front
          accessoryMasterList5 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FullFront", false);

          List<AccessoryMaster> removeList5 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterList5) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList5.add(accessoryMaster);
              }
            }
          }
          accessoryMasterList5.removeAll(removeList5);
        }
        else if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          // FRame Front
//          if (freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
            accessoryMasterFrameList5 = accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(), "FrameFront", false);
//          }

          List<AccessoryMaster> removeList5 = new ArrayList<>();
          for (AccessoryMaster accessoryMaster : accessoryMasterFrameList5) {
            if (accessoryMaster.getWidthMin() != null && accessoryMaster.getWidthMax() != null) {
              if (accessoryMaster.getWidthMax() > freeLiftConfiguratorReq.getFrontPanelWidth() && accessoryMaster.getWidthMin() <= freeLiftConfiguratorReq.getFrontPanelWidth()) {
                System.out.println(" accessoryMaster   <900" + accessoryMaster.toString());
              } else {
                System.out.println(" accessoryMaster   > 900" + accessoryMaster.toString());
                removeList5.add(accessoryMaster);
              }
            }
          }
          accessoryMasterFrameList5.removeAll(removeList5);
          accessoryMasterList5.addAll(accessoryMasterFrameList5);
        }

        List list5=new ArrayList();
        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          list5 = accessoryMasterDao.findAllByOpeningTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getAdditionalFeature());
        }
        accessoryMasterList5.addAll(list5);
        if(freeLiftConfiguratorReq.getAdditionalFeature())
        {
          List<AccessoryMaster> deleteList=accessoryMasterList5.stream().filter(accessoryMaster -> accessoryMaster.getAccessoryName().equalsIgnoreCase("Cover cap")).collect(Collectors.toList());;
          accessoryMasterList5.removeAll(deleteList);
        }

        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList5);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }



        List<OpeningTypeMaster> openingTypeMastersFreeSpaces=new ArrayList<>();
        openingTypeMastersFreeSpaces=openingTypeMasterDao.findAllByOpeningType("FREEspace");
        OpeningTypeMaster openingTypeMasterFreeSpace=new OpeningTypeMaster();
        openingTypeMasterFreeSpace=openingTypeMastersFreeSpaces.get(0);


        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }


//        System.out.println("  freeSlideSubList  =" + freeSlideSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSpaceWeightReqList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        System.out.println("  hiii devesh hahaah");
        break;

      default:

        break;
    }

    System.out.println(" Result freeLiftConfiguratorRes == "+freeLiftConfiguratorRes.toString());
    return freeLiftConfiguratorRes;
  }

  @Override
  public List<FreeLiftConfiguratorResultRes> getFree_Lift_Coonfigurator(FreeLiftConfiguratorRes freeLiftConfiguratorRes) {

    return null;
  }

  @Override
  public Message checkHeight(HeightCheckReq heightCheckReq) {
   Message message=new Message();
   List<OpeningTypeMaster> openingTypeMasterList=openingTypeMasterDao.findAllByOpeningType(heightCheckReq.getOpeningType());
   OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
   openingTypeMaster=openingTypeMasterList.get(0);

    if(openingTypeMaster!=null) {
      if (heightCheckReq.getFrontPanelHeight() <= openingTypeMaster.getHeightMax() && heightCheckReq.getFrontPanelHeight() >= openingTypeMaster.getHeightMin()) {
        message.setFlag(true);
        message.setMessage("Add Height in between " + openingTypeMaster.getHeightMin() + "mm - " + openingTypeMaster.getHeightMax()+"mm");
      } else {
        message.setFlag(false);
        message.setMessage(" Add Height in between " + openingTypeMaster.getHeightMin() + "mm - " + openingTypeMaster.getHeightMax()+"mm");
      }
    }
    return message;
  }

  @Override
  public Message checkWidth(WidthCheckReq widthCheckReq) {
    Message message=new Message();
    List<OpeningTypeMaster> openingTypeMasterList=openingTypeMasterDao.findAllByOpeningType(widthCheckReq.getOpeningType());
    OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
    openingTypeMaster=openingTypeMasterList.get(0);

    if(openingTypeMaster!=null) {
      if (widthCheckReq.getFrontPanelWidth() <= openingTypeMaster.getWidthMax() && widthCheckReq.getFrontPanelWidth() >= openingTypeMaster.getWidthMin()) {
        message.setFlag(true);
        message.setMessage("Add Width in between " + openingTypeMaster.getWidthMin() + "mm - " + openingTypeMaster.getWidthMax()+"mm");
      } else {
        message.setFlag(false);
        message.setMessage(" Add Width in between " + openingTypeMaster.getWidthMin() + "mm - " + openingTypeMaster.getWidthMax()+"mm");
      }
    }
    return message;
  }


  //new
  /*

  @Override
  public Double findFreeLiftConfigurator(FreeLiftConfiguratorReq freeLiftConfiguratorReq) {


    System.out.println("   hii  ffffffff called  ");
    MaterialMaster materialMaster = new MaterialMaster();
    materialMaster = materialMasterDao.findByMaterial(freeLiftConfiguratorReq.getMaterial());

    Double height = freeLiftConfiguratorReq.getFrontPanelHeight();
    Double width = freeLiftConfiguratorReq.getFrontPanelWidth();
    Double thickness = freeLiftConfiguratorReq.getFrontPanelThickness();
    Double density = materialMaster.getDensity();
    Double weight = 0.0;

    Double hat = height * width * thickness * (density / 1000);
    weight = hat / 1000000;

    System.out.println(" weight =" + weight);
    return weight;
  }

  @Override
  public FreeLiftConfiguratorRes findFreeLiftConfigurators(FreeLiftConfiguratorReq freeLiftConfiguratorReq) {
    System.out.println(" freeLiftConfiguratorReq -==" + freeLiftConfiguratorReq.toString());
    FreeLiftConfiguratorRes freeLiftConfiguratorRes = new FreeLiftConfiguratorRes();
    if(freeLiftConfiguratorReq.getAdditionalFeature())
    {
      freeLiftConfiguratorRes.setAdditionalFeature(true);
    }else{
      freeLiftConfiguratorRes.setAdditionalFeature(false);
    }

    List<FreeLiftConfiguratorResultRes> freeLiftConfiguratorResultResList=new ArrayList<>();

    MaterialMaster materialMaster = new MaterialMaster();
    materialMaster = materialMasterDao.findByMaterial(freeLiftConfiguratorReq.getMaterial());

    Double density =0.0;
    Double height = freeLiftConfiguratorReq.getFrontPanelHeight();
    Double width = freeLiftConfiguratorReq.getFrontPanelWidth();
    Double thickness = freeLiftConfiguratorReq.getFrontPanelThickness();

    if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
      density = 2500.0;
//      freeLiftConfiguratorRes.setMaterial("Glass");
    }else {
      density = materialMaster.getDensity();
//      freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
    }

    Double weight = 0.0;

//    Double profileThickness=freeLiftConfiguratorReq.getProfileThickness();


    if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront"))
    {
      System.out.println("  frame Front ");
      weight =weight+(height*2)+(width*2)*0.0004;
      weight=weight+height*width*thickness*(2500 / 1000);
      weight=weight/1000000;
      weight=Math.round(weight * 10000.0) / 10000.0;
      System.out.println(" weight =="+weight);
    }else{
      System.out.println("  Full Front ");
      Double hat = height * width * thickness * (density / 1000);
      weight = hat / 1000000;
      weight=Math.round(weight * 10000.0) / 10000.0;
      System.out.println(" weight =="+weight);
    }


    switch (freeLiftConfiguratorReq.getOpeningType()) {
      case "FreeFold":
        List<FreeFoldChartMaster> freeFoldChartMasterList = new ArrayList<>();
        freeFoldChartMasterList = chartMasterDao.findAllByStatus("Active");
        System.out.println(" chartMasterList =" + freeFoldChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());

        //height sorting
        List<FreeFoldChartMaster> freeFoldChartMasters = freeFoldChartMasterList.stream().filter(chartMaster -> height <= chartMaster.getKhMax() && height > chartMaster.getKhMin() && thickness <= chartMaster.getKValue()).collect(Collectors.toList());
        System.out.println("  chart Masters =" + freeFoldChartMasters.toString());

        List<ChartweightModel> chartweightModelList = new ArrayList<>();
        for (FreeFoldChartMaster freeFoldChartMaster : freeFoldChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          //weight sorting
            chartweightModelList = freeFoldChartMaster.getChartweightModels().stream().filter(chartweightModel -> finalWeight >= chartweightModel.getWeightMin() && finalWeight <= chartweightModel.getWeightMax()).collect(Collectors.toList());
          for (ChartweightModel chartweightModel : freeFoldChartMaster.getChartweightModels()) {
            if (finalWeight >= chartweightModel.getWeightMin() && finalWeight <= chartweightModel.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

                List<OpeningTypeMaster> openingTypeMasters=new ArrayList<>();
                openingTypeMasters=openingTypeMasterDao.findAllByOpeningType("FreeFold");
                OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
                openingTypeMaster=openingTypeMasters.get(0);
                 freeLiftConfiguratorResultRes.setImage(openingTypeMaster.getResultImg1());



              freeLiftConfiguratorResultRes.setHeightMax(freeFoldChartMaster.getKhMax());
              freeLiftConfiguratorResultRes.setHeightMin(freeFoldChartMaster.getKhMin());
              freeLiftConfiguratorResultRes.setDescription(" description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(chartweightModel.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(chartweightModel.getForceType());
              freeLiftConfiguratorResultRes.setWeightMax(chartweightModel.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(chartweightModel.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }


        // full Front
        List<AccessoryMaster> accessoryMasterList=new ArrayList<>();
        accessoryMasterList=  accessoryMasterDao.findAllByOpeningTypeAndFrontTypeAndEtouch(freeLiftConfiguratorReq.getOpeningType(),freeLiftConfiguratorReq.getFrontType(),freeLiftConfiguratorReq.getAdditionalFeature());



        freeLiftConfiguratorRes.setAccessoryMasterList ( accessoryMasterList);


        List<OpeningTypeMaster> openingTypeMasters=new ArrayList<>();
        openingTypeMasters=openingTypeMasterDao.findAllByOpeningType("FreeFold");
        OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters.get(0);

        AccesoryResultRes accesoryResultRes=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq1=new AccesoryResultReq();
        accesoryResultReq1.setAccesoryimg(openingTypeMaster.getResultImg2());
        System.out.println(" uimage devesh "+openingTypeMaster.getResultImg2());
        accesoryResultReq1.setSet(2);
        if(freeLiftConfiguratorReq.getFrontPanelWidth()>900)
        {
          accesoryResultReq1.setSet(3);
        }
        accesoryResultReq1.setArticleNo("271558");
        accesoryResultReq1.setDescription(" Central hinge for Euro screw  ");
        accesoryResultRes.setAccesoryResultReq1(accesoryResultReq1);

//        rod
        AccesoryResultReq  accesoryResultReq2=new AccesoryResultReq();
        accesoryResultReq2.setAccesoryimg(openingTypeMaster.getResultImg3());
        accesoryResultReq2.setSet(1);
        accesoryResultReq2.setArticleNo(" 271786   ");
        accesoryResultReq2.setDescription(" 1 x right cover cap \n 1 X left cover cap \n WITH FREELift LOGO & EMBOSSED K  ");
        accesoryResultRes.setAccesoryResultReq2(accesoryResultReq2);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq3 = new AccesoryResultReq();
          accesoryResultReq3.setAccesoryimg(openingTypeMaster.getResultNarrowImg1());
          accesoryResultReq3.setSet(10);
          accesoryResultReq3.setArticleNo(" 271851 ");
          accesoryResultReq3.setDescription(" 2 Adapter for 20 mm Aluminium");
          accesoryResultRes.setAccesoryResultReq3(accesoryResultReq3);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo("    ");
          accesoryResultReq4.setDescription(" E-Touch Machine ");
          accesoryResultRes.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo("   ");
          accesoryResultReq5.setDescription(" Wire ");
          accesoryResultRes.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes);
        System.out.println("  chartweightModelList  =" + chartweightModelList.toString());
        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

//        freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());

        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(chartweightModelList);

//        freeLiftConfiguratorRes.setChartweightModelList(chartweightModelList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        break;
      case "FreeSlide":


        Double lh = height - (2 * thickness);
        System.out.println("  lh ="+lh);
        List<FreeSlideChartMaster> freeSlideChartMasterList = new ArrayList<>();
        freeSlideChartMasterList = freeSlideChartDao.findAllByStatus("Active");
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeSlideChartMaster> freeSlideChartMasters = freeSlideChartMasterList.stream().filter(freeSlideChartMaster -> height <= freeSlideChartMaster.getKhMax() && height > freeSlideChartMaster.getKhMin() && lh >= freeSlideChartMaster.getLhValue()).collect(Collectors.toList());
        List<FreeSlideSub> freeSlideSubList = new ArrayList<>();
        for (FreeSlideChartMaster freeSlideChartMaster : freeSlideChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSlideSubList = freeSlideChartMaster.getFreeSlideSubList().stream().filter(freeSlideSub -> finalWeight >= freeSlideSub.getWeightMin() && finalWeight <= freeSlideSub.getWeightMax()).collect(Collectors.toList());
          for (FreeSlideSub freeSlideSub : freeSlideChartMaster.getFreeSlideSubList()) {
            FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();
            if (finalWeight >= freeSlideSub.getWeightMin() && finalWeight <= freeSlideSub.getWeightMax()) {

              List<OpeningTypeMaster> openingTypeMasterslides=new ArrayList<>();
              openingTypeMasterslides=openingTypeMasterDao.findAllByOpeningType("FreeSlide");
              OpeningTypeMaster openingTypeMasterslide=new OpeningTypeMaster();
              openingTypeMasterslide=openingTypeMasterslides.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterslide.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeSlideChartMaster.getKhMax());
              freeLiftConfiguratorResultRes.setHeightMin(freeSlideChartMaster.getKhMin());
              freeLiftConfiguratorResultRes.setDescription(" description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeSlideSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSlideSub.getModelName());
              freeLiftConfiguratorResultRes.setWeightMax(freeSlideSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSlideSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMasters2=new ArrayList<>();
        openingTypeMasters2=openingTypeMasterDao.findAllByOpeningType("FreeSlide");
        OpeningTypeMaster openingTypeMaster2=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters2.get(0);

        AccesoryResultRes accesoryResultRes2=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq21=new AccesoryResultReq();
        accesoryResultReq21.setAccesoryimg(openingTypeMaster.getResultImg2());
        accesoryResultReq21.setSet(1);
        accesoryResultReq21.setArticleNo(" article No   ");
        accesoryResultReq21.setDescription(" Description ");
        accesoryResultRes2.setAccesoryResultReq1(accesoryResultReq21);

//        rod
        AccesoryResultReq  accesoryResultReq22=new AccesoryResultReq();
        accesoryResultReq22.setAccesoryimg(openingTypeMaster.getResultImg3());
        accesoryResultReq22.setSet(1);
        accesoryResultReq22.setArticleNo(" article No   ");
        accesoryResultReq22.setDescription(" Description ");
        accesoryResultRes2.setAccesoryResultReq2(accesoryResultReq22);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq3 = new AccesoryResultReq();
          accesoryResultReq3.setAccesoryimg(openingTypeMaster.getResultNarrowImg1());
          accesoryResultReq3.setSet(1);
          accesoryResultReq3.setArticleNo(" article No   ");
          accesoryResultReq3.setDescription(" Description ");
          accesoryResultRes2.setAccesoryResultReq3(accesoryResultReq3);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes2.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes2.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes2);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }


        System.out.println("  freeSlideSubList  =" + freeSlideSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSlideSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;
      case "FreeFlap":

        List<FreeFlapMiniChartMaster> freeFlapMiniChartMasterList = new ArrayList<>();
        freeFlapMiniChartMasterList = freeFlapMiniChartDao.findAllByStatus("Active");
        System.out.println(" freeFlapMiniChartMasterList =" + freeFlapMiniChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeFlapMiniChartMaster> freeFlapMiniChartMasters = freeFlapMiniChartMasterList.stream().filter(freeFlapMiniChartMaster -> height < freeFlapMiniChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  freeFlapMiniChart Masters =" + freeFlapMiniChartMasters.toString());
        List<FreeFlapMiniSub> freeFlapMiniSubList = new ArrayList<>();
        for (FreeFlapMiniChartMaster freeFlapMiniChartMaster : freeFlapMiniChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeFlapMiniSubList = freeFlapMiniChartMaster.getFreeFlapMiniSubList().stream().filter(freeFlapMiniSub -> finalWeight >= freeFlapMiniSub.getWeightMin() && finalWeight <= freeFlapMiniSub.getWeightMax()).collect(Collectors.toList());
          for (FreeFlapMiniSub freeFlapMiniSub : freeFlapMiniChartMaster.getFreeFlapMiniSubList()) {
            if (finalWeight >= freeFlapMiniSub.getWeightMin() && finalWeight <= freeFlapMiniSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMasterFlaps=new ArrayList<>();
              openingTypeMasterFlaps=openingTypeMasterDao.findAllByOpeningType("FreeFlap");
              OpeningTypeMaster openingTypeMasterFlap=new OpeningTypeMaster();
              openingTypeMasterFlap=openingTypeMasterFlaps.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterFlap.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeFlapMiniChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeFlapMiniChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription("description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeFlapMiniSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeFlapMiniSub.getModelAlphabate());
              freeLiftConfiguratorResultRes.setWeightMax(freeFlapMiniSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeFlapMiniSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMasters3=new ArrayList<>();
        openingTypeMasters3=openingTypeMasterDao.findAllByOpeningType("FreeFlap");
        OpeningTypeMaster openingTypeMaster3=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters3.get(0);

        AccesoryResultRes accesoryResultRes3=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq31=new AccesoryResultReq();
        accesoryResultReq31.setAccesoryimg(openingTypeMaster.getResultImg2());
        accesoryResultReq31.setSet(1);
        accesoryResultReq31.setArticleNo(" article No   ");
        accesoryResultReq31.setDescription(" Description ");
        accesoryResultRes3.setAccesoryResultReq1(accesoryResultReq31);
//        rod
        AccesoryResultReq  accesoryResultReq32=new AccesoryResultReq();
        accesoryResultReq32.setAccesoryimg(openingTypeMaster.getResultImg3());
        accesoryResultReq32.setSet(1);
        accesoryResultReq32.setArticleNo(" article No   ");
        accesoryResultReq32.setDescription(" Description ");
        accesoryResultRes3.setAccesoryResultReq2(accesoryResultReq32);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq33 = new AccesoryResultReq();
          accesoryResultReq33.setAccesoryimg(openingTypeMaster.getResultNarrowImg1());
          accesoryResultReq33.setSet(1);
          accesoryResultReq33.setArticleNo(" article No   ");
          accesoryResultReq33.setDescription(" Description ");
          accesoryResultRes3.setAccesoryResultReq3(accesoryResultReq33);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes3.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes3.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes3);

        System.out.println("  freeFlapMiniSubList  =" + freeFlapMiniSubList.toString());

        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeFlapMiniSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;
      case "FREEswing":
        List<FreeSwingChartMaster> freeSwingChartMasterArrayList = new ArrayList<>();
        freeSwingChartMasterArrayList = freeSwingChartDao.findAllByStatus("Active");
        System.out.println(" freeSwingChartMasterArrayList =" + freeSwingChartMasterArrayList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeSwingChartMaster> freeSwingChartMasters = freeSwingChartMasterArrayList.stream().filter(freeSwingChartMaster -> height < freeSwingChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  free Swing Chart Masters  =" + freeSwingChartMasters.toString());
        List<FreeSwingSub> freeSwingSubList = new ArrayList<>();
        for (FreeSwingChartMaster freeSwingChartMaster : freeSwingChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSwingSubList = freeSwingChartMaster.getFreeSwingSubList().stream().filter(freeSwingSub -> finalWeight >= freeSwingSub.getWeightMin() && finalWeight <= freeSwingSub.getWeightMax()).collect(Collectors.toList());
          for (FreeSwingSub freeSwingSub : freeSwingChartMaster.getFreeSwingSubList()) {
            if ( finalWeight >= freeSwingSub.getWeightMin() && finalWeight <= freeSwingSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMasterswing=new ArrayList<>();
              openingTypeMasterswing=openingTypeMasterDao.findAllByOpeningType("FreeSwing");
              OpeningTypeMaster openingTypeMastersing=new OpeningTypeMaster();
              openingTypeMastersing=openingTypeMasterswing.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMastersing.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeSwingChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeSwingChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription("description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeSwingSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSwingSub.getModelName());
              freeLiftConfiguratorResultRes.setWeightMax(freeSwingSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSwingSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }


        List<OpeningTypeMaster> openingTypeMasters4=new ArrayList<>();
        openingTypeMasters4=openingTypeMasterDao.findAllByOpeningType("FreeSwing");
        OpeningTypeMaster openingTypeMaster4=new OpeningTypeMaster();
        openingTypeMaster4=openingTypeMasters4.get(0);

        AccesoryResultRes accesoryResultRes4=new AccesoryResultRes();
//        accc
        AccesoryResultReq  accesoryResultReq41=new AccesoryResultReq();
        accesoryResultReq41.setAccesoryimg(openingTypeMaster4.getResultImg2());
        accesoryResultReq41.setSet(10);
        accesoryResultReq41.setArticleNo("271687");
        accesoryResultReq41.setDescription(" Adaptor For 20 mm aluminium Frame ");
        accesoryResultRes4.setAccesoryResultReq1(accesoryResultReq41);
//        rod
        AccesoryResultReq  accesoryResultReq42=new AccesoryResultReq();
        accesoryResultReq42.setAccesoryimg(openingTypeMaster4.getResultImg3());
        accesoryResultReq42.setSet(1);
        accesoryResultReq42.setArticleNo(" article No   ");
        accesoryResultReq42.setDescription(" Description ");
        accesoryResultRes4.setAccesoryResultReq2(accesoryResultReq42);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq43 = new AccesoryResultReq();
          accesoryResultReq43.setAccesoryimg(openingTypeMaster4.getResultNarrowImg1());
          accesoryResultReq43.setSet(1);
          accesoryResultReq43.setArticleNo(" article No   ");
          accesoryResultReq43.setDescription(" Description ");
          accesoryResultRes4.setAccesoryResultReq3(accesoryResultReq43);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster4.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes4.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster4.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes4.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes4);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        System.out.println("  freeSwingSubList  =" + freeSwingSubList.toString());
//        freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSwingSubList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        break;

      case "FREEforte":
        List<FreeForteChartMaster> freeForteChartMasterList = new ArrayList<>();
        freeForteChartMasterList = freeForteChartDao.findAllByStatus("Active");
        System.out.println(" freeForteChartMasterList =" + freeForteChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeForteChartMaster> freeForteChartMasters = freeForteChartMasterList.stream().filter(freeForteChartMaster -> height < freeForteChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  freeForteChartMasters  =" + freeForteChartMasters.toString());
        List<FreeForteSub> freeForteSubList = new ArrayList<>();
        for (FreeForteChartMaster freeForteChartMaster : freeForteChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeForteSubList = freeForteChartMaster.getFreeForteSubList().stream().filter(freeForteSub -> finalWeight >= freeForteSub.getWeightMin() && finalWeight <= freeForteSub.getWeightMax()).collect(Collectors.toList());
          for (FreeForteSub freeForteSub : freeForteChartMaster.getFreeForteSubList()) {
            if ( finalWeight >= freeForteSub.getWeightMin() && finalWeight <= freeForteSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMastersForte=new ArrayList<>();
              openingTypeMastersForte=openingTypeMasterDao.findAllByOpeningType("FREEforte");
              OpeningTypeMaster openingTypeMasterForte=new OpeningTypeMaster();
              openingTypeMasterForte=openingTypeMastersForte.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterForte.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeForteChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeForteChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription("description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeForteSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeForteSub.getModelAlphabate());
              freeLiftConfiguratorResultRes.setWeightMax(freeForteSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeForteSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }


        List<OpeningTypeMaster> openingTypeMasters5=new ArrayList<>();
        openingTypeMasters4=openingTypeMasterDao.findAllByOpeningType("FreeSwing");
        OpeningTypeMaster openingTypeMaster5=new OpeningTypeMaster();
        openingTypeMaster5=openingTypeMasters5.get(0);

        AccesoryResultRes accesoryResultRes5=new AccesoryResultRes();
//        accc
        AccesoryResultReq  accesoryResultReq51=new AccesoryResultReq();
        accesoryResultReq51.setAccesoryimg(openingTypeMaster5.getResultImg2());
        accesoryResultReq51.setSet(1);
        accesoryResultReq51.setArticleNo(" article No   ");
        accesoryResultReq51.setDescription(" Description ");
        accesoryResultRes5.setAccesoryResultReq1(accesoryResultReq51);
//        rod
        AccesoryResultReq  accesoryResultReq52=new AccesoryResultReq();
        accesoryResultReq52.setAccesoryimg(openingTypeMaster5.getResultImg3());
        accesoryResultReq52.setSet(1);
        accesoryResultReq52.setArticleNo(" article No   ");
        accesoryResultReq52.setDescription(" Description ");
        accesoryResultRes5.setAccesoryResultReq2(accesoryResultReq52);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq43 = new AccesoryResultReq();
          accesoryResultReq43.setAccesoryimg(openingTypeMaster5.getResultNarrowImg1());
          accesoryResultReq43.setSet(1);
          accesoryResultReq43.setArticleNo(" article No   ");
          accesoryResultReq43.setDescription(" Description ");
          accesoryResultRes5.setAccesoryResultReq3(accesoryResultReq43);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster5.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes5.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster5.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes5.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes5);


        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        System.out.println("  freeForteSubList  =" + freeForteSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeForteSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        //          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;

      case "FREEspace":
        System.out.println("   hii  ffffffff");
        List<FreeSpaceChartMaster> freeSpaceChartMasterArrayList = new ArrayList<>();
        freeSpaceChartMasterArrayList = freeSpaceChartMasterDao.findAllByStatus("Active");

      List<FreeSpaceChartMaster> freeSpaceChartMasters = freeSpaceChartMasterArrayList.stream().filter(freeSpaceChartMaster -> height <= freeSpaceChartMaster.getHeight()).collect(Collectors.toList());
        List<FreeSpaceWeightReq> freeSpaceWeightReqList = new ArrayList<>();
        for (FreeSpaceChartMaster freeSpaceChartMaster : freeSpaceChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSpaceWeightReqList = freeSpaceChartMaster.getFreeSpaceWeightReqList().stream().filter(freeSpaceWeightReq -> finalWeight >= freeSpaceWeightReq.getWeightMin() && finalWeight <= freeSpaceWeightReq.getWeightMax()).collect(Collectors.toList());
          for (FreeSpaceWeightReq freeSpaceWeightReq : freeSpaceChartMaster.getFreeSpaceWeightReqList()) {
            FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();
            if (finalWeight >= freeSpaceWeightReq.getWeightMin() && finalWeight <= freeSpaceWeightReq.getWeightMax()) {

              List<OpeningTypeMaster> openingTypeMasterSpaces=new ArrayList<>();
              openingTypeMasterSpaces=openingTypeMasterDao.findAllByOpeningType("FREEspace");
              OpeningTypeMaster openingTypeMasterslide=new OpeningTypeMaster();
              openingTypeMasterslide=openingTypeMasterSpaces.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterslide.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeSpaceChartMaster.getHeight().doubleValue());
              freeLiftConfiguratorResultRes.setHeightMin(freeSpaceChartMaster.getHeight().doubleValue());
              freeLiftConfiguratorResultRes.setDescription(" description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");

              ///////// Model No
              freeLiftConfiguratorResultRes.setModelNo(freeSpaceWeightReq.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSpaceWeightReq.getAlphabates()+"pto");
              freeLiftConfiguratorResultRes.setWeightMax(freeSpaceWeightReq.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSpaceWeightReq.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMastersFreeSpaces=new ArrayList<>();
        openingTypeMastersFreeSpaces=openingTypeMasterDao.findAllByOpeningType("FREEspace");
        OpeningTypeMaster openingTypeMasterFreeSpace=new OpeningTypeMaster();
        openingTypeMasterFreeSpace=openingTypeMastersFreeSpaces.get(0);

        AccesoryResultRes accesoryResultRes6=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq61=new AccesoryResultReq();
        accesoryResultReq61.setAccesoryimg(openingTypeMasterFreeSpace.getResultImg2());
        accesoryResultReq61.setSet(1);
        accesoryResultReq61.setArticleNo(" article No   ");
        accesoryResultReq61.setDescription(" Description ");
        accesoryResultRes6.setAccesoryResultReq1(accesoryResultReq61);

//        rod
        AccesoryResultReq  accesoryResultReq62=new AccesoryResultReq();
        accesoryResultReq62.setAccesoryimg(openingTypeMasterFreeSpace.getResultImg3());
        accesoryResultReq62.setSet(1);
        accesoryResultReq62.setArticleNo(" article No   ");
        accesoryResultReq62.setDescription(" Description ");
        accesoryResultRes6.setAccesoryResultReq2(accesoryResultReq62);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq3 = new AccesoryResultReq();
          accesoryResultReq3.setAccesoryimg(openingTypeMasterFreeSpace.getResultNarrowImg1());
          accesoryResultReq3.setSet(1);
          accesoryResultReq3.setArticleNo(" article No   ");
          accesoryResultReq3.setDescription(" Description ");
          accesoryResultRes6.setAccesoryResultReq3(accesoryResultReq3);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMasterFreeSpace.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes6.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMasterFreeSpace.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes6.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes6);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }


//        System.out.println("  freeSlideSubList  =" + freeSlideSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSpaceWeightReqList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        System.out.println("  hiii devesh hahaah");
        break;

      default:

        break;
    }

    System.out.println(" Result freeLiftConfiguratorRes == "+freeLiftConfiguratorRes.toString());
    return freeLiftConfiguratorRes;
  }

   */


  ///



  /*

  @Override
  public FreeLiftConfiguratorRes findFreeLiftConfigurators(FreeLiftConfiguratorReq freeLiftConfiguratorReq) {
    System.out.println(" freeLiftConfiguratorReq -==" + freeLiftConfiguratorReq.toString());
    FreeLiftConfiguratorRes freeLiftConfiguratorRes = new FreeLiftConfiguratorRes();
    if(freeLiftConfiguratorReq.getAdditionalFeature())
    {
      freeLiftConfiguratorRes.setAdditionalFeature(true);
    }else{
      freeLiftConfiguratorRes.setAdditionalFeature(false);
    }

    List<FreeLiftConfiguratorResultRes> freeLiftConfiguratorResultResList=new ArrayList<>();

    MaterialMaster materialMaster = new MaterialMaster();
    materialMaster = materialMasterDao.findByMaterial(freeLiftConfiguratorReq.getMaterial());

    Double density =0.0;
    Double height = freeLiftConfiguratorReq.getFrontPanelHeight();
    Double width = freeLiftConfiguratorReq.getFrontPanelWidth();
    Double thickness = freeLiftConfiguratorReq.getFrontPanelThickness();

    if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
      density = 2500.0;
//      freeLiftConfiguratorRes.setMaterial("Glass");
    }else {
      density = materialMaster.getDensity();
//      freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
    }

    Double weight = 0.0;

//    Double profileThickness=freeLiftConfiguratorReq.getProfileThickness();


    if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront"))
    {
      System.out.println("  frame Front ");
      weight =weight+(height*2)+(width*2)*0.0004;
      weight=weight+height*width*thickness*(2500 / 1000);
      weight=weight/1000000;
      weight=Math.round(weight * 10000.0) / 10000.0;
      System.out.println(" weight =="+weight);
    }else{
      System.out.println("  Full Front ");
      Double hat = height * width * thickness * (density / 1000);
      weight = hat / 1000000;
      weight=Math.round(weight * 10000.0) / 10000.0;
      System.out.println(" weight =="+weight);
    }


    switch (freeLiftConfiguratorReq.getOpeningType()) {
      case "FreeFold":
        List<FreeFoldChartMaster> freeFoldChartMasterList = new ArrayList<>();
        freeFoldChartMasterList = chartMasterDao.findAllByStatus("Active");
        System.out.println(" chartMasterList =" + freeFoldChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());

        //height sorting
        List<FreeFoldChartMaster> freeFoldChartMasters = freeFoldChartMasterList.stream().filter(chartMaster -> height <= chartMaster.getKhMax() && height > chartMaster.getKhMin() && thickness <= chartMaster.getKValue()).collect(Collectors.toList());
        System.out.println("  chart Masters =" + freeFoldChartMasters.toString());

        List<ChartweightModel> chartweightModelList = new ArrayList<>();
        for (FreeFoldChartMaster freeFoldChartMaster : freeFoldChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          //weight sorting
            chartweightModelList = freeFoldChartMaster.getChartweightModels().stream().filter(chartweightModel -> finalWeight >= chartweightModel.getWeightMin() && finalWeight <= chartweightModel.getWeightMax()).collect(Collectors.toList());
          for (ChartweightModel chartweightModel : freeFoldChartMaster.getChartweightModels()) {
            if (finalWeight >= chartweightModel.getWeightMin() && finalWeight <= chartweightModel.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

                List<OpeningTypeMaster> openingTypeMasters=new ArrayList<>();
                openingTypeMasters=openingTypeMasterDao.findAllByOpeningType("FreeFold");
                OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
                openingTypeMaster=openingTypeMasters.get(0);
                 freeLiftConfiguratorResultRes.setImage(openingTypeMaster.getResultImg1());



              freeLiftConfiguratorResultRes.setHeightMax(freeFoldChartMaster.getKhMax());
              freeLiftConfiguratorResultRes.setHeightMin(freeFoldChartMaster.getKhMin());
              freeLiftConfiguratorResultRes.setDescription(" description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(chartweightModel.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(chartweightModel.getForceType());
              freeLiftConfiguratorResultRes.setWeightMax(chartweightModel.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(chartweightModel.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMasters=new ArrayList<>();
        openingTypeMasters=openingTypeMasterDao.findAllByOpeningType("FreeFold");
        OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters.get(0);

        AccesoryResultRes accesoryResultRes=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq1=new AccesoryResultReq();
        accesoryResultReq1.setAccesoryimg(openingTypeMaster.getResultImg2());
        System.out.println(" uimage devesh "+openingTypeMaster.getResultImg2());
        accesoryResultReq1.setSet(2);
        if(freeLiftConfiguratorReq.getFrontPanelWidth()>900)
        {
          accesoryResultReq1.setSet(3);
        }
        accesoryResultReq1.setArticleNo("271558");
        accesoryResultReq1.setDescription(" Central hinge for Euro screw  ");
        accesoryResultRes.setAccesoryResultReq1(accesoryResultReq1);

//        rod
        AccesoryResultReq  accesoryResultReq2=new AccesoryResultReq();
        accesoryResultReq2.setAccesoryimg(openingTypeMaster.getResultImg3());
        accesoryResultReq2.setSet(1);
        accesoryResultReq2.setArticleNo(" 271786   ");
        accesoryResultReq2.setDescription(" 1 x right cover cap \n 1 X left cover cap \n WITH FREELift LOGO & EMBOSSED K  ");
        accesoryResultRes.setAccesoryResultReq2(accesoryResultReq2);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq3 = new AccesoryResultReq();
          accesoryResultReq3.setAccesoryimg(openingTypeMaster.getResultNarrowImg1());
          accesoryResultReq3.setSet(10);
          accesoryResultReq3.setArticleNo(" 271851 ");
          accesoryResultReq3.setDescription(" 2 Adapter for 20 mm Aluminium");
          accesoryResultRes.setAccesoryResultReq3(accesoryResultReq3);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo("    ");
          accesoryResultReq4.setDescription(" E-Touch Machine ");
          accesoryResultRes.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo("   ");
          accesoryResultReq5.setDescription(" Wire ");
          accesoryResultRes.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes);
        System.out.println("  chartweightModelList  =" + chartweightModelList.toString());
        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

//        freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(chartweightModelList);

//        freeLiftConfiguratorRes.setChartweightModelList(chartweightModelList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        break;
      case "FreeSlide":


        Double lh = height - (2 * thickness);
        System.out.println("  lh ="+lh);
        List<FreeSlideChartMaster> freeSlideChartMasterList = new ArrayList<>();
        freeSlideChartMasterList = freeSlideChartDao.findAllByStatus("Active");
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeSlideChartMaster> freeSlideChartMasters = freeSlideChartMasterList.stream().filter(freeSlideChartMaster -> height <= freeSlideChartMaster.getKhMax() && height > freeSlideChartMaster.getKhMin() && lh >= freeSlideChartMaster.getLhValue()).collect(Collectors.toList());
        List<FreeSlideSub> freeSlideSubList = new ArrayList<>();
        for (FreeSlideChartMaster freeSlideChartMaster : freeSlideChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSlideSubList = freeSlideChartMaster.getFreeSlideSubList().stream().filter(freeSlideSub -> finalWeight >= freeSlideSub.getWeightMin() && finalWeight <= freeSlideSub.getWeightMax()).collect(Collectors.toList());
          for (FreeSlideSub freeSlideSub : freeSlideChartMaster.getFreeSlideSubList()) {
            FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();
            if (finalWeight >= freeSlideSub.getWeightMin() && finalWeight <= freeSlideSub.getWeightMax()) {

              List<OpeningTypeMaster> openingTypeMasterslides=new ArrayList<>();
              openingTypeMasterslides=openingTypeMasterDao.findAllByOpeningType("FreeSlide");
              OpeningTypeMaster openingTypeMasterslide=new OpeningTypeMaster();
              openingTypeMasterslide=openingTypeMasterslides.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterslide.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeSlideChartMaster.getKhMax());
              freeLiftConfiguratorResultRes.setHeightMin(freeSlideChartMaster.getKhMin());
              freeLiftConfiguratorResultRes.setDescription(" description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeSlideSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSlideSub.getModelName());
              freeLiftConfiguratorResultRes.setWeightMax(freeSlideSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSlideSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMasters2=new ArrayList<>();
        openingTypeMasters2=openingTypeMasterDao.findAllByOpeningType("FreeSlide");
        OpeningTypeMaster openingTypeMaster2=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters2.get(0);

        AccesoryResultRes accesoryResultRes2=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq21=new AccesoryResultReq();
        accesoryResultReq21.setAccesoryimg(openingTypeMaster.getResultImg2());
        accesoryResultReq21.setSet(1);
        accesoryResultReq21.setArticleNo(" article No   ");
        accesoryResultReq21.setDescription(" Description ");
        accesoryResultRes2.setAccesoryResultReq1(accesoryResultReq21);

//        rod
        AccesoryResultReq  accesoryResultReq22=new AccesoryResultReq();
        accesoryResultReq22.setAccesoryimg(openingTypeMaster.getResultImg3());
        accesoryResultReq22.setSet(1);
        accesoryResultReq22.setArticleNo(" article No   ");
        accesoryResultReq22.setDescription(" Description ");
        accesoryResultRes2.setAccesoryResultReq2(accesoryResultReq22);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq3 = new AccesoryResultReq();
          accesoryResultReq3.setAccesoryimg(openingTypeMaster.getResultNarrowImg1());
          accesoryResultReq3.setSet(1);
          accesoryResultReq3.setArticleNo(" article No   ");
          accesoryResultReq3.setDescription(" Description ");
          accesoryResultRes2.setAccesoryResultReq3(accesoryResultReq3);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes2.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes2.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes2);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }


        System.out.println("  freeSlideSubList  =" + freeSlideSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSlideSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;
      case "FreeFlap":

        List<FreeFlapMiniChartMaster> freeFlapMiniChartMasterList = new ArrayList<>();
        freeFlapMiniChartMasterList = freeFlapMiniChartDao.findAllByStatus("Active");
        System.out.println(" freeFlapMiniChartMasterList =" + freeFlapMiniChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeFlapMiniChartMaster> freeFlapMiniChartMasters = freeFlapMiniChartMasterList.stream().filter(freeFlapMiniChartMaster -> height < freeFlapMiniChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  freeFlapMiniChart Masters =" + freeFlapMiniChartMasters.toString());
        List<FreeFlapMiniSub> freeFlapMiniSubList = new ArrayList<>();
        for (FreeFlapMiniChartMaster freeFlapMiniChartMaster : freeFlapMiniChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeFlapMiniSubList = freeFlapMiniChartMaster.getFreeFlapMiniSubList().stream().filter(freeFlapMiniSub -> finalWeight >= freeFlapMiniSub.getWeightMin() && finalWeight <= freeFlapMiniSub.getWeightMax()).collect(Collectors.toList());
          for (FreeFlapMiniSub freeFlapMiniSub : freeFlapMiniChartMaster.getFreeFlapMiniSubList()) {
            if (finalWeight >= freeFlapMiniSub.getWeightMin() && finalWeight <= freeFlapMiniSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMasterFlaps=new ArrayList<>();
              openingTypeMasterFlaps=openingTypeMasterDao.findAllByOpeningType("FreeFlap");
              OpeningTypeMaster openingTypeMasterFlap=new OpeningTypeMaster();
              openingTypeMasterFlap=openingTypeMasterFlaps.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterFlap.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeFlapMiniChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeFlapMiniChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription("description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeFlapMiniSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeFlapMiniSub.getModelAlphabate());
              freeLiftConfiguratorResultRes.setWeightMax(freeFlapMiniSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeFlapMiniSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMasters3=new ArrayList<>();
        openingTypeMasters3=openingTypeMasterDao.findAllByOpeningType("FreeFlap");
        OpeningTypeMaster openingTypeMaster3=new OpeningTypeMaster();
        openingTypeMaster=openingTypeMasters3.get(0);

        AccesoryResultRes accesoryResultRes3=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq31=new AccesoryResultReq();
        accesoryResultReq31.setAccesoryimg(openingTypeMaster.getResultImg2());
        accesoryResultReq31.setSet(1);
        accesoryResultReq31.setArticleNo(" article No   ");
        accesoryResultReq31.setDescription(" Description ");
        accesoryResultRes3.setAccesoryResultReq1(accesoryResultReq31);
//        rod
        AccesoryResultReq  accesoryResultReq32=new AccesoryResultReq();
        accesoryResultReq32.setAccesoryimg(openingTypeMaster.getResultImg3());
        accesoryResultReq32.setSet(1);
        accesoryResultReq32.setArticleNo(" article No   ");
        accesoryResultReq32.setDescription(" Description ");
        accesoryResultRes3.setAccesoryResultReq2(accesoryResultReq32);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq33 = new AccesoryResultReq();
          accesoryResultReq33.setAccesoryimg(openingTypeMaster.getResultNarrowImg1());
          accesoryResultReq33.setSet(1);
          accesoryResultReq33.setArticleNo(" article No   ");
          accesoryResultReq33.setDescription(" Description ");
          accesoryResultRes3.setAccesoryResultReq3(accesoryResultReq33);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes3.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes3.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes3);

        System.out.println("  freeFlapMiniSubList  =" + freeFlapMiniSubList.toString());

        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeFlapMiniSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;
      case "FREEswing":
        List<FreeSwingChartMaster> freeSwingChartMasterArrayList = new ArrayList<>();
        freeSwingChartMasterArrayList = freeSwingChartDao.findAllByStatus("Active");
        System.out.println(" freeSwingChartMasterArrayList =" + freeSwingChartMasterArrayList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeSwingChartMaster> freeSwingChartMasters = freeSwingChartMasterArrayList.stream().filter(freeSwingChartMaster -> height < freeSwingChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  free Swing Chart Masters  =" + freeSwingChartMasters.toString());
        List<FreeSwingSub> freeSwingSubList = new ArrayList<>();
        for (FreeSwingChartMaster freeSwingChartMaster : freeSwingChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSwingSubList = freeSwingChartMaster.getFreeSwingSubList().stream().filter(freeSwingSub -> finalWeight >= freeSwingSub.getWeightMin() && finalWeight <= freeSwingSub.getWeightMax()).collect(Collectors.toList());
          for (FreeSwingSub freeSwingSub : freeSwingChartMaster.getFreeSwingSubList()) {
            if ( finalWeight >= freeSwingSub.getWeightMin() && finalWeight <= freeSwingSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMasterswing=new ArrayList<>();
              openingTypeMasterswing=openingTypeMasterDao.findAllByOpeningType("FreeSwing");
              OpeningTypeMaster openingTypeMastersing=new OpeningTypeMaster();
              openingTypeMastersing=openingTypeMasterswing.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMastersing.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeSwingChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeSwingChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription("description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeSwingSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeSwingSub.getModelName());
              freeLiftConfiguratorResultRes.setWeightMax(freeSwingSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSwingSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }


        List<OpeningTypeMaster> openingTypeMasters4=new ArrayList<>();
        openingTypeMasters4=openingTypeMasterDao.findAllByOpeningType("FreeSwing");
        OpeningTypeMaster openingTypeMaster4=new OpeningTypeMaster();
        openingTypeMaster4=openingTypeMasters4.get(0);

        AccesoryResultRes accesoryResultRes4=new AccesoryResultRes();
//        accc
        AccesoryResultReq  accesoryResultReq41=new AccesoryResultReq();
        accesoryResultReq41.setAccesoryimg(openingTypeMaster4.getResultImg2());
        accesoryResultReq41.setSet(10);
        accesoryResultReq41.setArticleNo("271687");
        accesoryResultReq41.setDescription(" Adaptor For 20 mm aluminium Frame ");
        accesoryResultRes4.setAccesoryResultReq1(accesoryResultReq41);
//        rod
        AccesoryResultReq  accesoryResultReq42=new AccesoryResultReq();
        accesoryResultReq42.setAccesoryimg(openingTypeMaster4.getResultImg3());
        accesoryResultReq42.setSet(1);
        accesoryResultReq42.setArticleNo(" article No   ");
        accesoryResultReq42.setDescription(" Description ");
        accesoryResultRes4.setAccesoryResultReq2(accesoryResultReq42);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq43 = new AccesoryResultReq();
          accesoryResultReq43.setAccesoryimg(openingTypeMaster4.getResultNarrowImg1());
          accesoryResultReq43.setSet(1);
          accesoryResultReq43.setArticleNo(" article No   ");
          accesoryResultReq43.setDescription(" Description ");
          accesoryResultRes4.setAccesoryResultReq3(accesoryResultReq43);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster4.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes4.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster4.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes4.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes4);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        System.out.println("  freeSwingSubList  =" + freeSwingSubList.toString());
//        freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSwingSubList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        break;

      case "FREEforte":
        List<FreeForteChartMaster> freeForteChartMasterList = new ArrayList<>();
        freeForteChartMasterList = freeForteChartDao.findAllByStatus("Active");
        System.out.println(" freeForteChartMasterList =" + freeForteChartMasterList.toString());
//    List<ChartMaster> chartMasters=chartMasterList.stream().filter(chartMaster -> height>=chartMaster.getKhMin() && height<=chartMaster.getKhMax() && thickness<=chartMaster.getKValue()).collect(Collectors.toList());
        List<FreeForteChartMaster> freeForteChartMasters = freeForteChartMasterList.stream().filter(freeForteChartMaster -> height < freeForteChartMaster.getHeight()).collect(Collectors.toList());
        System.out.println("  freeForteChartMasters  =" + freeForteChartMasters.toString());
        List<FreeForteSub> freeForteSubList = new ArrayList<>();
        for (FreeForteChartMaster freeForteChartMaster : freeForteChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeForteSubList = freeForteChartMaster.getFreeForteSubList().stream().filter(freeForteSub -> finalWeight >= freeForteSub.getWeightMin() && finalWeight <= freeForteSub.getWeightMax()).collect(Collectors.toList());
          for (FreeForteSub freeForteSub : freeForteChartMaster.getFreeForteSubList()) {
            if ( finalWeight >= freeForteSub.getWeightMin() && finalWeight <= freeForteSub.getWeightMax()) {
              FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();

              List<OpeningTypeMaster> openingTypeMastersForte=new ArrayList<>();
              openingTypeMastersForte=openingTypeMasterDao.findAllByOpeningType("FREEforte");
              OpeningTypeMaster openingTypeMasterForte=new OpeningTypeMaster();
              openingTypeMasterForte=openingTypeMastersForte.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterForte.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeForteChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setHeightMin(freeForteChartMaster.getHeight());
              freeLiftConfiguratorResultRes.setDescription("description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              freeLiftConfiguratorResultRes.setModelNo(freeForteSub.getModelNo());
              freeLiftConfiguratorResultRes.setTypologie(freeForteSub.getModelAlphabate());
              freeLiftConfiguratorResultRes.setWeightMax(freeForteSub.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeForteSub.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }


        List<OpeningTypeMaster> openingTypeMasters5=new ArrayList<>();
        openingTypeMasters4=openingTypeMasterDao.findAllByOpeningType("FreeSwing");
        OpeningTypeMaster openingTypeMaster5=new OpeningTypeMaster();
        openingTypeMaster5=openingTypeMasters5.get(0);

        AccesoryResultRes accesoryResultRes5=new AccesoryResultRes();
//        accc
        AccesoryResultReq  accesoryResultReq51=new AccesoryResultReq();
        accesoryResultReq51.setAccesoryimg(openingTypeMaster5.getResultImg2());
        accesoryResultReq51.setSet(1);
        accesoryResultReq51.setArticleNo(" article No   ");
        accesoryResultReq51.setDescription(" Description ");
        accesoryResultRes5.setAccesoryResultReq1(accesoryResultReq51);
//        rod
        AccesoryResultReq  accesoryResultReq52=new AccesoryResultReq();
        accesoryResultReq52.setAccesoryimg(openingTypeMaster5.getResultImg3());
        accesoryResultReq52.setSet(1);
        accesoryResultReq52.setArticleNo(" article No   ");
        accesoryResultReq52.setDescription(" Description ");
        accesoryResultRes5.setAccesoryResultReq2(accesoryResultReq52);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq43 = new AccesoryResultReq();
          accesoryResultReq43.setAccesoryimg(openingTypeMaster5.getResultNarrowImg1());
          accesoryResultReq43.setSet(1);
          accesoryResultReq43.setArticleNo(" article No   ");
          accesoryResultReq43.setDescription(" Description ");
          accesoryResultRes5.setAccesoryResultReq3(accesoryResultReq43);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMaster5.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes5.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMaster5.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes5.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes5);


        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }

        System.out.println("  freeForteSubList  =" + freeForteSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeForteSubList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
        //          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        break;

      case "FREEspace":
        System.out.println("   hii  ffffffff");
        List<FreeSpaceChartMaster> freeSpaceChartMasterArrayList = new ArrayList<>();
        freeSpaceChartMasterArrayList = freeSpaceChartMasterDao.findAllByStatus("Active");

      List<FreeSpaceChartMaster> freeSpaceChartMasters = freeSpaceChartMasterArrayList.stream().filter(freeSpaceChartMaster -> height <= freeSpaceChartMaster.getHeight()).collect(Collectors.toList());
        List<FreeSpaceWeightReq> freeSpaceWeightReqList = new ArrayList<>();
        for (FreeSpaceChartMaster freeSpaceChartMaster : freeSpaceChartMasters) {
          Double finalWeight = weight;
//      chartweightModelList=chartMaster.getChartweightModels().stream().filter(chartweightModel ->  finalWeight<=chartweightModel.getWeightMax()).collect(Collectors.toList());
          freeSpaceWeightReqList = freeSpaceChartMaster.getFreeSpaceWeightReqList().stream().filter(freeSpaceWeightReq -> finalWeight >= freeSpaceWeightReq.getWeightMin() && finalWeight <= freeSpaceWeightReq.getWeightMax()).collect(Collectors.toList());
          for (FreeSpaceWeightReq freeSpaceWeightReq : freeSpaceChartMaster.getFreeSpaceWeightReqList()) {
            FreeLiftConfiguratorResultRes freeLiftConfiguratorResultRes = new FreeLiftConfiguratorResultRes();
            if (finalWeight >= freeSpaceWeightReq.getWeightMin() && finalWeight <= freeSpaceWeightReq.getWeightMax()) {

              List<OpeningTypeMaster> openingTypeMasterSpaces=new ArrayList<>();
              openingTypeMasterSpaces=openingTypeMasterDao.findAllByOpeningType("FREEspace");
              OpeningTypeMaster openingTypeMasterslide=new OpeningTypeMaster();
              openingTypeMasterslide=openingTypeMasterSpaces.get(0);
              freeLiftConfiguratorResultRes.setImage(openingTypeMasterslide.getResultImg1());

              freeLiftConfiguratorResultRes.setHeightMax(freeSpaceChartMaster.getHeight().doubleValue());
              freeLiftConfiguratorResultRes.setHeightMin(freeSpaceChartMaster.getHeight().doubleValue());
              freeLiftConfiguratorResultRes.setDescription(" description ");
              freeLiftConfiguratorResultRes.setSets(" 1 ");
              ///////// Model No
//              freeLiftConfiguratorResultRes.setModelNo(freeSpaceWeightReq.getModelNo());

              freeLiftConfiguratorResultRes.setTypologie(freeSpaceWeightReq.getAlphabates()+"pto");
              freeLiftConfiguratorResultRes.setWeightMax(freeSpaceWeightReq.getWeightMax());
              freeLiftConfiguratorResultRes.setWeightMin(freeSpaceWeightReq.getWeightMin());
              freeLiftConfiguratorResultResList.add(freeLiftConfiguratorResultRes);
            }
          }
        }

        List<OpeningTypeMaster> openingTypeMastersFreeSpaces=new ArrayList<>();
        openingTypeMastersFreeSpaces=openingTypeMasterDao.findAllByOpeningType("FREEspace");
        OpeningTypeMaster openingTypeMasterFreeSpace=new OpeningTypeMaster();
        openingTypeMasterFreeSpace=openingTypeMastersFreeSpaces.get(0);

        AccesoryResultRes accesoryResultRes6=new AccesoryResultRes();

//        accc
        AccesoryResultReq  accesoryResultReq61=new AccesoryResultReq();
        accesoryResultReq61.setAccesoryimg(openingTypeMasterFreeSpace.getResultImg2());
        accesoryResultReq61.setSet(1);
        accesoryResultReq61.setArticleNo(" article No   ");
        accesoryResultReq61.setDescription(" Description ");
        accesoryResultRes6.setAccesoryResultReq1(accesoryResultReq61);

//        rod
        AccesoryResultReq  accesoryResultReq62=new AccesoryResultReq();
        accesoryResultReq62.setAccesoryimg(openingTypeMasterFreeSpace.getResultImg3());
        accesoryResultReq62.setSet(1);
        accesoryResultReq62.setArticleNo(" article No   ");
        accesoryResultReq62.setDescription(" Description ");
        accesoryResultRes6.setAccesoryResultReq2(accesoryResultReq62);

        if(freeLiftConfiguratorReq.getFrontType().equalsIgnoreCase("FrameFront")) {
          AccesoryResultReq accesoryResultReq3 = new AccesoryResultReq();
          accesoryResultReq3.setAccesoryimg(openingTypeMasterFreeSpace.getResultNarrowImg1());
          accesoryResultReq3.setSet(1);
          accesoryResultReq3.setArticleNo(" article No   ");
          accesoryResultReq3.setDescription(" Description ");
          accesoryResultRes6.setAccesoryResultReq3(accesoryResultReq3);
        }

        if(freeLiftConfiguratorReq.getAdditionalFeature()) {
          AccesoryResultReq accesoryResultReq4 = new AccesoryResultReq();
          accesoryResultReq4.setAccesoryimg(openingTypeMasterFreeSpace.getEtouchImage1());
          accesoryResultReq4.setSet(1);
          accesoryResultReq4.setArticleNo(" article No   ");
          accesoryResultReq4.setDescription(" Description ");
          accesoryResultRes6.setAccesoryResultReq4(accesoryResultReq4);

          AccesoryResultReq accesoryResultReq5 = new AccesoryResultReq();
          accesoryResultReq5.setAccesoryimg(openingTypeMasterFreeSpace.getEtouchImage2());
          accesoryResultReq5.setSet(1);
          accesoryResultReq5.setArticleNo(" article No   ");
          accesoryResultReq5.setDescription(" Description ");
          accesoryResultRes6.setAccesoryResultReq5(accesoryResultReq5);
        }

        freeLiftConfiguratorRes.setAccesoryResultRes(accesoryResultRes6);

        if(materialMaster!=null)
        {
          freeLiftConfiguratorRes.setMaterial(materialMaster.getMaterial());
        }


//        System.out.println("  freeSlideSubList  =" + freeSlideSubList.toString());
        freeLiftConfiguratorRes.setWeight(weight);
        freeLiftConfiguratorRes.setOpeningType(freeLiftConfiguratorReq.getOpeningType());
        freeLiftConfiguratorRes.setFrontType(freeLiftConfiguratorReq.getFrontType());
        freeLiftConfiguratorRes.setFrontPanelHeight(freeLiftConfiguratorReq.getFrontPanelHeight());
        freeLiftConfiguratorRes.setFrontPanelWidth(freeLiftConfiguratorReq.getFrontPanelWidth());
        freeLiftConfiguratorRes.setFrontPanelThickness(freeLiftConfiguratorReq.getFrontPanelThickness());
        freeLiftConfiguratorRes.setList(freeSpaceWeightReqList);
        freeLiftConfiguratorRes.setFreeLiftConfiguratorResultResList(freeLiftConfiguratorResultResList);
//          freeLiftConfiguratorRes.setChartweightModelList(freeSlideSubList);
        System.out.println("  hiii devesh hahaah");
        break;

      default:

        break;
    }

    System.out.println(" Result freeLiftConfiguratorRes == "+freeLiftConfiguratorRes.toString());
    return freeLiftConfiguratorRes;
  }
   */

}
