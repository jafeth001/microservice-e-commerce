package com.ecommerce.user_service.repository;

import com.ecommerce.user_service.modules.User;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User,String>{
    Optional<User> findByEmail(String email);
}
