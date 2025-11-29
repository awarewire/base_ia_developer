package com.awarewire.service.impl;

import com.awarewire.model.Book;
import com.awarewire.repo.IBookRepo;
import com.awarewire.repo.IGenericRepo;
import com.awarewire.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@RequiredArgsConstructor
public class BookServiceImpl extends CRUDImpl<Book, String> implements IBookService {

    private final IBookRepo repo;

    @Override
    protected IGenericRepo<Book, String> getRepo() {
        return repo;
    }

    @Override
    public Flux<Book> getBooksByCategory(String name) {
        return repo.findByCategoryNameContainingIgnoreCase(name);
    }
}
