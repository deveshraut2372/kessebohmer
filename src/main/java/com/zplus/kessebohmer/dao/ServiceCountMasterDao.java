package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//import com.zplus.dto.res.ServiceCountMasterResDto;
//import com.zplus.kessebohmer.model.ServiceCountMaster;
//
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface ServiceCountMasterDao extends JpaRepository<ServiceCountMaster,Integer> {
//    List findAllByStatus(String active);
//
//@Query("select new com.zplus.dto.res.ServiceCountMasterResDto(scm.serviceCountId,scm.softwareDevelopCount,scm.websiteDevelopCount,scm.appsDevelopCount,scm.projectDeliverCount,scm.status) from ServiceCountMaster as scm where scm.serviceCountId=:serviceCountId ")
//    Optional<ServiceCountMasterResDto> getByserviceCountId(@Param("serviceCountId") Integer serviceCountId);
//}
