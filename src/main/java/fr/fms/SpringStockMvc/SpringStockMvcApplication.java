package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.entities.Article;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner {

	ArticleRepository articleRepository;

	public SpringStockMvcApplication(ArticleRepository articleRepository) {
		this.articleRepository = articleRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringStockMvcApplication.class, args);
	}

	@Override
	public void run(String... args) {
/*		articleRepository.save(new Article("S50", "Samsung", 300));
		articleRepository.save(new Article("iPhone 51", "Apple", 400));
		articleRepository.save(new Article("P33", "Huawei", 200));
		articleRepository.save(new Article("MachinTruc63", "Xiaomi", 500));
*/

		articleRepository.findAll().forEach(System.out::println);
	}

}
