package com.example.demo.models;

import jakarta.persistence.*;

@Entity
@Table(name="pracownik")
public class Pracownik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 100)
    private String imie;
    @Column(nullable = false, length = 100)
    private String nazwisko;
    @Column(nullable = false, unique = true, length = 255)
    private String email;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String haslo;
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "role_enum")
    private RoleEnum rola;
    @Enumerated(EnumType.STRING)
    @Column(name = "zdjecie_typ", columnDefinition = "file_type_enum")
    private FileTypeEnum zdjecieTyp;
    @Column(name = "zdjecie_url")
    private String zdjecieUrl;

    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return id;
    }
    public void setImie(String imie) {
        this.imie = imie;
    }
    public String getImie() {
        return imie;
    }
    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }
    public String getNazwisko() {
        return nazwisko;
    }
    public void setEmail(String mail) {
        this.email = mail;
    }
    public String getEmail() {
        return email;
    }
    public void setHaslo(String password) {
        this.haslo = password;
    }
    public String getHaslo() {
        return haslo;
    }
    public void setRola(RoleEnum roleEnum) {
        this.rola = roleEnum;
    }

    public RoleEnum getRola() {
        return rola;
    }
    public void setZdjecieTyp(FileTypeEnum fileTypeEnum) {
        this.zdjecieTyp = fileTypeEnum;
    }
    public FileTypeEnum getZdjecieTyp() {
        return zdjecieTyp;
    }

    public void setZdjecieUrl(String url) {
        this.zdjecieUrl = url;
    }
    public String getZdjecieUrl() {
        return zdjecieUrl;
    }
}
