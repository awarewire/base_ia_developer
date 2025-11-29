package com.awarewire.service;

import com.awarewire.model.Book;
import reactor.core.publisher.Flux;

public interface IBookService extends ICRUD<Book, String> {

    Flux<Book> getBooksByCategory(String name);
}
