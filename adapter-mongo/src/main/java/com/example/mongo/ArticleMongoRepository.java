package com.example.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArticleMongoRepository extends MongoRepository<ArticleMongo, String> {
    ArticleMongo findByTitle(String title);
}
