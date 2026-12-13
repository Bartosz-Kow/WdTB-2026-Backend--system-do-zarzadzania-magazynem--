package pl.wsb.warehousemanagement.fulfillment.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.warehousemanagement.fulfillment.dto.IssueOrderResponseDTO;
import pl.wsb.warehousemanagement.fulfillment.dto.ProductIssueTotalDTO;
import pl.wsb.warehousemanagement.fulfillment.repository.IssueOrderLineRepository;
import pl.wsb.warehousemanagement.fulfillment.repository.IssueOrderRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class IssueOrderService {

    private final IssueOrderRepository issueOrders;
    private final IssueOrderLineRepository issueOrderLines;

    public IssueOrderService(IssueOrderRepository issueOrders, IssueOrderLineRepository issueOrderLines) {
        this.issueOrders = issueOrders;
        this.issueOrderLines = issueOrderLines;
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
