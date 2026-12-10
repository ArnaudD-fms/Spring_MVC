package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	ArticleRepository articleRepository;
	CategoryRepository categoryRepository;

	public SpringStockMvcApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {
/*		Category smartphone = categoryRepository.save(new Category("Smartphone"));
		Category computer = categoryRepository.save(new Category("Ordinateur"));
		Category tv = categoryRepository.save(new Category("TV"));
		Category printer = categoryRepository.save(new Category("Imprimante"));

		articleRepository.save(new Article("S50", "Samsung", 300, smartphone));
		articleRepository.save(new Article("iPhone 51", "Apple", 400, smartphone));
		articleRepository.save(new Article("P33", "Huawei", 200, smartphone));
		articleRepository.save(new Article("MachinTruc63", "Xiaomi", 500, smartphone));
		articleRepository.save(new Article("S51", "Samsung", 450, smartphone));
		articleRepository.save(new Article("iPhone 52", "Apple", 700, smartphone));
		articleRepository.save(new Article("P55", "Huawei", 500, smartphone));
		articleRepository.save(new Article("BiduleTruc63", "Xiaomi", 420, smartphone));
		articleRepository.save(new Article("S52", "Samsung", 590, smartphone));
		articleRepository.save(new Article("iPhone 53", "Apple", 999, smartphone));
		articleRepository.save(new Article("P60", "Huawei", 750, smartphone));
		articleRepository.save(new Article("S53", "Samsung", 690, smartphone));
		articleRepository.save(new Article("telNul", "Motorola", 80, smartphone));
		articleRepository.save(new Article("S54", "Samsung", 1200, smartphone));
		articleRepository.save(new Article("33-20", "Nokia", 5000, smartphone));
		articleRepository.save(new Article("P451", "Dalek", 800, computer));
		articleRepository.save(new Article("P452", "Dalek", 1100, computer));
		articleRepository.save(new Article("P453", "Dalek", 1500, computer));
		articleRepository.save(new Article("tv1", "Toshiba", 1100, tv));
		articleRepository.save(new Article("tv2", "Toshiba", 1200, tv));
		articleRepository.save(new Article("tv3", "Sony", 1900, tv));
		articleRepository.save(new Article("tv4", "Sony", 2500, tv));
		articleRepository.save(new Article("tv5", "LG", 900, tv));
		articleRepository.save(new Article("tv6", "LG", 3000, tv));
		articleRepository.save(new Article("imprim3D", "Canon", 350, printer));
		articleRepository.save(new Article("print200", "Epson", 90, printer));*/

		articleRepository.findAll().forEach(System.out::println);
	}

}
