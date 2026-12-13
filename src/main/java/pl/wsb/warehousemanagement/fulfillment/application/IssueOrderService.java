package pl.wsb.warehousemanagement.fulfillment.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.warehousemanagement.fulfillment.dto.IssueOrderResponseDTO;
import pl.wsb.warehousemanagement.fulfillment.dto.NewIssueOrderRequestDTO;
import pl.wsb.warehousemanagement.fulfillment.dto.ProductIssueTotalDTO;
import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrder;
import pl.wsb.warehousemanagement.fulfillment.entity.IssueOrderStatus;
import pl.wsb.warehousemanagement.fulfillment.repository.IssueOrderLineRepository;
import pl.wsb.warehousemanagement.fulfillment.repository.IssueOrderRepository;
import pl.wsb.warehousemanagement.partner.entity.Shop;
import pl.wsb.warehousemanagement.partner.repository.ShopRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class IssueOrderService {

    private final IssueOrderRepository issueOrders;
    private final IssueOrderLineRepository issueOrderLines;
    private final ShopRepository shops;

    public IssueOrderService(IssueOrderRepository issueOrders, IssueOrderLineRepository issueOrderLines,
                             ShopRepository shops) {
        this.issueOrders = issueOrders;
        this.issueOrderLines = issueOrderLines;
        this.shops = shops;
    }

    public List<IssueOrderResponseDTO> all() {
        return issueOrders.findAll().stream().map(IssueOrderResponseDTO::from).toList();
    }

    @Transactional
    public IssueOrderResponseDTO create(NewIssueOrderRequestDTO request) {
        Shop shop = shops.findById(request.getShopId())
                .orElseThrow(() -> new ShopNotFoundException(request.getShopId()));
        String number = "ZW/2026/%04d".formatted(issueOrders.count() + 1);
        IssueOrder saved = issueOrders.save(new IssueOrder(number, IssueOrderStatus.NEW, LocalDateTime.now(),
                request.getRecipientName(), request.getDeliveryAddress(), shop));
        return IssueOrderResponseDTO.from(saved);
    }

    public IssueOrderResponseDTO byId(Long id) {
        return issueOrders.findById(id)
                .map(IssueOrderResponseDTO::from)
                .orElseThrow(() -> new IssueOrderNotFoundException(id));
    }

    public List<ProductIssueTotalDTO> mostIssuedProducts() {
        return issueOrderLines.findMostIssuedProducts().stream()
                .map(ProductIssueTotalDTO::from)
                .toList();
    }
}
