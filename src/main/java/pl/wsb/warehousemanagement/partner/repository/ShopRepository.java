package pl.wsb.warehousemanagement.partner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.warehousemanagement.catalog.entity.ProductCategory;
import pl.wsb.warehousemanagement.partner.entity.Shop;

import java.util.List;

public interface ShopRepository extends JpaRepository<Shop, Long> {

    @Query("""
            select distinct s
            from Shop s
            join s.products p
            where p.category = :category
            order by s.name
            """)
    List<Shop> findShopsWithProductInCategory(@Param("category") ProductCategory category);
}
