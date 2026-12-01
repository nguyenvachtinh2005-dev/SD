package bookstore.user;

import bookstore.repository.UserRepository; 
import org.springframework.stereotype.Service; 
import org.springframework.security.crypto.password.PasswordEncoder;

@Service public class UserService { 
	private final UserRepository repo; 
	private final PasswordEncoder encoder; 
	public UserService(UserRepository repo,PasswordEncoder encoder){
		this.repo=repo;this.encoder=encoder;
	} 
	public User register(String username,String password){
		if(!username.matches("[a-zA-Z0-9_]{3,30}")||password.length()<6||
				password.length()>70)throw new IllegalArgumentException("Tên đăng nhập 3–30 ký tự, mật khẩu 6–70 ký tự"); 
		if(repo.findByUsername(username).isPresent())throw new IllegalArgumentException("Tên đăng nhập đã tồn tại");
		return repo.save(new User(username,encoder.encode(password),Role.CUSTOMER));
	} 
	public User find(String username){
		return repo.findByUsername(username).orElseThrow();
	} 
}