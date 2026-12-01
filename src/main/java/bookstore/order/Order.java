package bookstore.order; 
import bookstore.user.User; 
import jakarta.persistence.*; 
import java.time.LocalDateTime; 
import java.util.*;

@Entity 
@Table(name="orders") 
public class Order { 
	@Id @GeneratedValue(strategy=GenerationType.IDENTITY) 
	private Long id; 
	@ManyToOne(optional=false) 
	private User customer; 
	private long total; 
	private String status="PLACED"; 
	private LocalDateTime createdAt=LocalDateTime.now(); 
	@OneToMany(mappedBy="order",cascade=CascadeType.ALL) 
	private List<OrderItem> items=new ArrayList<>(); 
	protected Order(){} public Order(User customer){
		this.customer=customer;
	} 
	public void addItem(OrderItem item){
		items.add(item);total+=item.getSubtotal();
	} 
	public Long getId(){
		return id;
	} 
	public long getTotal(){
		return total;
	} 
	public String getStatus(){
		return status;
	} 
	public LocalDateTime getCreatedAt(){
		return createdAt;
	} 
	public List<OrderItem> getItems(){
		return items;
	} 
}