package com.example.demo.controllers;

import com.example.demo.models.StatusEnum;
import com.example.demo.models.Student;
import com.example.demo.models.Temat;
import com.example.demo.repositories.StudentRepository;
import com.example.demo.repositories.TematRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
/**
 * Controller that manages students functions,
 * allowing them to track their submitted thesis topics and propose new ones.
 */
@Controller
@RequestMapping("/student")
public class StudentController {
    private final TematRepository tematRepository;
    private final StudentRepository studentRepository;

    public StudentController(TematRepository tematRepository, StudentRepository studentRepository) {
        this.tematRepository = tematRepository;
        this.studentRepository = studentRepository;
    }

    @GetMapping("/main")
    public String mainPage() {
        return "student_main";
    }

    @GetMapping("/topics")
    public String listTopics(Model model, Principal principal) {
        String email = principal.getName();
        Student student = studentRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("Student not found"));

        model.addAttribute("topics", tematRepository.findByStudentZglaszajacy(student));
        return "student_topics";
    }

    @GetMapping("/view/{id}")
    public String showView(@PathVariable("id") Integer topicId, Model model) {
        Temat temat = tematRepository.findById(topicId).orElse(null);
        model.addAttribute("topic", temat);
        return "student_topic_details";
    }

    @GetMapping("/submit")
    public String showSubmitForm() {
        return "student_add_topic";
    }

    @PostMapping("/submit")
    public String submitTopic(@RequestParam("topic") String topic, @RequestParam("description") String description, Principal principal, Model model) {
        Temat newTemat = new Temat();
        newTemat.setTytul(topic);
        newTemat.setOpis(description);
        newTemat.setStatus(StatusEnum.zarejestrowany);

        if (principal != null) {
            studentRepository.findByEmail(principal.getName()).ifPresent(newTemat::setStudentZglaszajacy);
        }

        Temat savedTemat = tematRepository.save(newTemat);
        String numer = "ZPI-" + LocalDate.now().getYear() + "-" + String.format("%03d", savedTemat.getId());
        String data = savedTemat.getDataZgloszenia().format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        model.addAttribute("numer", numer);
        model.addAttribute("data", data);

        return "student_confirmation";
    }
}

