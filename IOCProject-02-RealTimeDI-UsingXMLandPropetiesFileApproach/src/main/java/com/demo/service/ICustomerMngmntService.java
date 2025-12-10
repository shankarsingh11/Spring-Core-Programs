package com.demo.service;

import com.demo.dto.CustomerDTO;

public interface ICustomerMngmntService {

    public String calculateSimpleInterest(CustomerDTO dto) throws Exception;
}
