package bookstore.cart; 

import bookstore.catalog.Book; 
public class CartItem { 
	private final Book book; 
	private final int quantity; 
	public CartItem(Book book,int quantity){
		this.book=book;this.quantity=quantity;
	} 
	public Book getBook(){
		return book;
	} 
	public int getQuantity(){
		return quantity;
	} 
	public long getSubtotal(){
		return book.getPrice()*quantity;
	} 
}