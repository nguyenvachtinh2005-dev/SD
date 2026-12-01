package bookstore.catalog; 
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.*;

@Controller public class CatalogController { 
	private final Catalog catalog; 
	public CatalogController(Catalog catalog){
		this.catalog=catalog;
	} 
	
	@GetMapping("/") 
	String home(){
		return "redirect:/books";
	} 
	
	@GetMapping("/books") 
	String list(Model model){
		model.addAttribute("books",catalog.findAll());
		return "books";
	} 
	
	@GetMapping("/books/{id}") 
	String detail(@PathVariable long id,Model model){
		model.addAttribute("book",catalog.findById(id));
		return "detail";
	}
	@GetMapping("/admin/books/new") 
	String form(){
		return "new-book";
	} 
	
	@PostMapping("/admin/books/new") 
	String create(@RequestParam String title,@RequestParam String author,@RequestParam long price,
			@RequestParam String description,Model model){try{catalog.addBook(title,author,price,description);
			return "redirect:/books";
	}catch(IllegalArgumentException e){
		model.addAttribute("error",e.getMessage());return "new-book";
		}
	} 
}