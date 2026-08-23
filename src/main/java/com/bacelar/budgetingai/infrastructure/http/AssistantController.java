package com.bacelar.budgetingai.infrastructure.http;

import com.bacelar.budgetingai.infrastructure.ai.FinancialAssistantService;
import com.bacelar.budgetingai.infrastructure.http.request.AiTextRequest;
import com.bacelar.budgetingai.infrastructure.http.response.AiTextResponse;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {
    private final FinancialAssistantService financialAssistantService;

    public AssistantController(FinancialAssistantService financialAssistantService) {
        this.financialAssistantService = financialAssistantService;
    }

    @PostMapping("/text")
    public AiTextResponse text(@Valid @RequestBody AiTextRequest request) {
        return new AiTextResponse(financialAssistantService.processText(request.message()));
    }

    @PostMapping(
            value = "/audio",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = "audio/mpeg")
    public ResponseEntity<byte[]> audio(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            throw new IllegalArgumentException("O arquivo de áudio não pode estar vazio.");
        }

        byte[] audio = financialAssistantService.processAudio(file.getResource());

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("audio/mpeg"))
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename("resposta-financeira.mp3")
                                .build()
                                .toString())
                .body(audio);
    }
}
