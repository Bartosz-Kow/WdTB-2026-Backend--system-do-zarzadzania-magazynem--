package pl.wsb.warehousemanagement.fulfillment.application;

public class IssueOrderNotFoundException extends RuntimeException {

    public IssueOrderNotFoundException(Long id) {
        super("Nie ma zlecenia wydania o id " + id);
    }
}
