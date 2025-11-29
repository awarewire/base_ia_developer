package com.awarewire.service.impl;

import com.awarewire.model.Sale;
import com.awarewire.repo.ISaleRepo;
import com.awarewire.repo.IGenericRepo;
import com.awarewire.service.ISaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class SaleServiceImpl extends CRUDImpl<Sale, String> implements ISaleService {

    private final ISaleRepo repo;

    @Override
    protected IGenericRepo<Sale, String> getRepo() {
        return repo;
    }

   
}
