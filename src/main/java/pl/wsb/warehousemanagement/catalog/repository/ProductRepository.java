package pl.wsb.warehousemanagement.catalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.warehousemanagement.catalog.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
