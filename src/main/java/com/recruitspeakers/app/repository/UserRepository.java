package com.recruitspeakers.app.repository;

import com.recruitspeakers.app.domain.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    // позже можно добавить методы типа findByEmail(...)
}