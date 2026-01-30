package com.example.demo.controllers;

import com.example.demo.models.Klasa;
import com.example.demo.models.Temat;
import com.example.demo.repositories.KlasaRepository;
import com.example.demo.repositories.TematRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
/**
 * Controller for the Vice-Dean responsible for managing student groups
 * and assigning approved thesis topics to specific classes.
 */
@Controller
@RequestMapping("/prodziekan")
public class ProdziekanController {
    private final KlasaRepository klasaRepository;
    private final TematRepository tematRepository;

    public ProdziekanController(KlasaRepository klasaRepository, TematRepository tematRepository) {
        this.klasaRepository = klasaRepository;
        this.tematRepository = tematRepository;
    }


    @GetMapping("/main")
    public String mainPage() {
        return "prowadzacy_main";
    }


    @GetMapping("/grupy")
    public String listGrupy(Model model) {
        model.addAttribute("grupy", klasaRepository.findAll());
        return "prowadzacy_grupy";
    }


    @GetMapping("/grupy/{id}/zpi")
    public String showZpiForGrupa(@PathVariable Integer id, Model model) {
        Optional<Klasa> klasa = klasaRepository.findById(id);
        if (klasa.isPresent()) {
            model.addAttribute("grupa", klasa.get());
            model.addAttribute("tematy", tematRepository.findAll());
            return "prowadzacy_zpi";
        }
        return "redirect:/prodziekan/grupy";
    }


    @PostMapping("/grupy/{grupaId}/przypisz/{tematId}")
    public String przypisz(@PathVariable Integer grupaId, @PathVariable Integer tematId, Model model) {
        Optional<Klasa> klasa = klasaRepository.findById(grupaId);
        Optional<Temat> temat = tematRepository.findById(tematId);

        if (klasa.isPresent() && temat.isPresent()) {
            Temat t = temat.get();
            t.setKlasa(klasa.get());
            tematRepository.save(t);

            model.addAttribute("grupa", klasa.get());
            model.addAttribute("temat", t);
            model.addAttribute("data", LocalDate.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
            return "prowadzacy_przypisanie_confirm";
        }
        return "redirect:/prodziekan/grupy";
    }


    @GetMapping("/grupy/create")
    public String showCreateForm() {
        return "prowadzacy_create_grupa";
    }


    @PostMapping("/grupy/create")
    public String createGrupa(@RequestParam("numerGrupy") Integer numerGrupy,
                              @RequestParam("liczbaStudentow") Integer liczbaStudentow,
                              Model model) {
        Klasa klasa = new Klasa();
        klasa.setNumerGrupy(numerGrupy);
        klasa.setLiczbaStudentow(liczbaStudentow);
        klasaRepository.save(klasa);

        model.addAttribute("grupa", klasa);
        return "prowadzacy_create_confirm";
    }


    @GetMapping("/grupy/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model) {
        Optional<Klasa> klasa = klasaRepository.findById(id);
        if (klasa.isPresent()) {
            model.addAttribute("grupa", klasa.get());
            return "prowadzacy_edit_grupa";
        }
        return "redirect:/prodziekan/grupy";
    }


    @PostMapping("/grupy/{id}/edit")
    public String editGrupa(@PathVariable Integer id,
                            @RequestParam("numerGrupy") Integer numerGrupy,
                            @RequestParam("liczbaStudentow") Integer liczbaStudentow,
                            Model model) {
        Optional<Klasa> klasaOpt = klasaRepository.findById(id);
        if (klasaOpt.isPresent()) {
            Klasa klasa = klasaOpt.get();
            klasa.setNumerGrupy(numerGrupy);
            klasa.setLiczbaStudentow(liczbaStudentow);
            klasaRepository.save(klasa);

            model.addAttribute("grupa", klasa);
            return "prowadzacy_edit_confirm";
        }
        return "redirect:/prodziekan/grupy";
    }
}

