package com.bacelar.budgetingai.infrastructure.http;

import com.bacelar.budgetingai.application.*;
import com.bacelar.budgetingai.application.output.CategorySummaryOutput;
import com.bacelar.budgetingai.domain.Category;
import com.bacelar.budgetingai.infrastructure.http.request.TransactionRequest;
import com.bacelar.budgetingai.infrastructure.http.response.TransactionResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;
    private final ListAllTransactionsUseCase listAllTransactionsUseCase;
    private final GetCategorySummaryUseCase getCategorySummaryUseCase;

    public TransactionController(
            PersistTransactionUseCase persistTransactionUseCase,
            ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase,
            ListAllTransactionsUseCase listAllTransactionsUseCase,
            GetCategorySummaryUseCase getCategorySummaryUseCase) {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
        this.listAllTransactionsUseCase = listAllTransactionsUseCase;
        this.getCategorySummaryUseCase = getCategorySummaryUseCase;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(@Valid @RequestBody TransactionRequest request) {
        return TransactionResponse.from(persistTransactionUseCase.execute(request.toInput()));
    }

    @GetMapping
    public List<TransactionResponse> listAll() {
        return listAllTransactionsUseCase.execute()
                .stream()
                .map(TransactionResponse::from)
                .toList();
    }

    @GetMapping("/category/{category}")
    public List<TransactionResponse> listByCategory(@PathVariable Category category) {
        return listTransactionsByCategoryUseCase.execute(category)
                .stream()
                .map(TransactionResponse::from)
                .toList();
    }

    @GetMapping("/category/{category}/summary")
    public CategorySummaryOutput categorySummary(@PathVariable Category category) {
        return getCategorySummaryUseCase.execute(category);
    }
}
