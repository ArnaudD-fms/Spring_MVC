package fr.fms.SpringStockMvc.dao;

import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    Page<Article> findByNameContains(String name, Pageable pageable);

    Page<Article> findByNameContainsAndCategoryId(String keyword, Long categoryId, Pageable pageable);
}
