package com.example.demo.models;

import jakarta.persistence.*;
@Entity
@Table(name = "class")
public class Klasa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "nomer_grupy", nullable = false, unique = true)
    private Integer numerGrupy;
    @Column(name = "liczba_studentow")
    private Integer liczbaStudentow = 0;

    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return id;
    }
    public void setNumerGrupy(Integer numerGrupy) {
        this.numerGrupy = numerGrupy;
    }
    public Integer getNumerGrupy() {
        return numerGrupy;
    }
    public void setLiczbaStudentow(Integer liczbaStudentow) {
        this.liczbaStudentow = liczbaStudentow;
    }
    public Integer getLiczbaStudentow() {
        return liczbaStudentow;
    }
}
