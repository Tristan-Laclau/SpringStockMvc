package fr.fms.SpringStockMvc.web;

import fr.fms.SpringStockMvc.business.ArticleService;
import fr.fms.SpringStockMvc.business.CategoryService;
import fr.fms.SpringStockMvc.entities.Article;
import fr.fms.SpringStockMvc.entities.Category;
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

@Controller
public class ArticleController {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public ArticleController(ArticleService articleService,  CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name="categoryId", required = false) Long categoryId,
                        @RequestParam(name="page", defaultValue = "0")int page,
                        @RequestParam(name="keyword", defaultValue= "")String keyword){

        Page<Article> articles = articleService.searchArticles(keyword,categoryId,page, 5);

        model.addAttribute("listArticle", articles);
        model.addAttribute("keyword",keyword);

        model.addAttribute("categoryId",categoryId);
        model.addAttribute("listCategory",categoryService.getAllCategories());

        return "articles";
    }

    @PostMapping("/delete")
    public String deleteArticle(@RequestParam("id") Long id,
                                @RequestParam(name="page", defaultValue = "0")int page,
                                @RequestParam(name="keyword", defaultValue = "")String keyword,
                                @RequestParam(name="categoryId", required = false) Long categoryId,
                                RedirectAttributes redirectAttributes){

        articleService.deleteArticle(id);

        redirectAttributes.addAttribute("page", page);
        redirectAttributes.addAttribute("keyword", keyword);

        if(categoryId!=null){ redirectAttributes.addAttribute("categoryId", categoryId);}

        return "redirect:/index";
    }

    @GetMapping("/article")
    public String article(Model model){

        model.addAttribute("article", new Article());
        model.addAttribute("listCategory",categoryService.getAllCategories());

        return "article";
    }

    @PostMapping("/save")
    public String saveArticle(@ModelAttribute("article") @Valid Article article, BindingResult bindingResult, RedirectAttributes redirectAttributes,
                                @RequestParam(name="categoryId", required=false)Long categoryId, Model model){

        Category newArticleCategory = categoryService.getCategoryById(categoryId);
        article.setCategory(newArticleCategory);

        if(bindingResult.hasErrors()){
            model.addAttribute("listCategory",categoryService.getAllCategories());
            model.addAttribute("selectedCategoryId",categoryId);
            return "article";
        }

        Article newArticle = articleService.saveArticle(article);

        System.out.println(newArticle);

        redirectAttributes.addFlashAttribute("sauvegarde","Sauvegarde effectuée avec succès :D " + article.getName());

        return "redirect:/index";
    }

}
