package fr.fms.SpringStockMvc.service;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;


    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> getAllArticles() { return articleRepository.findAll(); }

    public Page<Article> getArticlesByPage(int page, int size) {
        return articleRepository.findAll(PageRequest.of(page, size, Sort.by("id")));
    }

    public Page<Article> searchArticles(String keyword, Long categoryId,int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        if (categoryId == null) {
            return articleRepository.findByNameContains(keyword, pageable);
        }

        return articleRepository.findByNameContainsAndCategoryId(keyword, categoryId, pageable);
    }

    public void deleteArticle(Long id) {
        articleRepository.deleteById(id);
    }

    public void saveArticle(Article article) {
        articleRepository.save(article);
    }
}
