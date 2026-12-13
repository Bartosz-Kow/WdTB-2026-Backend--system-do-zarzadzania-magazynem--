package pl.wsb.warehousemanagement.fulfillment.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.warehousemanagement.fulfillment.application.IssueOrderService;
import pl.wsb.warehousemanagement.fulfillment.dto.IssueOrderResponseDTO;
import pl.wsb.warehousemanagement.fulfillment.dto.NewIssueOrderRequestDTO;
import pl.wsb.warehousemanagement.fulfillment.dto.ProductIssueTotalDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/issue-orders")
public class IssueOrderController {

    private final IssueOrderService service;

    public IssueOrderController(IssueOrderService service) {
        this.service = service;
    }

    @GetMapping
    public List<IssueOrderResponseDTO> all() {
        return service.all();
    }

    @PostMapping
    public ResponseEntity<IssueOrderResponseDTO> create(@Valid @RequestBody NewIssueOrderRequestDTO request) {
        IssueOrderResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(location).body(saved);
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
