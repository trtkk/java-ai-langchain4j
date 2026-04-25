package cn.cdut.ai.controller;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.parser.apache.pdfbox.ApachePdfBoxDocumentParser;
import dev.langchain4j.model.embedding.EmbeddingModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.nio.file.Paths;
import java.util.List;

@Component
public class UploadKnowledgeLibrary implements CommandLineRunner {

    @Autowired
    private EmbeddingModel embeddingModel;

    @Value("${knowledge.upload.enabled}")
    private boolean knowledgeUploadEnabled;

    // 指定您的知识库文件目录
    private static final String KNOWLEDGE_BASE_PATH = "知识库";

    @Override
    public void run(String... args) throws Exception {
        // 通过配置文件控制是否上传知识库
        if (knowledgeUploadEnabled) {
            uploadKnowledge();
        } else {
            System.out.println("知识库上传已禁用，如需上传请在application.properties中设置knowledge.upload.enabled=true");
        }
    }

    /**
     * 加载知识库文件以供调试使用
     * 注意：实际部署时应使用阿里百炼平台内置的知识库功能
     */
    private void uploadKnowledge() throws Exception {
        System.out.println(">>> 模型类      = " + embeddingModel.getClass().getName());
        System.out.println(">>> 实际维度    = " + embeddingModel.dimension());
        
        // 加载宝石鉴定相关的知识库文档
        List<Document> docs = FileSystemDocumentLoader.loadDocuments(Paths.get(KNOWLEDGE_BASE_PATH), new TextDocumentParser());
        
        // 同时支持PDF文档
        List<Document> pdfDocs = FileSystemDocumentLoader.loadDocuments(Paths.get(KNOWLEDGE_BASE_PATH), new ApachePdfBoxDocumentParser());
        docs.addAll(pdfDocs);
        
        System.out.println("宝石鉴定知识库文件已加载，共 " + docs.size() + " 个文档");
        // 注意：这里不再上传到Pinecone，而是使用阿里百炼平台内置的知识库功能
        System.out.println("注意：实际部署时应使用阿里百炼平台内置的知识库功能，而非本地上传");
    }
}