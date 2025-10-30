package com.zplus.kessebohmer.dao;//package com.zplus.dao;
//
//import com.zplus.dto.res.CareerPortalRes;
//import com.zplus.kessebohmer.model.CareerPortal;
//
//import org.springframework.data.jpa.repository.Modifying;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface CareerPortalDao extends JpaRepository<CareerPortal,Integer> {
//
//    @Query("select new com.zplus.dto.res.CareerPortalRes(cm.careerId,cm.designation,cm.experience,cm.keySkill,cm.jobDescription,cm.Package,cm.postDate,cm.status,cm.images) from CareerPortal as cm where cm.careerId=:careerId")
//    Optional<CareerPortalRes> getByCareerId(@Param("careerId") Integer careerId);
//
//    List findAllByStatus(String active);
//
//    @Transactional
//    @Modifying
//    @Query("delete from CareerPortal as cm where cm.careerId=:careerId")
//    void deleteByCareerId(@Param("careerId") Integer careerId);
//}
