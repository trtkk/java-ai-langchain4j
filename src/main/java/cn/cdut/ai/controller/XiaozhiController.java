package cn.cdut.ai.controller;

import cn.cdut.ai.assistant.XiaozhiAgent;
import cn.cdut.ai.bean.ChatForm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Tag(name = "宝石鉴定助手")
@RestController
@RequestMapping("/xiaozhi")
public class XiaozhiController {

    @Autowired
    private XiaozhiAgent xiaozhiAgent;

    @CrossOrigin(allowCredentials = "true", originPatterns = "*")
    @Operation(summary = "宝石鉴定咨询")
    @PostMapping(value = "/chat", produces = "text/event-stream;charset=UTF-8")
    public reactor.core.publisher.Flux<String> chat(@RequestBody ChatForm chatForm) {
        return xiaozhiAgent.chat(chatForm.getMemoryId(), chatForm.getMessage());
    }

    @Operation(summary = "健康检查")
    @GetMapping("/health")
    public String health() {
        return "宝石鉴定助手服务运行正常 - " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}