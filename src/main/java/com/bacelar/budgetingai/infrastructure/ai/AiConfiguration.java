package com.bacelar.budgetingai.infrastructure.ai;

import com.bacelar.budgetingai.application.*;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class AiConfiguration {

    @Bean
    ChatClient financialChatClient(
            ChatClient.Builder builder,
            @Value("classpath:prompts/system-message.st") Resource systemPrompt,
            PersistTransactionUseCase persistTransactionUseCase,
            ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase,
            ListAllTransactionsUseCase listAllTransactionsUseCase,
            GetCategorySummaryUseCase getCategorySummaryUseCase) {

        return builder
                .defaultSystem(systemPrompt)
                .defaultTools(
                        persistTransactionUseCase,
                        listTransactionsByCategoryUseCase,
                        listAllTransactionsUseCase,
                        getCategorySummaryUseCase)
                .build();
    }
}
