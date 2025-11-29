package com.awarewire.service.impl;

import com.awarewire.model.Category;
import com.awarewire.repo.ICategoryRepo;
import com.awarewire.repo.IGenericRepo;
import com.awarewire.service.ICategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class CategoryServiceImpl extends CRUDImpl<Category, String> implements ICategoryService {

    private final ICategoryRepo repo;

    @Override
    protected IGenericRepo<Category, String> getRepo() {
        return repo;
    }

    
}
