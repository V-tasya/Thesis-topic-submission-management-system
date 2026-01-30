package com.example.demo.controllers;

import com.example.demo.models.StatusEnum;
import com.example.demo.models.Temat;
import com.example.demo.repositories.PracownikRepository;
import com.example.demo.repositories.StudentRepository;
import com.example.demo.repositories.TematRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
/**
 * Controller managing promoter's functions such as submission, approval
 * and management of student proposals.
 */
@Controller
@RequestMapping("/topics")
public class PromotorController {
    private final TematRepository tematRepository;
    private final PracownikRepository pracownikRepository;
    @Autowired
    private StudentRepository studentRepository;

    public PromotorController(TematRepository tematRepository, PracownikRepository pracownikRepository) {
        this.tematRepository = tematRepository;
        this.pracownikRepository = pracownikRepository;
    }

    @GetMapping("/all")
    public String listTopics(Model model) {
        List<StatusEnum> excludedStatuses = List.of(StatusEnum.zarejestrowany, StatusEnum.odrzucony_promotorem);
        List<Temat> topics = tematRepository.findByStatusNotIn(excludedStatuses);
        model.addAttribute("topics", topics);
        return "main_page";
    }

    @GetMapping("/submit")
    public String showSubmitForm() {
        return "add_topic";
    }

    @PostMapping("/submit")
    public String submitTopic(@RequestParam("topic") String topic, @RequestParam("description") String description, Principal principal) {
        Temat newTemat = new Temat();
        newTemat.setTytul(topic);
        newTemat.setOpis(description);
        newTemat.setStatus(StatusEnum.oczekuje_zatwierdzenia);
        if (principal != null) {

            String username = principal.getName();
            pracownikRepository.findByEmail(username).ifPresent(pracownik -> {
                newTemat.setPracownikZglaszajacy(pracownik);
            });
            studentRepository.findByEmail(username).ifPresent(student -> {
                newTemat.setStudentZglaszajacy(student);
            });
        }

        tematRepository.save(newTemat);
        return "redirect:/topics/all";
    }

    @GetMapping("/signature")
    public String showSignatureForm(@RequestParam(value = "status", required = false) StatusEnum status, Model model) {
        List<Temat> topics;
        topics = tematRepository.findByStatus(StatusEnum.zatwierdzony);

        model.addAttribute("topics", topics);
        return "signature_topic";
    }

    @PostMapping("/signature")
    public String signatureTopic(@RequestParam("id") Integer topicId, @RequestParam("newStatus") StatusEnum newStatus){
        tematRepository.findById(topicId).ifPresent(temat -> {
            temat.setStatus(newStatus);
            tematRepository.save(temat);
        });
        return "redirect:/topics/all";
    }

    @GetMapping("/propositions")
    public String listStudentPropositions(Model model) {
        List<Temat> studentTopics = tematRepository.findByStudentZglaszajacyIsNotNullAndStatus(StatusEnum.zarejestrowany);
        model.addAttribute("topics", studentTopics);
        return "students_propositions";
    }

    @GetMapping("/view/{id}")
    public String showView(@PathVariable("id") Integer topicId, Model model) {
        Temat temat = tematRepository.findById(topicId).orElse(null);
        model.addAttribute("topic", temat);
        return "student_topic_details";
    }

    @PostMapping("/approve/{id}")
    public String approveTopic(@PathVariable("id") Integer topicId) {
        tematRepository.findById(topicId).ifPresent(temat -> {
            temat.setStatus(StatusEnum.oczekuje_zatwierdzenia);
            tematRepository.save(temat);
        });
        return "redirect:/topics/all";
    }

    @PostMapping("/reject/{id}")
    public String rejectTopic(@PathVariable("id") Integer topicId, @RequestParam(value = "komentarz", required = false) String komentarz) {
        tematRepository.findById(topicId).ifPresent(temat -> {
            temat.setStatus(StatusEnum.odrzucony_promotorem);
            if (komentarz != null && !komentarz.trim().isEmpty()) {
                temat.setKomentarz(komentarz);
            }
            tematRepository.save(temat);
        });
        return "redirect:/topics/all";
    }
}