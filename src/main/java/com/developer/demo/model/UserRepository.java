package com.developer.demo.model;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<CarUser, Long> {
	Optional<CarUser> findByUsername(String username);
}
