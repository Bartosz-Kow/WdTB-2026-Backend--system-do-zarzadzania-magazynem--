package pl.wsb.warehousemanagement.fulfillment.dto;

import pl.wsb.warehousemanagement.fulfillment.repository.ProductIssueTotal;

public class ProductIssueTotalDTO {

    private final String sku;
    private final String productName;
    private final Long totalQuantity;

    public ProductIssueTotalDTO(String sku, String productName, Long totalQuantity) {
        this.sku = sku;
        this.productName = productName;
        this.totalQuantity = totalQuantity;
    }

    public static ProductIssueTotalDTO from(ProductIssueTotal t) {
        return new ProductIssueTotalDTO(t.getSku(), t.getProductName(), t.getTotalQuantity());
    }

    public String getSku() { return sku; }
    public String getProductName() { return productName; }
    public Long getTotalQuantity() { return totalQuantity; }
}
