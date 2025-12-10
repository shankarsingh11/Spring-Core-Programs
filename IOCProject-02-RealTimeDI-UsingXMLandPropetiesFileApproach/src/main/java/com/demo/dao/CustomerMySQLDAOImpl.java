package com.demo.dao;

import com.demo.bo.CustomerBO;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.sql.*;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executor;

// Data Access Object
public class CustomerMySQLDAOImpl  implements ICustomerDAO{

    private static final String REALTIMEDI_CUSTOMER_INSERT_QUERY = "insert into customer(`cname`,`caddress`,`pamt`,`rate`,`time`,`intramount`)values(?,?,?,?,?,?)";
    private DataSource dataSource;

    public CustomerMySQLDAOImpl(DataSource dataSource) {
        this.dataSource = dataSource;
        System.out.println("CustomerMysqlDAOImpl :: 1 Param constructor ----" + dataSource.getClass().getName());

    }

    @Override
    public int save(CustomerBO bo) throws Exception {
        int count = 0;

       try(Connection connection = dataSource.getConnection(); PreparedStatement preparedStatement = connection.prepareStatement(REALTIMEDI_CUSTOMER_INSERT_QUERY)){

           preparedStatement.setString(1, bo.getCustomerName());
           preparedStatement.setString(2, bo.getCustomerAddress());
           preparedStatement.setFloat(3,bo.getPamt());
           preparedStatement.setFloat(4,bo.getRate());
           preparedStatement.setFloat(5,bo.getTime());
           preparedStatement.setFloat(6,bo.getIntrAmount());

           count = preparedStatement.executeUpdate();


       } catch (SQLException se) {
         se.printStackTrace();
       }catch (Exception e){
           e.printStackTrace();
           throw e;
       }
        return count;
    }

    @Override
    public String toString() {
        return "CustomerMySQLDAOImpl{" +
                "dataSource=" + dataSource +
                '}';
    }
}
