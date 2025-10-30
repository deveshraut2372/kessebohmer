package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.NarrowMasterDao;
import com.zplus.kessebohmer.dto.req.GlassMasterReq;
import com.zplus.kessebohmer.dto.req.NarrowMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.GlassMaster;
import com.zplus.kessebohmer.model.NarrowMaster;
import com.zplus.kessebohmer.service.NarrowMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class NarrowMasterServiceImpl implements NarrowMasterService {

  @Autowired
  private NarrowMasterDao narrowMasterDao;


  @Override
  public Message saveNarrowMaster(NarrowMasterReq narrowMasterReq) {
    Message message = new Message();

    NarrowMaster narrowMaster=new NarrowMaster();
    BeanUtils.copyProperties(narrowMasterReq,narrowMaster);
    narrowMaster.setStatus("Active");
    narrowMaster.setDate(new Date().toString());

    try {
      narrowMasterDao.save(narrowMaster);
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
  public Message updateNarrowMaster(NarrowMasterReq narrowMasterReq) {
    Message message = new Message();

    NarrowMaster narrowMaster=new NarrowMaster();
    BeanUtils.copyProperties(narrowMasterReq,narrowMaster);
    narrowMaster.setNarrowId(narrowMasterReq.getNarrowId());
    narrowMaster.setStatus("Active");
    narrowMaster.setDate(new Date().toString());

    try {
      narrowMasterDao.save(narrowMaster);
      message.setMessage("Record  Update  successfully ");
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
  public List<NarrowMaster> getAllListNarrowMaster() {
    return narrowMasterDao.findAll();
  }

  @Override
  public NarrowMaster getByNarrowId(String narrowId) {
    return narrowMasterDao.findById(narrowId).get();
  }

  @Override
  public Boolean deleteById(String narrowId) {
    try {
      narrowMasterDao.deleteById(narrowId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }

  @Override
  public List<NarrowMaster> getAllActiveNarrow() {
    List<NarrowMaster> narrowMasterList=new ArrayList<>();
    narrowMasterList=narrowMasterDao.findAllByStatus("Active");
    return narrowMasterList;
  }


}
