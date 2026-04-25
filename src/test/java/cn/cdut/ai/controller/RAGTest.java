package cn.cdut.ai.controller;

import dev.langchain4j.data.document.*;
import dev.langchain4j.data.document.parser.*;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.store.embedding.EmbeddingSearchRequest;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import dev.langchain4j.store.embedding.inmemory.InMemoryEmbeddingStore;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class RAGTest {

    @Autowired
    private EmbeddingModel embeddingModel;

    @Test
    public void testSplitAndEmbed() {
        Document doc = FileSystemDocumentLoader.loadDocument(
                "D:/knowledge/医院信息.md",
                new TextDocumentParser()
        );

        InMemoryEmbeddingStore<TextSegment> store = new InMemoryEmbeddingStore<>();

        EmbeddingStoreIngestor.ingest(doc, store);

        System.out.println("向量数量：" + store.search(
                EmbeddingSearchRequest.builder()
                        .queryEmbedding(embeddingModel.embed("协和医院").content())
                        .maxResults(1)
                        .build()
        ).matches().size());
    }
}