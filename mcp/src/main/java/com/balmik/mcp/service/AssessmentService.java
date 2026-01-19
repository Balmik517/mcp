package com.balmik.mcp.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class AssessmentService {

    private final ChatClient azureOpenAiChatClient;

    public AssessmentService(@Qualifier("azureAiChatClient") ChatClient azureOpenAiChatClient){
        this.azureOpenAiChatClient = azureOpenAiChatClient;
    }

    public String assessTerraformFile(String terraformContent) {
        String assessmentPrompt = "Analyze the following Azure Terraform file. " +
                "Extract the list of defined resources, their types, names, and configurations including critical properties such as sizes, regions, and dependencies. " +
                "Format the output as JSON:\n\n" +
                terraformContent;
        return azureOpenAiChatClient.prompt(assessmentPrompt).call().content();
    }
}
