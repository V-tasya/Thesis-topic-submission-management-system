package com.example.demo.unit;

import com.example.demo.controllers.PromotorTematController;
import com.example.demo.models.StatusEnum;
import com.example.demo.models.Temat;
import com.example.demo.repositories.TematRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UnitTest {
    @Mock
    private TematRepository testRepository;
    @InjectMocks
    private PromotorTematController testController;

    @Test
    void testApproveTopic(){
        Temat testTemat = new Temat();
        testTemat.setStatus(StatusEnum.zarejestrowany);
        testTemat.setId(1);
        when(testRepository.findById(testTemat.getId())).thenReturn(Optional.of(testTemat));
        String expected_result = testController.approveTopic(testTemat.getId());
        assertEquals("redirect:/topics/all", expected_result);
        assertEquals(StatusEnum.oczekuje_zatwierdzenia, testTemat.getStatus());
        verify(testRepository).save(testTemat);
    }

    @Test
    void testRejectTopicWithComment() {
        Temat testTemat = new Temat();
        testTemat.setId(1);
        testTemat.setStatus(StatusEnum.zarejestrowany);
        String comment = "Недостаточно литературы";

        when(testRepository.findById(testTemat.getId())).thenReturn(Optional.of(testTemat));

        String result = testController.rejectTopic(testTemat.getId(), comment);

        assertEquals("redirect:/topics/all", result);
        assertEquals(StatusEnum.odrzucony_promotorem, testTemat.getStatus());
        assertEquals(comment, testTemat.getKomentarz());

        verify(testRepository).save(testTemat);
    }

    @Test
    void testRejectTopicWithoutComment() {
        Temat testTemat = new Temat();
        testTemat.setId(2);
        when(testRepository.findById(testTemat.getId())).thenReturn(Optional.of(testTemat));

        testController.rejectTopic(testTemat.getId(), null);

        assertEquals(StatusEnum.odrzucony_promotorem, testTemat.getStatus());
        assertNull(testTemat.getKomentarz());
        verify(testRepository).save(testTemat);
    }

    @Test
    void testSignatureTopic(){
        Temat testTemat = new Temat();
        testTemat.setStatus(StatusEnum.zatwierdzony);
        testTemat.setId(1);
        when(testRepository.findById(testTemat.getId())).thenReturn(Optional.of(testTemat));

        String expected_result = testController.signatureTopic(testTemat.getId(), StatusEnum.podpisany);

        assertEquals("redirect:/topics/all", expected_result);
        assertEquals(StatusEnum.podpisany, testTemat.getStatus());
        verify(testRepository).save(testTemat);
    }
}