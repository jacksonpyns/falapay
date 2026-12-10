package dio.falapay.domain;

import java.util.List;

public interface TransactionRepository { // Essa será uma camada que se comunicará com o banco de dados
    Transaction save(Transaction transaction); // Serviço de salvar
    List<Transaction> findAllByCategory(Category category); // Serviço de busca por categoria

}
