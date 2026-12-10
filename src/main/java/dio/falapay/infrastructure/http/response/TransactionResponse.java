package dio.falapay.infrastructure.http.response;

import dio.falapay.application.output.TransactionOutput;

public record TransactionResponse(String id, String category, String descricao, double amount) {
    public static TransactionResponse from(TransactionOutput output) {
        return new TransactionResponse(output.id(), output.category(), output.description(), output.value());
    }
}
