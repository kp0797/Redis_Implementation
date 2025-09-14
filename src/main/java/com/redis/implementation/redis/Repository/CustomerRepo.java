package com.redis.implementation.redis.Repository;

import com.redis.implementation.redis.Entity.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepo extends CrudRepository<Customer,String> {


}
