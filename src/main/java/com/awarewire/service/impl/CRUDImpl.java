package com.awarewire.service.impl;

import com.awarewire.exception.ModelNotFoundException;
import com.awarewire.repo.IGenericRepo;
import com.awarewire.service.ICRUD;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public abstract class CRUDImpl<T, ID> implements ICRUD<T, ID> {

    protected abstract IGenericRepo<T, ID> getRepo();

    @Override
    public Mono<T> save(T t) {
        return getRepo().save(t);
    }

    @Override
    public Mono<T> update(String id, T t) {
        return getRepo().findById(id)
                .switchIfEmpty(Mono.error(new ModelNotFoundException("ID NOT FOUND: " + id)))
                .then(getRepo().save(t));
    }

    @Override
    public Flux<T> findAll() {
        return getRepo().findAll();
    }

    @Override
    public Mono<T> findById(String id) {
        return getRepo().findById(id)
                .switchIfEmpty(Mono.error(new ModelNotFoundException("ID NOT FOUND: " + id)));
    }

    @Override
    public Mono<Void> delete(String id) {
        return getRepo().findById(id)
                .switchIfEmpty(Mono.error(new ModelNotFoundException("ID NOT FOUND: " + id)))
                .then(getRepo().deleteById(id));
    }
}
