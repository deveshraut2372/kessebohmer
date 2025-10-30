package com.zplus.kessebohmer.dao;


import com.zplus.kessebohmer.dto.res.AdminResDto;
import com.zplus.kessebohmer.model.AdminMaster;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AdminDao extends MongoRepository<AdminMaster,String> {

//    @Query("select new com.zplus.dto.res.AdminResDto(am.adminId,am.adminName,am.mobileNo,am.emailId,am.status,am.address,am.password) from AdminMaster as am where am.adminId=:adminId")
    Optional<AdminResDto> getByAdminId( String adminId);

    List findAllByStatus(String active);

//    @Transactional
//    @Modifying
//    @Query("delete from AdminMaster as am where am.adminId=:adminId")
    void deleteByAdminId( String adminId);

    AdminMaster findAllByEmailId(String emailId);

//    @Transactional
//    @Modifying
//    @Query("update AdminMaster as am set am.otp=:otp where am.adminId=:adminId")
//    Integer updateOtp(String adminId,  Integer otp);

//    @Query("select am.adminId from AdminMaster as am where am.adminId=:adminId and am.password=:password ")
//    AdminMaster adminChangePassword( String adminId,  String password);

    AdminMaster findByMobileNoOrEmailId(String userName, String userName1);

  AdminMaster findByAdminIdAndPassword(String adminId, String password);
}
