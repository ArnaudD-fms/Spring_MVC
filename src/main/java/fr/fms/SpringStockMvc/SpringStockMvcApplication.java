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
/*
		articleRepository.save(new Article("S50", "Samsung", 300));
		articleRepository.save(new Article("iPhone 51", "Apple", 400));
		articleRepository.save(new Article("P33", "Huawei", 200));
		articleRepository.save(new Article("MachinTruc63", "Xiaomi", 500));
		articleRepository.save(new Article("S51", "Samsung", 450));
		articleRepository.save(new Article("iPhone 52", "Apple", 700));
		articleRepository.save(new Article("P55", "Huawei", 500));
		articleRepository.save(new Article("BiduleTruc63", "Xiaomi", 420));
		articleRepository.save(new Article("S52", "Samsung", 590));
		articleRepository.save(new Article("iPhone 53", "Apple", 999));
		articleRepository.save(new Article("P60", "Huawei", 750));
		articleRepository.save(new Article("S53", "Samsung", 690));
		articleRepository.save(new Article("telNul", "Motorola", 80));
		articleRepository.save(new Article("S54", "Samsung", 1200));
		articleRepository.save(new Article("33-20", "Nokia", 5000));
		articleRepository.save(new Article("P451", "Dalek", 800));
		articleRepository.save(new Article("P452", "Dalek", 1100));
		articleRepository.save(new Article("P453", "Dalek", 1500));
 */

		articleRepository.findAll().forEach(System.out::println);
	}

}
