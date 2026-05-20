package springbootapplication.Banking.Application.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import springbootapplication.Banking.Application.dto.AccountDto;
import springbootapplication.Banking.Application.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
	private AccountService accountservice;
	
	public AccountController (AccountService accountservice)
	{
		this.accountservice =accountservice;
	}
 
	// add account rest api
	@PostMapping
	public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto)
	{
		return new ResponseEntity<>(accountservice.createAccount(accountDto),HttpStatus.CREATED);
	}
	// get acount restapi
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> getAccountbyid(@PathVariable Long id)
	{
		AccountDto accountdto= accountservice.getAccountById(id);
		return ResponseEntity.ok(accountdto);
	}
	// deposite restapi
	@PutMapping("/{id}/deposit")
	public ResponseEntity<AccountDto> deposite( @PathVariable Long  id,@RequestBody Map<String,Double> request)
	{
		Double amount =request.get("amount");
		AccountDto accountDto =accountservice.deposite(id, amount);
		return ResponseEntity.ok(accountDto);
	}
	//withdraw rest api
	@PutMapping("/{id}/withdraw")
	public ResponseEntity<AccountDto> withdraw(@PathVariable Long id, @RequestBody Map<String ,Double>request)
	{
		double amount =request.get("amount");
		AccountDto accountDto= accountservice.withdraw(id, amount);
		return ResponseEntity.ok(accountDto);
	}
	// Get All Accounts RestAPI
	@GetMapping
	public ResponseEntity<List<AccountDto>> getAllAccounts()
	{
		List<AccountDto> accounts = accountservice.getAllAccounts();
		return ResponseEntity.ok(accounts);
	}
	// Delete Account REST ApI
	@DeleteMapping("/{id}")
	public ResponseEntity<String> delteAccount(@PathVariable Long id)
	{
		accountservice.deleteAccount(id);
		return ResponseEntity.ok("Account is deleted successfully");
	}
}
