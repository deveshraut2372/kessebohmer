package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.GlassMasterDao;
import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.service.GlassMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class GlassMasterServiceImpl implements GlassMasterService {

  @Autowired
  private GlassMasterDao glassMasterDao;


  @Override
  public Message saveGlassMaster(GlassMasterReq glassMasterReq) {
    Message message = new Message();

    GlassMaster glassMaster=new GlassMaster();
    BeanUtils.copyProperties(glassMasterReq,glassMaster);
    glassMaster.setStatus("Active");
    glassMaster.setDate(new Date().toString());

    try {
      glassMasterDao.save(glassMaster);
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
  public Message updateGlassMaster(GlassMasterReq glassMasterReq) {
    Message message = new Message();

    GlassMaster glassMaster=new GlassMaster();
    BeanUtils.copyProperties(glassMasterReq,glassMaster);
    glassMaster=glassMasterDao.findById(glassMasterReq.getGlassId()).get();
    glassMaster.setDate(new Date().toString());

    try {
      glassMasterDao.save(glassMaster);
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
  public List<GlassMaster> getAllListGlassMaster() {
    return glassMasterDao.findAll();
  }

  @Override
  public GlassMaster getByGlassId(String glassId) {
    return glassMasterDao.findById(glassId).get();
  }

  @Override
  public List<GlassMaster> getAllActiveGlasses(String frontType) {

    List list=new ArrayList();

    if(frontType.equalsIgnoreCase("FrameFront"))
    {
      return glassMasterDao.findAllByStatus("Active");
    }else {
      return list;
    }
  }

  @Override
  public Boolean deleteById(String glassId) {
    try {
      glassMasterDao.deleteById(glassId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

}
