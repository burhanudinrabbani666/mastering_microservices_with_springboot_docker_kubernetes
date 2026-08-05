package com.eazybytes.accounts.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsContactInfoDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ErrorResponseDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.service.IAccountsService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(path = "/api", produces = { MediaType.APPLICATION_JSON_VALUE })
@RequiredArgsConstructor
@Validated
public class AccountsController {

	private final IAccountsService accountsService;

	@Value("${build.version}")
	private String buildVersion;

	private final Environment environment;

	private final AccountsContactInfoDto accountsContactInfoDto;

	@Operation(summary = "Create Account REST API", description = "REST API to create new Customer &  Account inside EazyBank")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "HTTP Status CREATED"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@PostMapping(path = "/create")
	public ResponseEntity<ResponseDto> createAccount(@Valid @RequestBody CustomerDto customerDto) {
		this.accountsService.createAccount(customerDto);
		ResponseDto responseDto = new ResponseDto(AccountsConstants.STATUS_201, AccountsConstants.MESSAGE_201);
		return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
	}

	@Operation(summary = "Fetch Account Details REST API", description = "REST API to fetch Customer &  Account details based on a mobile number")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@GetMapping("/fetch")
	public ResponseEntity<CustomerDto> fetchAccountDetail(@RequestParam String mobileNumber) {
		CustomerDto customerDto = this.accountsService.fetchAccount(mobileNumber);
		return ResponseEntity.status(HttpStatus.OK).body(customerDto);
	}

	@Operation(summary = "Update Account Details REST API", description = "REST API to update Customer &  Account details based on a account number")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "417", description = "Expectation Failed"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@PutMapping("/update")
	public ResponseEntity<ResponseDto> updateAccountDetail(@Valid @RequestBody CustomerDto customerDto) {
		HttpStatus statusCode = HttpStatus.EXPECTATION_FAILED;
		String statusCodeString = AccountsConstants.STATUS_417;
		String message = AccountsConstants.MESSAGE_417_UPDATE;

		boolean isUpdated = this.accountsService.updateCustomer(customerDto);
		if (isUpdated) {
			statusCode = HttpStatus.OK;
			statusCodeString = AccountsConstants.STATUS_200;
			message = AccountsConstants.MESSAGE_200;
		}

		return ResponseEntity.status(statusCode).body(new ResponseDto(statusCodeString, message));
	}

	@Operation(summary = "Delete Account & Customer Details REST API", description = "REST API to delete Customer &  Account details based on a mobile number")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "417", description = "Expectation Failed"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@DeleteMapping("/delete")
	public ResponseEntity<ResponseDto> deleteAccount(@RequestParam String mobileNumber) {
		HttpStatus statusCode = HttpStatus.INTERNAL_SERVER_ERROR;
		String statusCodeString = AccountsConstants.STATUS_500;
		String message = AccountsConstants.MESSAGE_500;

		boolean isDeleted = this.accountsService.deleteAccount(mobileNumber);
		if (isDeleted) {
			statusCode = HttpStatus.OK;
			statusCodeString = AccountsConstants.STATUS_200;
			message = AccountsConstants.MESSAGE_200;
		}

		return ResponseEntity.status(statusCode).body(new ResponseDto(statusCodeString, message));
	}

	@Operation(summary = "Get build information", description = "Get build information that is depolyed into accounts microservice")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@GetMapping("/build-info")
	public ResponseEntity<String> getBuildInfo() {
		return ResponseEntity.status(HttpStatus.OK).body(this.buildVersion);
	}

	@Operation(summary = "Get Java version information", description = "Get Java version information that is depolyed into accounts microservice")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@GetMapping("/java-version")
	public ResponseEntity<String> getJavaVersion() {
		return ResponseEntity.status(HttpStatus.OK).body(environment.getProperty("JAVA_HOME"));
	}

	@Operation(summary = "Get Contact information", description = "Get Contact information details that can be reached out in case of any issues")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "HTTP Status OK"),
			@ApiResponse(responseCode = "500", description = "HTTP Status Internal Server Error", content = @Content(schema = @Schema(implementation = ErrorResponseDto.class)))
	})
	@GetMapping("/contact-info")
	public ResponseEntity<AccountsContactInfoDto> getContactInfo() {
		return ResponseEntity.status(HttpStatus.OK).body(this.accountsContactInfoDto);
	}
}