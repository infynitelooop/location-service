package com.infyniteloop.location_service.data_importer.controller;

import com.infyniteloop.location_service.data_importer.service.DataImporterService;
import com.infyniteloop.location_service.util.FileUploadRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/import")
@Tag(name = "Crew Import", description = "Upload crew data from CSV")
@RequiredArgsConstructor
public class DataImportController {

    private final DataImporterService dataImporterService;

    @Operation(
            summary = "Import Crew Data",
            description = "Upload a CSV file containing crew information.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            mediaType = MediaType.MULTIPART_FORM_DATA_VALUE,
                            schema = @Schema(
                                    type = "object",
                                    implementation = FileUploadRequest.class
                            )
                    )
            ),
            responses = {
                    @ApiResponse(responseCode = "200", description = "Crew data imported successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid CSV file")
            }
    )
    @PostMapping(value = "/csv", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> importCrewData(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body("Please upload a valid CSV file.");
        }

        dataImporterService.importFromCsv(file);
        return ResponseEntity.ok("Crew data imported successfully!");
    }

}
