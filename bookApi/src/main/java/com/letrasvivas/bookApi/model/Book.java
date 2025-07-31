package com.letrasvivas.bookApi.model;
import jakarta.persistence.*;
import lombok.*;


@Entity

//funcionan para generar los setter y getter y los constructores vacios o totalmente llenos
// si quisiera con algunso campos los constructores si sera a manita
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private int publishYear;


}
