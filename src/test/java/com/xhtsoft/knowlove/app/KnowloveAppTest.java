package com.xhtsoft.knowlove.app;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class KnowloveAppTest {

    @Resource
    private KnowloveApp knowloveApp;
    @Test
    void testChat() {
        String UUID = cn.hutool.core.lang.UUID.randomUUID().toString();
        // 第一轮
        String message = "你好，我叫程序员香蕉";
        String chat = knowloveApp.doChat(message, UUID);
        // 第二轮
        message = "我想让我的另一半更爱我";
        chat = knowloveApp.doChat(message, UUID);
        // 第三轮
        message = "我叫什么名字来着，我告诉过你";
        chat = knowloveApp.doChat(message, UUID);
    }

    @Test
    void doChatWithReport() {
        String UUID = cn.hutool.core.lang.UUID.randomUUID().toString();
        String message = "你好，我叫程序员香蕉，我想让另一半更爱我，但是我不知道怎么做";
        KnowloveApp.LoveReport loveReport = knowloveApp.doChatWithReport(message, UUID);
    }

    @Test
    void doChatWithRag() {
        String UUID = cn.hutool.core.lang.UUID.randomUUID().toString();
        String message = "我已经结婚了，但是婚后关系不太亲密，怎么办";
        String loveReport = knowloveApp.doChatWithRag(message, UUID);
        Assertions.assertNotNull(loveReport);
    }
}