# 宝玉石知识图谱介绍助手

这是一个基于LangChain4j框架开发的宝玉石知识图谱介绍助手，能够回答关于各种宝玉石的基本知识、特性以及如何区分相似宝玉石的问题。

## 项目结构

```
src/
├── main/
│   ├── java/
│   │   └── cn.cdut.ai/
│   │       ├── assistant/           # AI助手接口定义
│   │       ├── bean/                # 数据传输对象
│   │       ├── config/              # 配置类
│   │       ├── controller/          # 控制器
│   │       ├── service/             # 业务逻辑层
│   │       └── store/               # 数据存储
│   └── resources/
│       ├── static/                  # 静态资源（前端页面）
│       ├── application.properties   # 应用配置
│       ├── application.yml          # Spring Boot配置
│       └── gemstone-knowledge-graph-prompt.txt  # 提示词模板
└── test/                            # 测试代码
```

## 核心功能

1. **宝玉石知识问答**：基于RAG（检索增强生成）技术，结合知识库内容回答用户问题
2. **对话记忆管理**：使用MongoDB存储对话历史，支持上下文对话
3. **流式响应**：支持流式输出，提升用户体验

## 配置说明

### application.properties

关键配置项：

- `knowledge.upload.enabled`：是否启用知识库上传功能
- `spring.data.mongodb.uri`：MongoDB连接地址
- `pinecone.api-key`：Pinecone向量数据库API密钥
- `langchain4j.community.dashscope.*`：通义千问模型相关配置

### 知识库管理

知识库文件位于项目根目录的`知识库`文件夹中，支持`.md`和`.pdf`格式文件。

如需更新知识库内容：
1. 更新`知识库`文件夹中的相关文件
2. 在`application.properties`中设置`knowledge.upload.enabled=true`
3. 重启应用完成知识库更新
4. 更新完成后可将`knowledge.upload.enabled`重新设置为`false`

## API接口

### 宝石鉴定咨询

```
POST /xiaozhi/chat
Content-Type: application/json

{
  "memoryId": 123456,
  "message": "如何鉴别翡翠的真假？"
}
```

### 健康检查

```
GET /xiaozhi/health
```

## 部署说明

1. 确保安装并运行MongoDB和Pinecone服务
2. 在`application.properties`中配置相关参数
3. 构建项目：`mvn clean package`
4. 运行项目：`java -jar target/java-ai-langchain4j-1.0-SNAPSHOT.jar`

## 注意事项

1. 知识库文件应使用UTF-8编码，避免中文乱码问题
2. 首次部署或知识库更新时需要启用知识库上传功能
3. 项目默认使用通义千问模型，可根据需要切换其他大语言模型