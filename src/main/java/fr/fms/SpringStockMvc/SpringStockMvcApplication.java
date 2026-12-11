package fr.fms.SpringStockMvc;

import fr.fms.SpringStockMvc.dao.ArticleRepository;
import fr.fms.SpringStockMvc.dao.CategoryRepository;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringStockMvcApplication implements CommandLineRunner{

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
	public void run(String... args){
		Category smartphone = categoryRepository.save(new Category(null,"Smartphone"));
		Category tablet = categoryRepository.save(new Category(null,"Tablet"));
		Category mobile = categoryRepository.save(new Category(null,"Mobile"));


		articleRepository.save(new Article(null,"Samsung", "S50", 300,smartphone));
		articleRepository.save(new Article(null,"Apple","iPhone 51", 400,smartphone));
		articleRepository.save(new Article(null,"Huawei","P33", 200,smartphone));
		articleRepository.save(new Article(null,"Xiaomi", "MachinTruc63", 500, smartphone));
		articleRepository.save(new Article(null,"Honor", "51", 300, smartphone));
		articleRepository.save(new Article(null,"Google","Pixel 52", 400, smartphone));
		articleRepository.save(new Article(null,"Marque1","Téléphone1", 200, mobile));
		articleRepository.save(new Article(null,"Marque1_FINAL", "Téléphonev1_FINAL_FINAL", 500, mobile));
		articleRepository.save(new Article(null,"Motorola", "MT2235", 300, mobile));
		articleRepository.save(new Article(null,"Nokia","3310", 400, mobile));
		articleRepository.save(new Article(null,"Nokia","3311", 400, mobile));
		articleRepository.save(new Article(null,"Nokia","3312", 400, mobile));
		articleRepository.save(new Article(null,"Cabine","Téléphonique", 200, mobile));
		articleRepository.save(new Article(null,"1", "1", 500, tablet));
		articleRepository.save(new Article(null,"2", "2", 300, tablet));
		articleRepository.save(new Article(null,"3","3", 400, tablet));
		articleRepository.save(new Article(null,"4","4", 200, tablet));
		articleRepository.save(new Article(null,"5", "5", 500, tablet));
		articleRepository.save(new Article(null,"6", "6", 300, tablet));
		articleRepository.save(new Article(null,"7", "7", 400, tablet));
		articleRepository.save(new Article(null,"8", "8", 400, tablet));


		articleRepository.findAll().forEach(System.out::println);
	}

}
