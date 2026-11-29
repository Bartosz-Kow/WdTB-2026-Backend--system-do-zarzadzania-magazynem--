package pl.wsb.warehousemanagement.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.warehousemanagement.account.domain.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
