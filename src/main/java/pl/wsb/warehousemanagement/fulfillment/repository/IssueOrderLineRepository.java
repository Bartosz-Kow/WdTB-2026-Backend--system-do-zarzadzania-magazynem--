package pl.wsb.warehousemanagement.fulfillment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrderLine;

import java.util.List;

public interface IssueOrderLineRepository extends JpaRepository<IssueOrderLine, Long> {

    @Query("""
            select p.sku as sku, p.name as productName, sum(l.quantity) as totalQuantity
            from IssueOrderLine l
            join l.product p
            group by p.sku, p.name
            order by sum(l.quantity) desc
            """)
    List<ProductIssueTotal> findMostIssuedProducts();
}
