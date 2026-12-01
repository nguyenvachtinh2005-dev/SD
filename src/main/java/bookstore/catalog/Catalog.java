package bookstore.catalog;

import bookstore.repository.BookRepository; 
import org.springframework.stereotype.Service; 
import java.util.List; import org.springframework.web.server.ResponseStatusException; 
import org.springframework.http.HttpStatus;

@Service public class Catalog { 
	private final BookRepository repo; 
	public Catalog(BookRepository repo){
		this.repo=repo;
	} 
	public List<Book> findAll(){
		return repo.findAll();
	} 
	public Book findById(long id){
		return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Không tìm thấy sách"));
	} 
	public Book addBook(String title,String author,long price,String description){
		if(title.isBlank()||author.isBlank()||price<0||price>1000000000L||
				title.length()>255||author.length()>255||description.
				length()>2000)throw new IllegalArgumentException("Thông tin sách không hợp lệ");
		return repo.save(new Book(title,author,price,description));
	} 
}