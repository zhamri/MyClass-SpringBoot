package my.zhamri.mytutorialspringbootcms.repository;

import my.zhamri.mytutorialspringbootcms.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> { }
