package com.example.mongo;

import com.example.domain.IDAOArticle;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DAOArticleMongo implements IDAOArticle {

    @Autowired
    ArticleMongoRepository articleMongoRepository;

    @Override
    public Article getId(String id) {
        return articleMongoRepository.findById(id)
                .map(mongo -> new Article(mongo.id, mongo.title, mongo.description))
                .orElse(null);
    }

    @Override
    public List<Article> getAll() {
        return articleMongoRepository.findAll().stream()
                .map(mongo -> new Article(mongo.id, mongo.title, mongo.description))
                .toList();
    }

    @Override
    public boolean delete(String id) {
        if (!articleMongoRepository.existsById(id)) return false;
        articleMongoRepository.deleteById(id);
        return true;
    }

    @Override
    public Article save(Article article) {
        ArticleMongo existingByTitle = articleMongoRepository.findByTitle(article.title);
        if (existingByTitle != null && !existingByTitle.id.equals(article.id)) {
            return null;
        }

        ArticleMongo toSave = articleMongoRepository.findById(article.id).orElse(new ArticleMongo());
        toSave.id = article.id;
        toSave.title = article.title;
        toSave.description = article.description;

        articleMongoRepository.save(toSave);
        return article;
    }
}