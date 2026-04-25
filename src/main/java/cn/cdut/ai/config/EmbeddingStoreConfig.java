package cn.cdut.ai.config;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class EmbeddingStoreConfig {

    @Autowired
    private EmbeddingModel embeddingModel;

    /**
     * 提供一个本地的内存嵌入存储，用于开发和测试
     * 实际部署时应使用阿里百炼平台内置的知识库功能
     */
    @Bean
    @Primary
    public EmbeddingStore embeddingStore() {
        // 使用内存嵌入存储替代Pinecone
        return new InMemoryEmbeddingStore();
    }
}