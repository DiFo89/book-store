package com.example.bookstore.src.features.publisher;

import com.example.bookstore.src.features.publisher.dto.ResponsePublisherDto;
import com.example.bookstore.src.features.publisher.dto.CreatePublisherDto;
import com.example.bookstore.src.features.publisher.dto.UpdatePublisherDto;
import com.example.bookstore.src.features.publisher.entity.Publisher;
import com.example.bookstore.src.features.publisher.exceptions.PublisherNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherService {
    final PublisherRepository publisherRepository;
    final PublisherMapper publisherMapper;

    PublisherService(PublisherRepository publisherRepository, PublisherMapper publisherMapper){
        this.publisherRepository = publisherRepository;
        this.publisherMapper = publisherMapper;
    }

    @Transactional
    public ResponsePublisherDto createPublisher(CreatePublisherDto createPublisherDto){
        Publisher publisher = publisherRepository.save(publisherMapper.fromCreateDto(createPublisherDto));
        return publisherMapper.toResponseEntity(publisher);
    }

    public void deletePublisherById(long id){
        Publisher user = publisherRepository.findById(id).orElseThrow(()->new PublisherNotFoundException(id));
        publisherRepository.delete(user);
    }
    public ResponsePublisherDto updatePublisher(UpdatePublisherDto updatePublisherDto){
        publisherRepository.findById(updatePublisherDto.id()).orElseThrow(()->new PublisherNotFoundException(updatePublisherDto.id()));
        Publisher updatedPublisher = publisherMapper.fromUpdateDto(updatePublisherDto);
        final Publisher updateResult = publisherRepository.save(updatedPublisher);
        return publisherMapper.toResponseEntity(updateResult);
    }
    public ResponsePublisherDto getPublisherById(long id){
        Publisher publisher = getPublisherEntityById(id);
        return publisherMapper.toResponseEntity(publisher);
    }
    public List<ResponsePublisherDto> getPublishers(){
        List<Publisher> publishers = publisherRepository.findAll();
        return publishers.stream().map(publisherMapper::toResponseEntity).toList();
    }
    public Publisher getPublisherEntityById(long publisherId){
        return publisherRepository.findById(publisherId).orElseThrow(()->new PublisherNotFoundException(publisherId));
    }

}
