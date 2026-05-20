package springbootapplication.Banking.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import springbootapplication.Banking.Application.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{
  
}
