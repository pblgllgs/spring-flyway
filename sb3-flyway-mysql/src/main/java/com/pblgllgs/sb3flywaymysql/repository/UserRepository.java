package com.pblgllgs.sb3flywaymysql.repository;

import com.pblgllgs.sb3flywaymysql.entity.User;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends ListCrudRepository<User, Long> {
}
