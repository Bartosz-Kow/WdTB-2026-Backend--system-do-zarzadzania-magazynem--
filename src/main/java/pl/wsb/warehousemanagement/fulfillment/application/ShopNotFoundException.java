package pl.wsb.warehousemanagement.fulfillment.application;

public class ShopNotFoundException extends RuntimeException {

    public ShopNotFoundException(Long shopId) {
        super("Nie ma sklepu o podanym id:  " + shopId);
    }
}
