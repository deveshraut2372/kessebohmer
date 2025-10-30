package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.AboutUsDao;
import com.zplus.kessebohmer.dto.req.AboutUsMasterReqDto;
import com.zplus.kessebohmer.model.AboutUsMaster;
import com.zplus.kessebohmer.service.AboutUsMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AboutUsMasterServiceImpl implements AboutUsMasterService {

    @Autowired
    private AboutUsDao aboutUsDao;

    @Override
    public Boolean create(AboutUsMasterReqDto aboutUsMasterReqDto) {
        com.zplus.kessebohmer.model.AboutUsMaster aboutUsMaster=new com.zplus.kessebohmer.model.AboutUsMaster();
        BeanUtils.copyProperties(aboutUsMasterReqDto,aboutUsMaster);
        aboutUsMaster.setStatus("Active");

        List list=new ArrayList();
        list=aboutUsDao.findAll();

        try {
            aboutUsDao.save(aboutUsMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean update(AboutUsMasterReqDto aboutUsMasterReqDto) {
        com.zplus.kessebohmer.model.AboutUsMaster aboutUsMaster=new AboutUsMaster();

        BeanUtils.copyProperties(aboutUsMasterReqDto,aboutUsMaster);
        aboutUsMaster.setAboutUsId(aboutUsMasterReqDto.getAboutUsId());
        try {
            aboutUsDao.save(aboutUsMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public AboutUsMaster getByAboutUsId(String aboutUsId) {
        AboutUsMaster aboutUsMaster=new AboutUsMaster();
        try {
            Optional<AboutUsMaster> aboutUsMaster1=aboutUsDao.findById(aboutUsId);
            aboutUsMaster1.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, aboutUsMaster));
            return aboutUsMaster;
        }
        catch (Exception e) {
            e.printStackTrace();
            return aboutUsMaster;
        }
    }

    @Override
    public List getAllAboutUs() {
        return aboutUsDao.findAll();
    }

    @Override
    public List activeAboutUs() {
      List<AboutUsMaster> aboutUsMasters=new ArrayList<>();
      aboutUsMasters= aboutUsDao.findAllByStatus("Active");
      return aboutUsMasters;

    }

    @Override
    public Boolean deleteById(String aboutUsId) {
        Boolean flag=false;
        try {
            aboutUsDao.deleteById(aboutUsId);
            flag=true;
        }catch (Exception e)
        {
            e.printStackTrace();
            flag=false;
        }
        return flag;
    }
}
