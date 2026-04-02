package com.example.domain;

import com.example.domain.bo.ApiResponse;
import com.example.domain.bo.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.UUID;

@Component
public class ArticleService {

    @Autowired
    IDAOArticle daoArticle;

    public ApiResponse<?> getById(String id) {
        Article article = daoArticle.getId(id);
        if (article == null) {
            return new ApiResponse<>("7001", "L'article n'existe pas", null);
        }
        return new ApiResponse<>("2002", "L'article a été récupéré avec succès", article);
    }

    public ApiResponse<?> save(Article articleInput) {
        boolean isUpdate = articleInput.id != null && !articleInput.id.isEmpty();

        if (!isUpdate) {
            articleInput.id = UUID.randomUUID().toString();
        }

        Article savedArticle = daoArticle.save(articleInput);

        if (savedArticle == null) {
            return new ApiResponse<>("7006", "Le titre est déjà utilisé", null);
        }

        if (isUpdate) {
            return new ApiResponse<>("2003", "Article modifié avec succès", savedArticle);
        } else {
            return new ApiResponse<>("2002", "Article créé avec succès", savedArticle);
        }
    }

    public ApiResponse<?> getAll() {
        List<Article> articleList = daoArticle.getAll();
        return new ApiResponse<>("2002", "La liste des articles a été récupérée avec succès", articleList);
    }

    public ApiResponse<?> delete(String id) {
        boolean isDeleted = daoArticle.delete(id);
        if (isDeleted) {
            return new ApiResponse<>("2002", "L'article a été supprimé avec succès", true);
        } else {
            return new ApiResponse<>("7001", "L'article n'existe pas", false);
        }
    }
}