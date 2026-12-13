package pl.wsb.warehousemanagement.fulfillment.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.warehousemanagement.fulfillment.application.IssueOrderService;

@RestController
@RequestMapping("/api/issue-orders")
public class IssueOrderController {

    private final IssueOrderService service;

    public IssueOrderController(IssueOrderService service) {
        this.service = service;
    }
}
