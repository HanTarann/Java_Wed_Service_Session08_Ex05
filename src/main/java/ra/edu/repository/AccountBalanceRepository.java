package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.entity.AccountBalance;

public interface AccountBalanceRepository extends JpaRepository<AccountBalance, String> {
}