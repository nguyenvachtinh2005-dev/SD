package bookstore.web; 

import bookstore.catalog.Catalog; 
import bookstore.user.Role;
import bookstore.repository.UserRepository; 
import bookstore.user.*; 
import org.springframework.boot.CommandLineRunner; 
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder; 

@Configuration 
public class SeedData { 
	@Bean CommandLineRunner seed(Catalog catalog,UserRepository users,PasswordEncoder encoder)
	{
		return args->{if(catalog.findAll().isEmpty())
		{
			catalog.addBook("Dế Mèn phiêu lưu ký","Tô Hoài",100000,"Hành trình trưởng thành đầy thú vị của Dế Mèn.");
			catalog.addBook("Nhà giả kim","Paulo Coelho",150000,"Câu chuyện về hành trình theo đuổi ước mơ.");
			catalog.addBook("Tôi thấy hoa vàng trên cỏ xanh","Nguyễn Nhật Ánh",120000,"Những ký ức tuổi thơ tại làng quê Việt Nam.");
		}
		if(users.findByUsername("admin").isEmpty())users.save(new User("admin",encoder.encode("admin123"),Role.ADMIN));
		if(users.findByUsername("customer").isEmpty())users.save(new User("customer",encoder.encode("customer123"),Role.CUSTOMER));
		};
	} 
}