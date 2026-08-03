package com.eazybytes.accounts.service;

import com.eazybytes.accounts.dto.CustomerDto;

public interface IAccountsService {

    /**
     * 
     * @param customerDto - CustomerDto Object
     */
    void createAccount(CustomerDto customerDto);

    /**
     * 
     * @param mobileNumber - Input mobileNumber
     * @return Accounts Details based on given mobileNumber
     */
    CustomerDto fetchAccount(String mobileNumber);

    /**
     * 
     * @param customerDto - CustomerDto Object
     * @return boolean indicating update Account Details is successful or not
     */
    boolean updateCustomer(CustomerDto customerDto);

    /**
     * 
     * @param mobileNumber
     * @return boolean indicating delete Account Details is successful or not
     */
    boolean deleteAccount(String mobileNumber);
}
