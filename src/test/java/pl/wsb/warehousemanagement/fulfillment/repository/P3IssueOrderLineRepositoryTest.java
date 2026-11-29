package pl.wsb.warehousemanagement.fulfillment.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3IssueOrderLineRepositoryTest {

    @Autowired
    private IssueOrderLineRepository issueOrderLines;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Które produkty są najczęściej wydawane z magazynu? SKU, nazwa produktu, łączna ilość, od największej.")
    void p3MostIssuedProducts() {
        List<ProductIssueTotal> found = issueOrderLines.findMostIssuedProducts();

        assertThat(found)
                .extracting(ProductIssueTotal::getSku, ProductIssueTotal::getProductName,
                        ProductIssueTotal::getTotalQuantity)
                .containsExactly(
                        tuple("CLOTH-JKT-042", "Kurtka przeciwdeszczowa", 7L),
                        tuple("HOME-LAMP-014", "Lampka biurkowa LED", 3L),
                        tuple("ELEC-USB-C-001", "Ładowarka USB-C 65 W", 2L));
    }
}
