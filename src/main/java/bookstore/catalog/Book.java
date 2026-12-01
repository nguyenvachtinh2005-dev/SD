package bookstore.catalog;
import jakarta.persistence.*;

@Entity 
@Table(name="books") public class Book {
	 @Id 
	 @GeneratedValue(strategy=GenerationType.IDENTITY) 
	 private Long id;
	 private String title, author; 
	 private long price; 
	 @Column(length=2000) 
	 private String description;
	 protected Book(){} 
	 public Book(String title,String author,long price,String description){
		 this.title=title;this.author=author;
		 this.price=price;this.description=description;
	}
	 public Long getId(){
		 return id;
	} 
	 public String getTitle(){
		 return title;
	} 
	 public String getAuthor(){
		 return author;
		 
	 } 
	 public long getPrice(){
		 return price;
	} 
	 public String getDescription(){
		 return description;
	}
}