package hungtd.example.validation.repository;

import hungtd.example.validation.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IUserRepository extends JpaRepository<User,Integer> {
}
