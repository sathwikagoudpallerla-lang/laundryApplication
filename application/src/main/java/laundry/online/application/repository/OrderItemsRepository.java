package laundry.online.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import laundry.online.application.entity.OrderItems;

@Repository
public interface OrderItemsRepository extends JpaRepository<OrderItems,Long> {

}
