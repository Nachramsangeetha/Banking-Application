package springbootapplication.Banking.Application.service;

import java.util.List;

import springbootapplication.Banking.Application.dto.AccountDto;
import springbootapplication.Banking.Application.entity.Account;

public interface AccountService {
 
	AccountDto createAccount(AccountDto accountDto);
	
	AccountDto getAccountById(Long id);
	
	AccountDto deposite(Long id,double amount);
	
	AccountDto withdraw(Long id,double amount);
	
	List<AccountDto> getAllAccounts();
	
	void deleteAccount(Long id);
}
