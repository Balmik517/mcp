package com.balmik.mcp.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class TerraformScriptService {

    private final ChatClient azureOpenAiChatClient;

    public TerraformScriptService(@Qualifier("azureAiChatClient") ChatClient azureOpenAiChatClient){
        this.azureOpenAiChatClient = azureOpenAiChatClient;
    }

    public String generateAwsTerraformScriptOld(String awsResourceMappings) {
        String terraformPrompt = "Generate Terraform code for the following AWS resources. Write the Terraform code in corresponding file." +
                "Ensure dependencies are reflected in the code. Include modules for each major resource type and relevant outputs:\n\n" +
                awsResourceMappings;
        System.out.println(terraformPrompt);
        return azureOpenAiChatClient.prompt(terraformPrompt).call().content();
    }

    public String generateAwsTerraformScript(String awsResourceMappings) {
        String terraformPrompt = "Based on the given resource mappings from Azure to AWS, generate the entire Terraform configuration to define the AWS infrastructure.\n\n" +
                "Requirements:\n" +
                "1. Write a `provider.tf` file to define the Terraform AWS provider:\n" +
                "   - Include the AWS region as a variable or hardcode it to a default region (e.g., `us-east-1`).\n" +
                "   - Add placeholders for access and secret keys, but use best practices to avoid hardcoding sensitive credentials.\n" +
                "2. Write Terraform code for each AWS resource in a modular structure. Each major resource type (e.g., VPC, EC2, RDS) should have its own module.\n" +
                "3. Ensure all resource dependencies (e.g., subnets, security groups, IAM roles) are accurately reflected in the code and maintain proper dependency order.\n" +
                "4. Include Terraform outputs for key resource properties (e.g., VPC ID, EC2 public IP, RDS endpoint) to facilitate integration between modules.\n" +
                "5. Follow Terraform best practices, such as:\n" +
                "   - Using variables for configurable parameters (e.g., region, resource names, CIDR blocks, instance types).\n" +
                "   - Leveraging reusable modules where appropriate.\n" +
                "6. If there are complex interdependencies (e.g., EC2 instance depends on a subnet or security group), ensure dependent resources reference the correct variables or outputs from other modules.\n\n" +
                "Input (Resource Mappings from Azure to AWS):\n" +
                awsResourceMappings +"\n\n"+
                "Output:\n" +
                "1. Generate a `provider.tf` file with the AWS provider configuration.\n" +
                "2. Generate Terraform configuration files for the given AWS resources, organized by modules where necessary.\n" +
                "3. Ensure all outputs and interdependencies are maintained.\n\n" +
                "Adhere to Terraform best practices and make the files modular and reusable.";
        System.out.println(terraformPrompt);
        return azureOpenAiChatClient.prompt(terraformPrompt).call().content();
    }
}
