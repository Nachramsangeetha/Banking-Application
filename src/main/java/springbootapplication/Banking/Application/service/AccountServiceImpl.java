package springbootapplication.Banking.Application.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import springbootapplication.Banking.Application.dto.AccountDto;
import springbootapplication.Banking.Application.entity.Account;
import springbootapplication.Banking.Application.mapper.AccountMapper;
import springbootapplication.Banking.Application.repository.AccountRepository;
@Service
public class AccountServiceImpl implements AccountService {
 
	private AccountRepository accountRepository;
	
	public AccountServiceImpl(AccountRepository accountRepository) {
		super();
		this.accountRepository = accountRepository;
	}

	@Override
	public AccountDto createAccount(AccountDto accountDto) {
	Account account =AccountMapper.maptoAccount(accountDto);
	 Account savedAccount= accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto getAccountById(Long id) {
	Account account=	accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accont doesnt exists"));
		return AccountMapper.mapToAccountDto(account);
	}

	@Override
	public AccountDto deposite(Long id, double amount) {
		Account account=	accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accont doesnt exists"));
		double total=account.getBalance()+amount;
		account.setBalance(total);
		 Account savedaccount=accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedaccount);
	}

	@Override
	public AccountDto withdraw(Long id, double amount) {
	  
		Account account=	accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accont doesnt exists"));
	    if(account.getBalance()<amount)
	    {
	    	throw new RuntimeException("Insufficient amount");
	    }
	    double total =account.getBalance()-amount;
	    account.setBalance(total);
	    Account savedAccount =accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public List<AccountDto> getAllAccounts() {
		List<Account> accounts = accountRepository.findAll();
		return accounts.stream().map(account -> AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
		
	}

	@Override
	public void deleteAccount(Long id) {
		
		Account account=	accountRepository.findById(id).orElseThrow(()->new RuntimeException("Accont doesnt exists"));
		
		accountRepository.deleteById(id);
	}
	

}
