package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.MaterialMasterDao;
import com.zplus.kessebohmer.dto.req.MaterialMasterReq;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FrontTypeMaster;
import com.zplus.kessebohmer.model.MaterialMaster;
import com.zplus.kessebohmer.service.MaterialMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class MaterialMasterServiceImpl implements MaterialMasterService {

  @Autowired
  private  MaterialMasterDao materialMasterDao;

  @Override
  public Message saveMaterialMaster(MaterialMasterReq materialMasterReq) {
    Message message = new Message();

    MaterialMaster materialMaster=new MaterialMaster();
    BeanUtils.copyProperties(materialMasterReq,materialMaster);
    materialMaster.setStatus("Active");
    materialMaster.setDate(new Date().toString());

    try {
      materialMasterDao.save(materialMaster);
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
  public Message updateMaterialMaster(MaterialMasterReq materialMasterReq) {
    Message message = new Message();

    MaterialMaster materialMaster=new MaterialMaster();
    BeanUtils.copyProperties(materialMasterReq,materialMaster);
    materialMaster.setMaterialId(materialMasterReq.getMaterialId());
    materialMasterReq.setStatus("Active");
    materialMasterReq.setDate(new Date());

    try {
      materialMasterDao.save(materialMaster);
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
  public List<MaterialMaster> getAllListMaterialMaster() {

    List<MaterialMaster> materialMasters=new ArrayList<>();
    materialMasters=materialMasterDao.findAll();
    return materialMasters;
  }

  @Override
  public MaterialMaster getByMaterialId(String materialId) {
    MaterialMaster materialMaster=materialMasterDao.findById(materialId).get();
    return materialMaster;
  }

  @Override
  public List<MaterialMaster> getAllActiveMaterials() {
    List<MaterialMaster> materialMasters=new ArrayList<>();
    materialMasters=materialMasterDao.findAllByStatus("Active");
    return materialMasters;
  }

  @Override
  public Boolean deleteById(String materialId) {
    try {
      materialMasterDao.deleteById(materialId);
      return true;
    }catch (Exception e)
    {
      e.printStackTrace();
      return false;
    }
  }
}
