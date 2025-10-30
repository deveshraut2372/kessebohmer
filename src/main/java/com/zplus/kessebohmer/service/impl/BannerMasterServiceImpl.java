package com.zplus.kessebohmer.service.impl;


import com.zplus.kessebohmer.dao.BannerDao;
import com.zplus.kessebohmer.dto.req.BannerMasterReqDto;
import com.zplus.kessebohmer.model.BannerMaster;

import com.zplus.kessebohmer.service.BannerMasterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BannerMasterServiceImpl implements BannerMasterService {

    @Autowired
    private BannerDao bannerDao;

    @Override
    public Boolean createBannerData(BannerMasterReqDto bannerMasterReqDto) {
        BannerMaster bannerMaster = new BannerMaster();
        BeanUtils.copyProperties(bannerMasterReqDto, bannerMaster);

        bannerMaster.setDate(new Date().toString());
        try {
            bannerDao.save(bannerMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean updateBannerData(BannerMasterReqDto bannerMasterReqDto) {

        BannerMaster bannerMaster = new BannerMaster();

        BeanUtils.copyProperties(bannerMasterReqDto, bannerMaster);
        bannerMaster.setBannerId(bannerMasterReqDto.getBannerId());
        bannerMaster.setDate(new Date().toString());
        bannerMaster.setStatus("Active");

        try {
            bannerDao.save(bannerMaster);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Boolean deleteById(String bannerId) {
        Boolean flag=false;
        try {
            bannerDao.deleteById(bannerId);
            flag=true;
        }catch (Exception e)
        {
            e.printStackTrace();
            flag=false;
        }
        return flag;
    }

    @Override
    public List<BannerMaster> getAllListBannerMaster() {
        List<BannerMaster> list=new ArrayList<>();
        list= bannerDao.findAll();
        return list;
    }

    @Override
    public BannerMaster getByBannerId(String bannerId) {
        BannerMaster bannerMaster=new BannerMaster();
        try {
            Optional<BannerMaster> bannerMasterOptional=bannerDao.findById(bannerId);
            bannerMasterOptional.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, bannerMaster));
            return bannerMaster;
        }
        catch (Exception e) {
            e.printStackTrace();
            return bannerMaster;
        }
    }

    @Override
    public List getActiveListBannerMaster() {
        List<BannerMaster> list=bannerDao.findByStatus("Active");
        return list;
    }


}





