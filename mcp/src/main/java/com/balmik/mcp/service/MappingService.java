package com.balmik.mcp.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MappingService {

    private final ChatClient azureOpenAiChatClient;

    public MappingService(@Qualifier("azureAiChatClient") ChatClient azureOpenAiChatClient){
        this.azureOpenAiChatClient = azureOpenAiChatClient;
    }

    public String mapResourcesToAws(String resourceDetailsJson) {
        String mappingPrompt = "Map the following Azure resources to their equivalent AWS resources. " +
                "Include service names, resource configurations, sizes, regions, and dependencies:\n\n" + resourceDetailsJson+"\n"+
                "write the mapping data in mapping.json file.";
        return azureOpenAiChatClient.prompt(mappingPrompt).call().content();
    }
}
