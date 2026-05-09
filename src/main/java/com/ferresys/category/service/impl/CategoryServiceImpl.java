package com.ferresys.category.service.impl;

import com.ferresys.category.Category;
import com.ferresys.category.dto.CategoryRequest;
import com.ferresys.category.dto.CategoryResponse;
import com.ferresys.category.mapper.CategoryMapper;
import com.ferresys.category.repository.CategoryRepository;
import com.ferresys.category.service.CategoryService;
import com.ferresys.common.exception.DuplicateCategoryException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public void create(final CategoryRequest request) {
        checkIfCategoryExistsByName(request.getName());

        final Category category = categoryMapper.toEntity(request);
        categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse findById(final UUID id) {
        return categoryRepository.findById(id)
                .map(categoryMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponse> findAll(final Pageable pageable) {
        return categoryRepository.findAll(pageable)
                .map(categoryMapper::toResponse);
    }

    @Override
    public void update(final UUID id, final CategoryRequest request) {
        final Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));

        if (!category.getName().equalsIgnoreCase(request.getName())) {
            checkIfCategoryExistsByName(request.getName());
        }

        categoryMapper.merge(category, request);
    }

    @Override
    public void delete(final UUID id) {
        final Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    private void checkIfCategoryExistsByName(final String name) {
        if (categoryRepository.findByNameIgnoreCase(name).isPresent()) {
            log.debug("Category already exists: {}", name);
            throw new DuplicateCategoryException(name);
        }
    }
}
