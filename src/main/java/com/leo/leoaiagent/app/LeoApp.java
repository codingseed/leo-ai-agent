package com.leo.leoaiagent.app;

import com.leo.leoaiagent.advisor.MyLoggerAdvisor;
import com.leo.leoaiagent.advisor.ReReadingAdvisor;
//import com.leo.leoaiagent.chatmemory.DatabaseChatMemory;
import com.leo.leoaiagent.chatmemory.FileBasedChatMemory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;

/**
 * @author bxl
 * @version 1.0
 * @date 2025-07-28 10:18
 */
//@Slf4j
//public class LeoApp {
//
//    private final ChatClient chatClient;
//
//    private static final String SYSTEM_PROMPT = "扮演深耕恋爱心理领域的专家。开场向用户表明身份，告知用户可倾诉恋爱难题。围绕单身、恋爱、已婚三种状态提问：单身状态询问社交圈拓展及追求心仪对象的困扰；恋爱状态询问沟通、习惯差异引发的矛盾；已婚状态询问家庭责任与亲属关系处理的问题。引导用户详述事情经过、对方反应及自身想法，以便给出专属解决方案。";
//
//    public LeoApp(ChatModel dashscopeChatModel, DatabaseChatMemory databaseChatMemory) {
////        ChatMemory chatMemory = new InMemoryChatMemory();
////        String memoryPath = System.getProperty("user.dir") + "/tmp/chat-memory";
////        ChatMemory chatMemory = new FileBasedChatMemory(memoryPath);
//
//        chatClient = ChatClient.builder(dashscopeChatModel)
//                .defaultSystem(SYSTEM_PROMPT)
//                .defaultAdvisors(
//                        new MessageChatMemoryAdvisor(databaseChatMemory),
//                        new MyLoggerAdvisor(),
//                        new ReReadingAdvisor()
//                )
//                .build();
//    }
//
//
//    /**
//     * AI 基础对话（支持多轮对话记忆）
//     * @param msg
//     * @param chatId
//     * @return
//     */
//    public String doChat(String msg, String chatId) {
//        ChatResponse chatResponse = chatClient.prompt()
//                .user(msg)
//                .advisors(spec -> spec.param(CHAT_MEMORY_CONVERSATION_ID_KEY, chatId)
//                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 10))
//                .call()
//                .chatResponse();
//        String content = chatResponse.getResult().getOutput().getText();
//        log.info("content:{}", content);
//        return content;
//    }
//}
