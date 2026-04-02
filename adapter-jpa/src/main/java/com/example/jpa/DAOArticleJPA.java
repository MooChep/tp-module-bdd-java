package com.example.jpa;

import com.example.domain.IDAOArticle;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DAOArticleJPA implements IDAOArticle {

    @Autowired
    ArticleJPARepository articleRepository;

    @Override
    public Article getId(String id) {
        return articleRepository.findById(id)
                .map(jpa -> new Article(jpa.id, jpa.title, jpa.description))
                .orElse(null);
    }

    @Override
    public List<Article> getAll() {
        return articleRepository.findAll().stream()
                .map(jpa -> new Article(jpa.id, jpa.title, jpa.description))
                .toList();
    }

    @Override
    public boolean delete(String id) {
        if (!articleRepository.existsById(id)) return false;
        articleRepository.deleteById(id);
        return true;
    }

    @Override
    public Article save(Article article) {
        ArticleJPA existingByTitle = articleRepository.findByTitle(article.title);
        if (existingByTitle != null && !existingByTitle.id.equals(article.id)) {
            return null;
        }

        ArticleJPA toSave = articleRepository.findById(article.id).orElse(new ArticleJPA());

        toSave.id = article.id;
        toSave.uid = article.id;
        toSave.title = article.title;
        toSave.description = article.description;

        articleRepository.save(toSave);
        return article;
    }
}