package com.example.bookstore.src.features.publisher;

import com.example.bookstore.src.features.publisher.dto.ResponsePublisherDto;
import com.example.bookstore.src.features.publisher.dto.CreatePublisherDto;
import com.example.bookstore.src.features.publisher.dto.UpdatePublisherDto;
import com.example.bookstore.src.features.publisher.entity.Publisher;
import org.springframework.stereotype.Component;

@Component
public class PublisherMapper {
    public Publisher fromCreateDto(CreatePublisherDto createPublisherDto){
        Publisher publisher = new Publisher();

        publisher.setName(createPublisherDto.name());

        return publisher;
    }
    public Publisher fromUpdateDto(UpdatePublisherDto updatePublisherDto){
        Publisher publisher = new Publisher();

        publisher.setId(updatePublisherDto.id());
        publisher.setName(updatePublisherDto.name());

        return publisher;
    }
    public ResponsePublisherDto toResponseEntity(Publisher publisher){
        return new ResponsePublisherDto(publisher.getId(), publisher.getName());
    }
}
