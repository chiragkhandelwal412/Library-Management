package com.library.LibraryManagement.Repository;

import com.library.LibraryManagement.Entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
}
