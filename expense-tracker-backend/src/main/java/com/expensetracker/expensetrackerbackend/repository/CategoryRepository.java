package com.expensetracker.expensetrackerbackend.repository;
import com.expensetracker.expensetrackerbackend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository
    extends JpaRepository<Category, Long> {
}
