package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.StockOrder;

public interface StockOrderRepository extends JpaRepository<StockOrder, Long> {
}