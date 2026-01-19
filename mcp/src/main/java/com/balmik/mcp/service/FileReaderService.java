package com.balmik.mcp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class FileReaderService {

    @Value("${azure.terraform.directory}")
    private String azureTerraformDirectory;

    // Reads all Terraform files from the Azure directory
    public File[] getAllTerraformFiles() throws IOException {
        File directory = new File(azureTerraformDirectory);

        if (!directory.exists() || !directory.isDirectory()) {
            throw new IOException("Azure Terraform directory does not exist: " + azureTerraformDirectory);
        }

        // Filter only files ending with `.tf`
        return directory.listFiles((dir, name) -> name.toLowerCase().endsWith(".tf"));
    }

    // Reads an individual Terraform file content
    public String readFileContent(File file) throws IOException {
        return Files.readString(Path.of(file.getPath()));
    }
}