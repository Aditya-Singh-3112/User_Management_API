package com.adityaSingh.UserApiApplication;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    // This interface remains empty. Spring Data creates the methods for you.
}