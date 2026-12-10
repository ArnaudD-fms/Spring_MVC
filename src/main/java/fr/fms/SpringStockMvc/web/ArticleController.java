package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.service.ArticleService;
import fr.fms.SpringStockMvc.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public ArticleController(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="page", defaultValue="0") int page,
                        @RequestParam(name="keyword", defaultValue="") String keyword,
                        @RequestParam(name="categoryId", required=false) Long categoryId) {

        Page<Article> articles = articleService.searchArticles(keyword, categoryId, page, 5);

        model.addAttribute("listArticle", articles);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("selectedCategory", categoryId);

        return "articles";
    }

    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name="page", defaultValue = "0") int page,
                                @RequestParam(name="keyword", defaultValue = "") String keyword,
                                RedirectAttributes redirectAttributes) {

        articleService.deleteArticle(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        return  "redirect:/index";
    }

    @GetMapping("/article")
    public String article(Model model) {

            model.addAttribute("article", new Article());

            return "article";
    }

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult) {

        if(bindingResult.hasErrors()) return "article";

        articleService.saveArticle(article);

        return "redirect:/index";
    }
}
