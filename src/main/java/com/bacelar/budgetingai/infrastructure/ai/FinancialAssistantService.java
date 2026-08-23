package com.bacelar.budgetingai.infrastructure.ai;

import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class FinancialAssistantService {
    private final TranscriptionModel transcriptionModel;
    private final ChatClient chatClient;
    private final TextToSpeechModel textToSpeechModel;

    public FinancialAssistantService(
            TranscriptionModel transcriptionModel,
            @Qualifier("financialChatClient") ChatClient financialChatClient,
            TextToSpeechModel textToSpeechModel) {
        this.transcriptionModel = transcriptionModel;
        this.chatClient = financialChatClient;
        this.textToSpeechModel = textToSpeechModel;
    }

    public String processText(String userMessage) {
        if (userMessage == null || userMessage.isBlank()) {
            throw new IllegalArgumentException("A mensagem não pode ser vazia.");
        }

        return chatClient.prompt()
                .user(userMessage.trim())
                .call()
                .content();
    }

    public byte[] processAudio(Resource audioResource) {
        var transcription = transcriptionModel.transcribe(audioResource);
        var response = processText(transcription);
        return textToSpeechModel.call(response);
    }
}
