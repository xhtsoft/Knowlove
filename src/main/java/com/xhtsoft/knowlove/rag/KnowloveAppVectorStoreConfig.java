package com.xhtsoft.knowlove.rag;

import jakarta.annotation.Resource;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 知爱恋爱导师向量数据库配置（初始化基于内存的向量数据库Bean）
 */
@Configuration
public class KnowloveAppVectorStoreConfig {

    @Resource
    private KnowloveAppDocumentLoader knowloveAppDocumentLoader;

    @Bean
    VectorStore KnowloveAppVectorStore(EmbeddingModel dashscopeEmbeddingModel) {
        SimpleVectorStore vectorStore = SimpleVectorStore.builder(dashscopeEmbeddingModel).build();
        List<Document> documents = knowloveAppDocumentLoader.loadMarkdown();
        vectorStore.add(documents);
        return vectorStore;
    }
}
