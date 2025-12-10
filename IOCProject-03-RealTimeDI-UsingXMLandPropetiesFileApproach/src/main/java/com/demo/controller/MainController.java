package com.demo.controller;

import com.demo.dto.CustomerDTO;
import com.demo.service.ICustomerMngmntService;
import com.demo.vo.CustomerVO;

public class MainController {

    private  ICustomerMngmntService service;

    public MainController(ICustomerMngmntService service) {
        this.service = service;
        System.out.println("MainController :: One Param constructor---" + service.getClass().getName());
    }

    public String processCustomer(CustomerVO vo) throws Exception
    {
        CustomerDTO customerDTO = new CustomerDTO();

        customerDTO.setCustomerName(vo.getCustomerName());
        customerDTO.setCustomerAddress(vo.getCustomerAddress());
        customerDTO.setPamt(Float.parseFloat(vo.getPamt()));
        customerDTO.setRate(Float.parseFloat(vo.getRate()));
        customerDTO.setTime(Float.parseFloat(vo.getTime()));

        String result = service.calculateSimpleInterest(customerDTO);
        return result;
    }

    @Override
    public String toString() {
        return "MainController{" +
                "service=" + service +
                '}';
    }
}
