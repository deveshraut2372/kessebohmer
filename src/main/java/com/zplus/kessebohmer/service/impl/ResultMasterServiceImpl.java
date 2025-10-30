package com.zplus.kessebohmer.service.impl;


import com.zplus.kessebohmer.dao.ResultMasterDao;
import com.zplus.kessebohmer.dto.req.ResultMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.model.ResultMaster;
import com.zplus.kessebohmer.service.ResultMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Date;
import java.util.List;

@Service
public class ResultMasterServiceImpl implements ResultMasterService {

  @Autowired
  private ResultMasterDao resultMasterDao;


  @Override
  public Message saveResultMaster(ResultMasterReq resultMasterReq) {
    Message message = new Message();

    ResultMaster resultMaster=new ResultMaster();
    BeanUtils.copyProperties(resultMasterReq,resultMaster);
    resultMaster.setStatus("Active");
    resultMaster.setDate(new Date().toString());

    try {
      resultMasterDao.save(resultMaster);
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
  public Message updateResultMaster(ResultMasterReq resultMasterReq) {
    Message message = new Message();

    ResultMaster resultMaster=new ResultMaster();
    resultMaster=resultMasterDao.findById(resultMasterReq.getResultId()).get();
    BeanUtils.copyProperties(resultMasterReq,resultMaster);
//    resultMaster.setStatus("Active");
    resultMaster.setDate(new Date().toString());

    try {
      resultMasterDao.save(resultMaster);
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
  public List<ResultMaster> getAllListResultMaster() {
    return resultMasterDao.findAll();
  }

  @Override
  public ResultMaster getByResultId(String resultId) {
    return resultMasterDao.findById(resultId).get();
  }

  @Override
  public List<ResultMaster> getAllActiveResults() {
    return resultMasterDao.findAllByStatus("Active");
  }

  @Override
  public Boolean deleteById(String resultId) {
    try {
      resultMasterDao.deleteById(resultId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public ResultMaster getResult(String openingType, String frontType) {
    ResultMaster resultMaster=new ResultMaster();
    resultMaster=resultMasterDao.findByOpeningTypeAndFrontType(openingType,frontType);
    return resultMaster;
  }


}
