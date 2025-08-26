package com.user.crud.infrastructure.adapter;

import com.user.crud.infrastructure.adapter.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
