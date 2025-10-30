package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//import com.zplus.dto.res.EnquiryResDto;
//import com.zplus.kessebohmer.model.EnquiryMaster;
//
//
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//
//import java.util.Optional;
//
//@Repository
//public interface EnquiryDao extends JpaRepository<EnquiryMaster,Integer> {
//
//    @Query("select new com.zplus.dto.res.EnquiryResDto(em.enquiryId,em.fullName,em.phoneNo,em.emailId,em.status,em.date,em.serviceMaster.serviceId)from EnquiryMaster as em where em.enquiryId=:enquiryId")
//    Optional<EnquiryResDto> getByEnquiryId(@Param("enquiryId") Integer enquiryId);
//}
