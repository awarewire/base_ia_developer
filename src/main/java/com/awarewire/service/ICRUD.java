package com.awarewire.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ICRUD<T, ID> {

    Mono<T> save(T t);
    Mono<T> update(String id, T t);
    Flux<T> findAll();
    Mono<T> findById(String id);
    Mono<Void> delete(String id);
}
