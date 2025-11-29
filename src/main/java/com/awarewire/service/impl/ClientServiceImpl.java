package com.awarewire.service.impl;

import com.awarewire.model.Client;
import com.awarewire.repo.IClientRepo;
import com.awarewire.repo.IGenericRepo;
import com.awarewire.service.IClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class ClientServiceImpl extends CRUDImpl<Client, String> implements IClientService {

    private final IClientRepo repo;

    @Override
    protected IGenericRepo<Client, String> getRepo() {
        return repo;
    }
}
