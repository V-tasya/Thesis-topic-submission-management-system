package com.example.demo.system;

import org.springframework.security.test.context.support.WithMockUser;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import com.example.demo.models.StatusEnum;
import com.example.demo.models.Temat;
import com.example.demo.repositories.StudentRepository;
import com.example.demo.repositories.TematRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(locations = "classpath:application.properties")
public class SystemTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private TematRepository tematRepository;
    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setup() {
        Temat temat1 = new Temat();
        temat1.setTytul("Test Topic");
        temat1.setOpis("Test Description");
        temat1.setStatus(StatusEnum.oczekuje_zatwierdzenia);
        tematRepository.save(temat1);
        Temat temat2 = new Temat();
        temat2.setTytul("Test Topic2");
        temat2.setOpis("Test Description2");
        temat2.setStatus(StatusEnum.zarejestrowany);
        tematRepository.save(temat2);
    }

    @Test
    @WithMockUser(username = "student.example@pwr.edu.pl", roles = {"STUDENT"})
    void testStudentSubmitTopic() throws Exception{

        mockMvc.perform(post("/student/submit").with(csrf())
                        .param("topic", "My Topic Title")
                        .param("description", "This is a description"))
                .andExpect(status().isOk())
                .andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.view().name("student_confirmation"));
    }

    @Test
    @WithMockUser(username = "oz.example@pwr.edu.pl", roles = {"OZ"})
    void testOzApproveTopic() throws Exception{
        mockMvc.perform(post("/main/submit")
                        .with(csrf())
                        .param("id", "1")
                        .param("newStatus", "zatwierdzony"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/main/all"));
    }
}