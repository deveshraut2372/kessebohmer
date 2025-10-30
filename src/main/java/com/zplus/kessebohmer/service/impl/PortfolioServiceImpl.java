package com.zplus.kessebohmer.service.impl;//package com.zplus.service.impl;
//
//import com.zplus.dao.PortfolioDao;
//import com.zplus.dao.ProjectStatisticsDao;
//import com.zplus.dto.req.PortfolioMasterReqDto;
//import com.zplus.dto.res.Message;
//import com.zplus.kessebohmer.model.PortfolioMaster;
//
//import com.zplus.service.PortfolioService;
//import org.springframework.beans.BeanUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//
//import org.springframework.stereotype.Service;
//
//
//import java.util.Date;
//import java.util.List;
//import java.util.Optional;
//
//
//@Service
//public class PortfolioServiceImpl implements PortfolioService {
//    @Autowired
//    private PortfolioDao portfolioDao;
//    @Autowired
//    private ProjectStatisticsDao projectStatisticsDao;
//
//    @Override
//    public Message savePortfolioData(PortfolioMasterReqDto portfolioMasterReqDto) {
//        Message message = new Message();
//
//        PortfolioMaster portfolioMaster=new PortfolioMaster();
//        BeanUtils.copyProperties(portfolioMasterReqDto,portfolioMaster);
//
//        portfolioMaster.setDate(new Date());
//
//        if(portfolioDao.existsByProjectType(portfolioMasterReqDto.getProjectType()))
//        {
//            try {
//                PortfolioMaster portfolioMaster1 = portfolioDao.save(portfolioMaster);
//                portfolioMaster.setPortfolioId(portfolioMasterReqDto.getPortfolioId());
//                portfolioMaster.setProjectType(portfolioMasterReqDto.getProjectType());
//                message.setMessage("Record Update successfully  ");
//                message.setFlag(true);
//                return message;
//            } catch (Exception e) {
//                e.printStackTrace();
//                message.setMessage("Record Does Not Update ");
//                message.setFlag(false);
//                return message;
//            }
//        }else {
//
//            try {
//                PortfolioMaster portfolioMaster1 = portfolioDao.save(portfolioMaster);
//                message.setMessage("Record Save successfully  ");
//                message.setFlag(true);
//                return message;
//            }catch (Exception e) {
//                e.printStackTrace();
//                message.setMessage("Record Does Not Save ");
//                message.setFlag(false);
//                return message;
//            }
//        }
//
//    }
//    @Override
//    public Message updatePortfolioData(PortfolioMasterReqDto portfolioMasterReqDto) {
//        Message message = new Message();
//
//        PortfolioMaster portfolioMaster=new PortfolioMaster();
//        BeanUtils.copyProperties(portfolioMasterReqDto,portfolioMaster);
//        portfolioMaster.setPortfolioId(portfolioMaster.getPortfolioId());
//        portfolioMaster.setStatus("Active");
//        portfolioMaster.setDate(new Date());
//
//        try {
//            PortfolioMaster portfolioMaster1 = portfolioDao.save(portfolioMaster);
//            message.setMessage("Record  Update successfully  ");
//            message.setFlag(true);
//            return message;
//        } catch (Exception e) {
//            e.printStackTrace();
//            message.setMessage("Record Does Not Update ");
//            message.setFlag(false);
//            return message;
//        }
//    }
//
//    @Override
//    public List<PortfolioMaster> getAllListProtfolioMaster() {
//        return portfolioDao.findAll();
//    }
//
//    @Override
//    public PortfolioMaster getByPortfolioId(Integer portfolioId) {
//        PortfolioMaster portfolioMaster=new PortfolioMaster();
//        try {
//            Optional<PortfolioMaster> portfolioMasterOptional=portfolioDao.findById(portfolioId);
//            portfolioMasterOptional.ifPresent(settingMaster -> BeanUtils.copyProperties(settingMaster, portfolioMaster));
//            return portfolioMaster;
//        }
//        catch (Exception e) {
//            e.printStackTrace();
//            return portfolioMaster;
//        }
//    }
//
//    @Override
//    public List getActiveListPortfolioMaster() {
//        List<PortfolioMaster> list=portfolioDao.findByPoryfolioStatus();
//        return list;
//    }
//
//    @Override
//    public Boolean deleteById(Integer portfolioId) {
//        Boolean flag=false;
//        try {
//            portfolioDao.deleteById(portfolioId);
//            flag=true;
//        }catch (Exception e)
//        {
//            e.printStackTrace();
//            flag=false;
//        }
//        return flag;
//    }
//
//    @Override
//    public List searchProductTypeWiseList(String searchText) {
//        List<PortfolioMaster> portfolioMasterList=portfolioDao.searchTopicWiseList(searchText);
//        return portfolioMasterList;
//    }
//
//
//}
//
