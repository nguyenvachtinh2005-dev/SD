package bookstore.user; 
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.*; 
import org.springframework.dao.DataIntegrityViolationException; 

@Controller 
public class UserController { 
	private final UserService users; 
	public UserController(UserService users){
		this.users=users;
	} 
	
	@GetMapping("/login") 
	String login(){
		return "login";
	} 
	@GetMapping("/register") 
	String form(){
		return "register";
	} 
	@PostMapping("/register") 
	String register(@RequestParam String username,@RequestParam String password,Model model){
		try{
			users.register(username,password);
			return "redirect:/login?registered";
		}catch(IllegalArgumentException e){
			model.addAttribute("error",e.getMessage());
		}catch(DataIntegrityViolationException e){
			model.addAttribute("error","Tên đăng nhập đã tồn tại");
		}return "register";
	} 
}