package bookstore.repository; 
import bookstore.user.User; 
import org.springframework.data.jpa.repository.JpaRepository; 

public interface UserRepository extends JpaRepository<User,Long> { 
	java.util.Optional<User> findByUsername(String username);
}