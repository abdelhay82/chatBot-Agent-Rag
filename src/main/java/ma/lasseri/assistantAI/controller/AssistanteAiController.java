package ma.lasseri.assistantAI.controller;

import lombok.AllArgsConstructor;
import ma.lasseri.assistantAI.service.AssistanteAi;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@AllArgsConstructor
@CrossOrigin("*")
public class AssistanteAiController {
    private AssistanteAi assistanteAi;

    @PostMapping("/askAssistante")
    public Flux<String> askAssistante(@RequestParam(defaultValue = "bonjour") String message){
        return assistanteAi.chat(message);
    }
}
