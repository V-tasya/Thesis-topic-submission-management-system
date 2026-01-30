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
/**
 * Controller for the Program Committee (OZ) responsible for reviewing, commenting on, and officially approving pending thesis topics.
 */
@Controller
@RequestMapping("/main")
public class OzController {
    private final TematRepository tematRepository;
    private final PracownikRepository pracownikRepository;
    @Autowired
    private StudentRepository studentRepository;

    public OzController(TematRepository tematRepository, PracownikRepository pracownikRepository) {
        this.tematRepository = tematRepository;
        this.pracownikRepository = pracownikRepository;
    }

    @GetMapping("/all")
    public String listTopics(Model model) {
        model.addAttribute("topics", tematRepository.findByStatus(StatusEnum.zatwierdzony));
        return "oz_main";
    }
    @GetMapping("/approve")
    public String showSubmitForm(Model model) {
        model.addAttribute("topics", tematRepository.findByStatus(StatusEnum.oczekuje_zatwierdzenia));
        return "approve_topic";
    }
    @PostMapping("/submit")
    public String changeStatus(@RequestParam("id") Integer topicId, @RequestParam("newStatus") StatusEnum newStatus, @RequestParam(value = "komentarz", required = false) String komentarz){
        tematRepository.findById(topicId).ifPresent(temat -> {
            temat.setStatus(newStatus);
            if (komentarz != null && !komentarz.isEmpty()) {
                temat.setKomentarz(komentarz);
            }
            tematRepository.save(temat);
        });
        return "redirect:/main/all";
    }
    @GetMapping("/view/{id}")
    public String showView(@PathVariable("id") Integer topicId, Model model) {
        Temat temat = tematRepository.findById(topicId).orElse(null);
        model.addAttribute("topic", temat);
        return "see_more";
    }
}
