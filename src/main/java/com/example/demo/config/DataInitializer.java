package com.example.demo.config;

import com.example.demo.models.FileTypeEnum;
import com.example.demo.models.Pracownik;
import com.example.demo.models.RoleEnum;
import com.example.demo.models.Student;
import com.example.demo.repositories.PracownikRepository;
import com.example.demo.repositories.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration class responsible for initializing the database with default data
 * upon application startup.
 */
@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner fillDatabase(StudentRepository studentRepository, PracownikRepository pracownikRepository) {
        return  args -> {
            if (!studentRepository.existsById(123456)) {
                Student student = new Student();
                student.setNumerAlbumu(123456);
                student.setImie("Neville");
                student.setNazwisko("Longbottom");
                student.setEmail("neville.longbottom@pwr.edu.pl");
                student.setHaslo("student");
                student.setZdjecieTyp(FileTypeEnum.jpg);
                student.setZdjecieUrl("/images/profiles/student.jpg");
                studentRepository.save(student);
            }

            createPracownikIfNotFound(pracownikRepository, "rimus.lupin@pwr.edu.pl", "Rimus", "Lupin", "promotor",
                    RoleEnum.promotor, FileTypeEnum.jpg, "/images/profiles/promotor.jpg");
            createPracownikIfNotFound(pracownikRepository, "dolores.umbridge@pwr.edu.pl", "Dolores", "Umbridge", "oz",
                    RoleEnum.OZ, FileTypeEnum.jpg, "/images/profiles/oz.jpg");
            createPracownikIfNotFound(pracownikRepository,"minerva.mcgonall@pwr.edu.pl", "Minerva", "McGonagall", "prodziekan",
                    RoleEnum.prodziekan, FileTypeEnum.jpg, "/images/profiles/prodziekan.jpg");

            System.out.println("The data base was filled with student, promotor, os and prodziekan");
        };
    }

    private void createPracownikIfNotFound(PracownikRepository repository, String email, String imie, String nazwisko, String haslo, RoleEnum rola, FileTypeEnum type, String url) {
        if (repository.findByEmail(email).isEmpty()) {
            Pracownik pracownik = new Pracownik();
            pracownik.setImie(imie);
            pracownik.setNazwisko(nazwisko);
            pracownik.setEmail(email);
            pracownik.setHaslo(haslo);
            pracownik.setRola(rola);
            pracownik.setZdjecieTyp(type);
            pracownik.setZdjecieUrl(url);
            repository.save(pracownik);
        }
    }
}
