package pl.wsb.warehousemanagement.fulfillment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrder;

import java.util.List;

public interface IssueOrderRepository extends JpaRepository<IssueOrder, Long> {

    // P1: zlecenia wydania sklepu o podanym NIP, od najnowszego
    List<IssueOrder> findByShop_TaxIdOrderByRequestedAtDesc(String taxId);
}
