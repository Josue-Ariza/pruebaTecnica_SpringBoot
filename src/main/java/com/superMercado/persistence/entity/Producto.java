package com.superMercado.persistence.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String nombre;


    @Column(name = "price")
    private Double precioVenta;


    @Column(name = "description")
    private String descripcion;

    @Column(name = "createdDate")
    private Date fecha;
}
