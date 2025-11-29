package com.awarewire.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("clients")
public class Client {

    @Id
    private String idClient;

    @Indexed
    private String primaryName;

    private String lastName;

    private LocalDate birthDate;
}
