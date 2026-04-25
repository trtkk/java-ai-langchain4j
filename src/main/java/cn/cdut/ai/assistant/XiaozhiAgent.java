package cn.cdut.ai.assistant;

import dev.langchain4j.service.*;
import dev.langchain4j.service.spring.AiService;
import reactor.core.publisher.Flux;

@AiService(
        wiringMode = dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT,
        streamingChatModel = "qwenStreamingChatModel",
        chatMemoryProvider = "chatMemoryProviderXiaozhi",
        contentRetriever = "dashScopeContentRetriever"
)
public interface XiaozhiAgent {

    Flux<String> chat(@MemoryId Long memoryId, @UserMessage String userMessage);
}