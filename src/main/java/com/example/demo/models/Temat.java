package com.example.demo.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "temat")
public class Temat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false, length = 255)
    private String tytul;
    @Column(columnDefinition = "Text")
    private String opis;
    @Column(columnDefinition = "Text")
    private String komentarz;
    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "status_enum")
    private StatusEnum status = StatusEnum.zarejestrowany;
    @Column(name = "data_zgloszenia")
    private LocalDate dataZgloszenia = LocalDate.now();
    @ManyToOne
    @JoinColumn(name = "class_id")
    private Klasa klasa;
    @ManyToOne
    @JoinColumn(name = "student_zglaszajacy_album")
    private Student studentZglaszajacy;
    @ManyToOne
    @JoinColumn(name = "pracownik_zglaszajacy_id")
    private Pracownik pracownikZglaszajacy;

    public void setId(Integer id) {
        this.id = id;
    }
    public Integer getId() {
        return id;
    }
    public void setTytul(String tytul) {
        this.tytul = tytul;
    }
    public String getTytul() {
        return tytul;
    }
    public void setOpis(String opis) {
        this.opis = opis;
    }
    public String getOpis() {
        return opis;
    }
    public void setKomentarz(String komentarz) {
        this.komentarz = komentarz;
    }
    public String getKomentarz() {
        return komentarz;
    }
    public void setStatus(StatusEnum status) {
        this.status = status;
    }
    public StatusEnum getStatus() {
        return status;
    }
    public void setDataZgloszenia(LocalDate dataZgloszenia) {
        this.dataZgloszenia = dataZgloszenia;
    }
    public LocalDate getDataZgloszenia() {
        return dataZgloszenia;
    }
    public void setKlasa(Klasa klasa) {
        this.klasa = klasa;
    }
    public Klasa getKlasa() {
        return klasa;
    }
    public void setStudentZglaszajacy(Student studentZglaszajacy) {
        this.studentZglaszajacy = studentZglaszajacy;
    }
    public Student getStudentZglaszajacy() {
        return studentZglaszajacy;
    }
    public void setPracownikZglaszajacy(Pracownik pracownikZglaszajacy) {
        this.pracownikZglaszajacy = pracownikZglaszajacy;
    }
    public Pracownik getPracownikZglaszajacy() {
        return pracownikZglaszajacy;
    }
}
