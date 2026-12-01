package bookstore.order; 
import bookstore.cart.Cart; 
import bookstore.catalog.Catalog; 
import bookstore.user.User; 
import bookstore.repository.OrderRepository; 
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional; 
@Service public class OrderService { 
	private final OrderRepository repo; 
	private final Catalog catalog; 
	public OrderService(OrderRepository repo,Catalog catalog){
		this.repo=repo;this.catalog=catalog;
	} 
	
	@Transactional 
	public Order placeOrder(User user,Cart cart){
		if(cart.isEmpty())throw new IllegalArgumentException("Giỏ hàng đang trống"); 
		Order order=new Order(user); 
		for(var item:cart.getItems())order.addItem(new OrderItem(order,catalog.findById(item.getBook().getId()),item.getQuantity())); 
		return repo.save(order);
	} 
}