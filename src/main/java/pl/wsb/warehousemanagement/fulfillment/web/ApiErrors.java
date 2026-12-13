package pl.wsb.warehousemanagement.fulfillment.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.warehousemanagement.fulfillment.application.IssueOrderNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(IssueOrderNotFoundException.class)
    public ProblemDetail issueOrderNotFound(IssueOrderNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }
}
