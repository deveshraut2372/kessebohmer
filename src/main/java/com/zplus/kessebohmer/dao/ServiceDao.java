package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//import com.zplus.dto.res.ServiceMasterRes;
//import com.zplus.kessebohmer.model.ServiceMaster;
//
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface ServiceDao extends JpaRepository<ServiceMaster,Integer> {
//
//    @Query("select new com.zplus.dto.res.ServiceMasterRes(sm.serviceId,sm.serviceName,sm.description,sm.image,sm.status)from ServiceMaster as sm where sm.serviceId=:serviceId")
//    Optional<ServiceMasterRes> getByServiceId(@Param("serviceId") Integer serviceId);
//
//    List findAllByStatus(String active);
//
//    @Transactional
//    @Modifying
//    @Query("delete from ServiceMaster as sm where sm.serviceId=:serviceId")
//    void deleteByServiceId(@Param("serviceId") Integer serviceId);
//}
