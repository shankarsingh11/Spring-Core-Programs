package com.demo.service;

import com.demo.bo.CustomerBO;
import com.demo.dao.ICustomerDAO;
import com.demo.dto.CustomerDTO;

public class CustomerMngmntServiceImpl implements ICustomerMngmntService {

    private ICustomerDAO dao;

    public CustomerMngmntServiceImpl(ICustomerDAO dao) {
        this.dao = dao;
        System.out.println("CustomerMngmntServieImpl :: 1 Param constructor----" + dao.getClass().getName());
    }

    @Override
    public String calculateSimpleInterest(CustomerDTO dto) throws Exception {

        float intrAmount = (dto.getPamt() * dto.getRate() * dto.getTime())/100.0f;

        CustomerBO customerBO = new CustomerBO();

        customerBO.setCustomerName(dto.getCustomerName());
        customerBO.setCustomerAddress(dto.getCustomerAddress());
        customerBO.setPamt(dto.getPamt());
        customerBO.setRate(dto.getRate());
        customerBO.setTime(dto.getTime());
        customerBO.setIntrAmount(intrAmount);


        int count = dao.save(customerBO);
        return count == 0 ? "Customer Registration Failed..."
                : "Customer Registration SuccessFull---> SimpleInterestAmount :: " + intrAmount;
    }

    @Override
    public String toString() {
        return "CustomerMngmntServiceImpl{" +
                "dao=" + dao +
                '}';
    }
}
