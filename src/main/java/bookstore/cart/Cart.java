package bookstore.cart; 
import bookstore.catalog.Book; 
import java.util.*; 
public class Cart { 
	private final Map<Long,CartItem> items=new LinkedHashMap<>(); 
	public Collection<CartItem> getItems(){
		return items.values();
	} 
	public void addBook(Book book,int quantity){
		if(quantity<1||quantity>999)throw new IllegalArgumentException("Số lượng phải từ 1 đến 999"); 
		int old=items.containsKey(book.getId())?items.get(book.getId()).getQuantity():0; update(book,old+quantity);
	} 
	public void update(Book book,int quantity){
		if(quantity<1||quantity>999)throw new IllegalArgumentException("Số lượng phải từ 1 đến 999");
		items.put(book.getId(),new CartItem(book,quantity));
		} 
	public void removeBook(long id){
		items.remove(id);} public long getTotal(){
		return items.values().stream().mapToLong(CartItem::getSubtotal).sum();
	} 
	public boolean isEmpty(){
		return items.isEmpty();
	} 
	public void clear(){
		items.clear();
	} 
}