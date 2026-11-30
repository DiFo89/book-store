package com.example.bookstore.src.features.publisher;

import com.example.bookstore.src.features.publisher.entity.Publisher;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublisherRepository extends JpaRepository<Publisher, Long> {

}
