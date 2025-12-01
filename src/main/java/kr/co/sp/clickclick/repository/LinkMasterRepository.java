package kr.co.sp.clickclick.repository;

import kr.co.sp.clickclick.entity.LinkMaster;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LinkMasterRepository extends JpaRepository<LinkMaster, Long> {
}
