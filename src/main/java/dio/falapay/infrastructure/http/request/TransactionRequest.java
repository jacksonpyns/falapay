package dio.falapay.infrastructure.http.request;

import dio.falapay.application.input.PersistTransactionInput;
import dio.falapay.domain.Category;

public record TransactionRequest(String description, Category category, long amount) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description, amount, category);
    }
}
