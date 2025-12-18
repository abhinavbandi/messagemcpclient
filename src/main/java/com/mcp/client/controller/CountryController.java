package com.mcp.client.controller;

//import com.mcp.client.dto.SuggestionRequest;
//import com.mcp.client.dto.SuggestionResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import  com.mcp.client.dto.Answer;
import  com.mcp.client.dto.Question;

import com.mcp.client.config.MarkdownHelper;
//import com.mcp.client.dto.Answer;
//import com.mcp.client.dto.Question;


@RestController
public class CountryController {

	private static final Logger log = LoggerFactory.getLogger(CountryController.class);
    private final ChatClient chatClient;

    public CountryController(ChatClient.Builder chatClientBuilder,
                           ToolCallbackProvider tools) {
        this.chatClient = chatClientBuilder
                .defaultAdvisors(new SimpleLoggerAdvisor())
                .defaultToolCallbacks(tools)
                .build();
    }

//    @PostMapping("/ask")
//    public Answer ask(@RequestBody Question question) {
//        var response = chatClient.prompt()
//                .user(question.question())
//                .call()
//                .content();
//        log.debug("Response from AI: {}", response);
//        String markdownAnswer = formatResponse(question, response);
//        log.debug("Markdown formatted response: {}", markdownAnswer);
//        var htmlResponse = MarkdownHelper.toHTML(markdownAnswer);
//        log.debug("HTML formatted response: {}", htmlResponse);
//        return new Answer(htmlResponse);
//    }
@PostMapping("/ask")
public Answer ask(@RequestBody Question question) {

    String response = chatClient.prompt()
            .user(u -> u.text("""
            You are a production support expert.

            Analyze the following error message and provide:
            - Explanation
            - Possible root cause
            - Suggested fix

            Error message:
            {message}
            """)
                    .param("message", question.question())
            )
            .call()
            .content();

    return new Answer(MarkdownHelper.toHTML(response));
}


//    private String formatResponse(Question question, String answer) {
//        var prompt = """
//                Following are the question and answer:
//
//                Question: {question}
//
//                Answer: {answer}
//
//                Format the answer into plain human readable text and return only the formatted response.
//                """;
//        return chatClient
//                .prompt()
//                .user(u -> u.text(prompt)
//                        .param("question", question.question())
//                        .param("answer", answer)
//                )
//                .call()
//                .content();
//    }






}
