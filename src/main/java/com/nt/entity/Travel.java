//Travel.java
package com.nt.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

//Mysql Table
@Entity
@Table(name = "Travel")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Travel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    @NonNull
    private String destination;

    @Column
    @NonNull
    private String transportationMode;

    @Column
    @NonNull
    private Double price;

}
