package com.example.bookstore.src.features.publisher;

import com.example.bookstore.src.features.publisher.dto.ResponsePublisherDto;
import com.example.bookstore.src.features.publisher.dto.CreatePublisherDto;
import com.example.bookstore.src.features.publisher.dto.UpdatePublisherDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publishers")
public class AdminPublisherController {
    private final PublisherService publisherService;

    public AdminPublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    @PostMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ResponsePublisherDto createPublisher(@Valid @RequestBody CreatePublisherDto createPublisherDto){
        return publisherService.createPublisher(createPublisherDto);
    }

    @DeleteMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePublisher(@PathVariable long id){
        publisherService.deletePublisherById(id);
    }

    @PatchMapping(value = "/", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponsePublisherDto updatePublisher(@Valid @RequestBody UpdatePublisherDto updatePublisherDto){
        return publisherService.updatePublisher(updatePublisherDto);
    }

    @GetMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponsePublisherDto getPublisherById(@PathVariable long id){
        return publisherService.getPublisherById(id);
    }
    @GetMapping(value = "", consumes = MediaType.APPLICATION_JSON_VALUE)
    public List<ResponsePublisherDto> getPublisherById(){
        return publisherService.getPublishers();
    }
}
