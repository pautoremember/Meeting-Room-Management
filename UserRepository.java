package project.portfolio.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.portfolio.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {}