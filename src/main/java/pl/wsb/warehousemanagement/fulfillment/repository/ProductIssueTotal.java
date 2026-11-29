package pl.wsb.warehousemanagement.fulfillment.repository;

public interface ProductIssueTotal {

    String getSku();

    String getProductName();

    Long getTotalQuantity();
}
