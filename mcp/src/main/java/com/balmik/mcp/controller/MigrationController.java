package com.balmik.mcp.controller;

import com.balmik.mcp.service.AssessmentService;
import com.balmik.mcp.service.FileReaderService;
import com.balmik.mcp.service.MappingService;
import com.balmik.mcp.service.TerraformScriptService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;

@RestController
@RequestMapping("/terraform/migration")
public class MigrationController {

    private final FileReaderService fileReaderService;
    private final AssessmentService assessmentService;
    private final MappingService mappingService;
    private final TerraformScriptService scriptService;

    public MigrationController(FileReaderService fileReaderService, AssessmentService assessmentService, MappingService mappingService, TerraformScriptService scriptService) {
        this.fileReaderService = fileReaderService;
        this.assessmentService = assessmentService;
        this.mappingService = mappingService;
        this.scriptService = scriptService;
    }

    @PostMapping("/run")
    public ResponseEntity<?> runMigration() {
        try {
            // Step 1: Read all Azure Terraform files
            File[] terraformFiles = fileReaderService.getAllTerraformFiles();
            StringBuilder allAssessments = new StringBuilder();

            // Step 2: Assess each file to extract resource details
            for (File terraformFile : terraformFiles) {
                String content = fileReaderService.readFileContent(terraformFile);
                allAssessments.append(assessmentService.assessTerraformFile(content)).append("\n");
            }

            // Step 3: Map resources to AWS
            String resourceMappings = mappingService.mapResourcesToAws(allAssessments.toString());

            // Step 4: Generate AWS Terraform script
            String awsTerraform = scriptService.generateAwsTerraformScript(resourceMappings);

            // Step 5: Return the generated Terraform script
            System.out.println("Migration completed successfully");
            return ResponseEntity.ok(awsTerraform);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Migration failed: " + e.getMessage());
        }
    }

}
