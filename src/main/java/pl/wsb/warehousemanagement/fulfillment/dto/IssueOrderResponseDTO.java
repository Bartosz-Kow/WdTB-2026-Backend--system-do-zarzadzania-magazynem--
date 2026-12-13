package pl.wsb.warehousemanagement.fulfillment.dto;

import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrder;
import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrderStatus;

import java.time.LocalDateTime;

public class IssueOrderResponseDTO {

    private final Long id;
    private final String orderNumber;
    private final IssueOrderStatus status;
    private final LocalDateTime requestedAt;
    private final String recipientName;
    private final String deliveryAddress;
    private final String shopName;

    public IssueOrderResponseDTO(Long id, String orderNumber, IssueOrderStatus status, LocalDateTime requestedAt,
            String recipientName, String deliveryAddress, String shopName) {
        this.id = id;
        this.orderNumber = orderNumber;
        this.status = status;
        this.requestedAt = requestedAt;
        this.recipientName = recipientName;
        this.deliveryAddress = deliveryAddress;
        this.shopName = shopName;
    }

    public static IssueOrderResponseDTO from(IssueOrder o) {
        return new IssueOrderResponseDTO(o.getId(), o.getOrderNumber(), o.getStatus(), o.getRequestedAt(),
                o.getRecipientName(), o.getDeliveryAddress(), o.getShop().getName());
    }

    public Long getId() {
        return id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public IssueOrderStatus getStatus() {
        return status;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public String getShopName() {
        return shopName;
    }
}
