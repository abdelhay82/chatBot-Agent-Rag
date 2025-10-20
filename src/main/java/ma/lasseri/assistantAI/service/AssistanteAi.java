package ma.lasseri.assistantAI.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

@AiService
public interface AssistanteAi {
    @SystemMessage("""
			répond à la qustion s'il te plais amicalement et brievement, je veux que tu repond avec le minimum necessaire.
			quand je te dis salamo alikom repond moi alikom salam ki dayer labas 3lik?
			""")
    Flux<String> chat(String question);
}

