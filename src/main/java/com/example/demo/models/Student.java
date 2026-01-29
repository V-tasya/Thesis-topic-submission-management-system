package com.example.demo.models;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {
    @Id
    @Column(name = "numer_albumu")
    private Integer numerAlbumu;
    @Column(nullable = false, length = 100)
    private String imie;
    @Column(nullable = false, length = 100)
    private String nazwisko;
    @Column(nullable = false, unique = true, length = 255)
    private String email;
    @Column(nullable = false, columnDefinition = "TEXT")
    private String haslo;
    @Enumerated(EnumType.STRING)
    @Column(name = "zdjecie_typ", columnDefinition = "file_type_enum")
    private FileTypeEnum zdjecieTyp;
    @Column(name = "zdjecie_url")
    private String zdjecieUrl;
    @ManyToOne
    @JoinColumn(name = "temat_id")
    private Temat temat;

    public void setNumerAlbumu(Integer id) {
        this.numerAlbumu = id;
    }
    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }
    public Integer getNumerAlbumu() {
        return numerAlbumu;
    }
    public String getNazwisko() {
        return nazwisko;
    }
    public void setImie(String imie) {
        this.imie = imie;
    }
    public String getImie() {
        return imie;
    }
    public void setEmail(String mail) {
        this.email = mail;
    }
    public String getEmail() {
        return email;
    }
    public void setZdjecieTyp(FileTypeEnum fileTypeEnum) {
        this.zdjecieTyp = fileTypeEnum;
    }
    public FileTypeEnum getZdjecieTyp() {
        return zdjecieTyp;
    }
    public void setHaslo(String password) {
        this.haslo = password;
    }
    public String getHaslo() {
        return haslo;
    }
    public void setZdjecieUrl(String url) {
        this.zdjecieUrl = url;
    }
    public String getZdjecieUrl() {
        return zdjecieUrl;
    }
    public void setTemat(Temat temat) {
        this.temat = temat;
    }
    public Temat getTemat() {
        return temat;
    }
}
