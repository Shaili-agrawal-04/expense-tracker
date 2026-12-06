package com.expensetracker.expensetrackerbackend.controller;

import com.expensetracker.expensetrackerbackend.service.CategoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CategoryController.class)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CategoryService categoryService;

    @Test
    void getAllCategoriesTest() throws Exception {

        when(categoryService.getAllCategories())
                .thenReturn(java.util.Collections.emptyList());

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));

        verify(categoryService).getAllCategories();
    }
    @Test
    void createCategoryTest() throws Exception {

        when(categoryService.saveCategory(any(
                com.expensetracker.expensetrackerbackend.entity.Category.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        mockMvc.perform(post("/api/categories")
                        .contentType("application/json")
                        .content("""
                            {
                                "name": "Food",
                                "type": "EXPENSE"
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Food"))
                .andExpect(jsonPath("$.type").value("EXPENSE"));

        verify(categoryService).saveCategory(any(
                com.expensetracker.expensetrackerbackend.entity.Category.class));
    }
}