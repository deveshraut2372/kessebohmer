package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.AdditionalFeatureDao;
import com.zplus.kessebohmer.dao.AdminDao;
import com.zplus.kessebohmer.dao.OpeningTypeMasterDao;
import com.zplus.kessebohmer.dto.req.AdditionalFeatureReq;
import com.zplus.kessebohmer.dto.res.AdditionalFeatureRes;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.AdditionalFeatureMaster;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.model.OpeningTypeMaster;
import com.zplus.kessebohmer.service.AdditionalFeatureService;
import org.apache.commons.math3.analysis.function.Add;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class AdditionalFeatureServiceImpl implements AdditionalFeatureService {

  @Autowired
  private AdditionalFeatureDao additionalFeatureDao;
  @Autowired
  private AdminDao adminDao;
  @Autowired
  private OpeningTypeMasterDao openingTypeMasterDao;


  @Override
  public Message saveAdditionalFeature(AdditionalFeatureReq additionalFeatureReq) {

    Message message = new Message();
    AdditionalFeatureMaster additionalFeatureMaster=new AdditionalFeatureMaster();
    BeanUtils.copyProperties(additionalFeatureReq,additionalFeatureMaster);
    additionalFeatureMaster.setStatus("Active");
    additionalFeatureMaster.setDate(new Date().toString());

    try {
      additionalFeatureDao.save(additionalFeatureMaster);
      message.setMessage("Record  Save successfully ");
      message.setFlag(true);
      return message;

    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record Does Not Save ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public Message updateAdditionalFeature(AdditionalFeatureReq additionalFeatureReq) {

    Message message = new Message();
    AdditionalFeatureMaster additionalFeatureMaster=new AdditionalFeatureMaster();

    BeanUtils.copyProperties(additionalFeatureReq,additionalFeatureMaster);
    additionalFeatureMaster.setStatus("Active");
    additionalFeatureMaster.setDate(new Date().toString());
    additionalFeatureMaster.setAdditionalFeatureId(additionalFeatureReq.getAdditionalFeatureId());
    try {
      additionalFeatureDao.save(additionalFeatureMaster);
      message.setMessage("Record  Update successfully ");
      message.setFlag(true);
      return message;

    } catch (Exception e) {
      e.printStackTrace();
      message.setMessage("Record Does Not Update ");
      message.setFlag(false);
      return message;
    }
  }

  @Override
  public List<AdditionalFeatureMaster> getAllListAdditionalFeature() {
    return additionalFeatureDao.findAll();
  }

  @Override
  public AdditionalFeatureMaster getByAdditionalFeatureId(String additionalFeatureId) {
    return additionalFeatureDao.findById(additionalFeatureId).get();
  }

  @Override
  public AdditionalFeatureMaster getActiveAdditionalFeatureService() {
    return additionalFeatureDao.findByStatus("Active");
  }

  @Override
  public Boolean deleteById(String additionalFeatureId) {
    try {
      additionalFeatureDao.deleteById(additionalFeatureId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public AdditionalFeatureRes getAdditionalFeatures(String openingType, String frontType) {

    AdditionalFeatureRes additionalFeatureRes=new AdditionalFeatureRes();

    AdditionalFeatureMaster additionalFeatureMaster=new AdditionalFeatureMaster();
    additionalFeatureMaster=additionalFeatureDao.findByOpeningTypeAndFrontType(openingType,frontType);

    OpeningTypeMaster openingTypeMaster=new OpeningTypeMaster();
    List<OpeningTypeMaster> openingTypeMasterList=openingTypeMasterDao.findAllByOpeningTypeAndStatus(openingType,"Active");
    openingTypeMaster=openingTypeMasterList.get(0);

    additionalFeatureRes.setAdditionalFeatureId(additionalFeatureMaster.getAdditionalFeatureId());
    additionalFeatureRes.setAdditionalFeatureImage1(additionalFeatureMaster.getAdditionalFeatureImage1());
    additionalFeatureRes.setAdditionalFeatureFrameImage(additionalFeatureMaster.getAdditionalFeatureFrameImage());
    additionalFeatureRes.setOpeningType(additionalFeatureMaster.getOpeningType());
    additionalFeatureRes.setFrontType(additionalFeatureMaster.getFrontType());
    additionalFeatureRes.setStatus(additionalFeatureMaster.getStatus());
    additionalFeatureRes.setDate(additionalFeatureMaster.getDate());
    additionalFeatureRes.setHeightMax(openingTypeMaster.getHeightMax());
    additionalFeatureRes.setHeightMin(openingTypeMaster.getHeightMin());
    additionalFeatureRes.setWidthMax(openingTypeMaster.getWidthMax());
    additionalFeatureRes.setWidthMin(openingTypeMaster.getWidthMin());

    return additionalFeatureRes;
  }
}
