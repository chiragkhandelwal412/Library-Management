package com.library.LibraryManagement.Repository;

import com.library.LibraryManagement.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
