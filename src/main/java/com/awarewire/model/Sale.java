package com.awarewire.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("sales")
public class Sale {

    @Id
    private String idSale;

    @DBRef
    private Client client;

    @Indexed
    private LocalDateTime moment;

    private double total;

    private boolean status;

    private List<SaleDetail> details;
}
