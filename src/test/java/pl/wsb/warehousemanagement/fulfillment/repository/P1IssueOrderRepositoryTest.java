package pl.wsb.warehousemanagement.fulfillment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrder;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P1IssueOrderRepositoryTest {

    @Autowired
    private IssueOrderRepository issueOrders;

    @Test
    @Sql("/sql/p1.sql")
    @DisplayName("P1 Jakie zlecenia wydania złożył sklep o podanym numerze NIP? Od najnowszego.")
    void p1OrdersOfShopByTaxId() {
        // TechStore (NIP 8971234560): 1 zlecenie z data.sql + 2 z p1.sql
        List<IssueOrder> found = issueOrders.findByShop_TaxIdOrderByRequestedAtDesc("8971234560");

        assertThat(found)
                .extracting(IssueOrder::getOrderNumber)
                .containsExactly("ZW/2026/0102", "ZW/2026/0101", "ZW/2026/0001");
    }
}
