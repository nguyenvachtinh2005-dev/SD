package bookstore.order; 
import bookstore.catalog.Book; 
import jakarta.persistence.*; 

@Entity 
@Table(name="order_items") 
public class OrderItem { 
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY) 
	private Long id; 
	@ManyToOne(optional=false) 
	@JoinColumn(name="order_id") 
	private Order order; 
	@ManyToOne(optional=false) 
	private Book book; 
	private int quantity; 
	private long price; 
	protected OrderItem(){} 
	public OrderItem(Order order,Book book,int quantity){
		this.order=order;this.book=book;this.quantity=quantity;this.price=book.getPrice();
	} 
	public Book getBook(){
		return book;
	} 
	public int getQuantity(){
		return quantity;
	} public long getPrice(){
		return price;
	} 
	public long getSubtotal(){
		return price*quantity;
	} 
}