package pl.wsb.warehousemanagement.fulfillment.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.warehousemanagement.fulfillment.repository.IssueOrderLineRepository;
import pl.wsb.warehousemanagement.fulfillment.repository.IssueOrderRepository;

@Service
@Transactional(readOnly = true)
public class IssueOrderService {

    private final IssueOrderRepository issueOrders;
    private final IssueOrderLineRepository issueOrderLines;

    public IssueOrderService(IssueOrderRepository issueOrders, IssueOrderLineRepository issueOrderLines) {
        this.issueOrders = issueOrders;
        this.issueOrderLines = issueOrderLines;
    }
}
