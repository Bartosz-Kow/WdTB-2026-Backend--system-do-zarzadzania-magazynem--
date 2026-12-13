package pl.wsb.warehousemanagement.fulfillment.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.warehousemanagement.fulfillment.application.IssueOrderService;
import pl.wsb.warehousemanagement.fulfillment.dto.IssueOrderResponseDTO;
import pl.wsb.warehousemanagement.fulfillment.dto.ProductIssueTotalDTO;

import java.util.List;

@RestController
@RequestMapping("/api/issue-orders")
public class IssueOrderController {

    private final IssueOrderService service;

    public IssueOrderController(IssueOrderService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public IssueOrderResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/reports/most-issued-products")
    public List<ProductIssueTotalDTO> mostIssuedProducts() {
        return service.mostIssuedProducts();
    }
}
