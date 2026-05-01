package laundry.online.application.repository;

import java.time.OffsetDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.transaction.Transactional;
import laundry.online.application.entity.Orders;

@Repository
public interface OrderRepository extends JpaRepository<Orders,Long> {
	@Transactional
	@Modifying
	@Query("UPDATE Orders o SET o.status=:status,o.createdAt=:createdAt WHERE o.id=:id")
	void updateStatus(@Param("status")String status,@Param("createdAt")OffsetDateTime createdAt,@Param("id") Long id);

}
