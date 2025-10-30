package com.zplus.kessebohmer.service.impl;

import com.zplus.kessebohmer.dao.FooterDao;
import com.zplus.kessebohmer.dto.req.FooterMasterReqDto;
import com.zplus.kessebohmer.dto.res.Message;
import com.zplus.kessebohmer.model.FooterMaster;
import com.zplus.kessebohmer.service.FooterService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class FooterServiceImpl implements FooterService {

    @Autowired
    private FooterDao footerDao;

    @Override
    public Message saveFooterMaster(FooterMasterReqDto footerMasterReqDto) {
        Message message = new Message();

        FooterMaster footerMaster=new com.zplus.kessebohmer.model.FooterMaster();

        BeanUtils.copyProperties(footerMasterReqDto,footerMaster);
        footerMaster.setStatus("Active");
        footerMaster.setDate(new Date().toString());

        try {
            footerDao.deleteAll();
            footerDao.save(footerMaster);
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
    public Message updateFooterMaster(FooterMasterReqDto footerMasterReqDto) {
        Message message = new Message();

        FooterMaster footerMaster=new FooterMaster();

        BeanUtils.copyProperties(footerMasterReqDto,footerMaster);
        footerMaster.setFooterId(footerMasterReqDto.getFooterId());
//        footerMaster.setStatus("Active");
        footerMaster.setDate(new Date().toString());

        try {
            footerDao.save(footerMaster);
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
    public List<FooterMaster> getAllListFooterMaster() {

        List<FooterMaster> footerMasterList=footerDao.findAll();
        return footerMasterList;
    }

    @Override
    public FooterMaster getByFooterId(String footerId) {

        FooterMaster footerMaster1=new FooterMaster();

        try {
            Optional<FooterMaster> footerMaster = footerDao.findById(footerId);
            footerMaster.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, footerMaster1));
            return footerMaster1;
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return footerMaster1;
        }
    }

    @Override
    public FooterMaster getAllActiveFooters() {

        FooterMaster footerMasterList=new FooterMaster();

        try {

             footerMasterList = footerDao.getByStatus();
            return footerMasterList;
        }catch (Exception e)
        {
            e.printStackTrace();
            return footerMasterList;
        }

    }

    @Override
    public Boolean deleteById(String footerId) {

        try {
            footerDao.deleteById(footerId);
            return true;
        }catch (Exception e)
        {
            e.printStackTrace();
            return false;
        }
    }


}


