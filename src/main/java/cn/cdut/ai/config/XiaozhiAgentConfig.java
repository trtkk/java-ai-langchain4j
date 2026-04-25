package cn.cdut.ai.config;

import cn.cdut.ai.store.MongoChatMemoryStore;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class XiaozhiAgentConfig {

    @Autowired
    private MongoChatMemoryStore mongoChatMemoryStore;

    @Bean
    ChatMemoryProvider chatMemoryProviderXiaozhi() {
        return memoryId -> MessageWindowChatMemory.builder()
                .id(memoryId)
                .maxMessages(20)
                .chatMemoryStore(mongoChatMemoryStore)
                .build();
    }

    @Bean
    @Primary
    public ContentRetriever dashScopeContentRetriever() {
        // 使用LangChain4j内置的DashScope模型而不是手动调用API
        return (query) -> {
            // 这里应该实现从DashScope检索内容的逻辑
            // 目前返回空列表，实际应用中需要实现具体的检索逻辑
            return java.util.Collections.emptyList();
        };
    }
}