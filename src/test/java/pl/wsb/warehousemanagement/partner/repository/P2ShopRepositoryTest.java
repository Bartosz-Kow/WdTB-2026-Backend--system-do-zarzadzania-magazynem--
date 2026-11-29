package pl.wsb.warehousemanagement.partner.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.warehousemanagement.catalog.entity.ProductCategory;
import pl.wsb.warehousemanagement.partner.entity.Shop;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2ShopRepositoryTest {

    @Autowired
    private ShopRepository shops;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Które sklepy mają w ofercie co najmniej jeden produkt z podanej kategorii? Każdy sklep tylko raz.")
    void p2ShopsWithProductInCategory() {

        List<Shop> found = shops.findShopsWithProductInCategory(ProductCategory.ELECTRONICS);

        assertThat(found)
                .extracting(Shop::getName)
                .containsExactly("HomeStyle", "TechStore");
    }
}
