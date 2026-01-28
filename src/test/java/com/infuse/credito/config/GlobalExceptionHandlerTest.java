package com.infuse.credito.config;

import com.infuse.credito.config.logging.messaging.kafka.KafkaLogPublisher;
import com.infuse.credito.exception.CreditoNotFoundException;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.constraints.Min;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GlobalExceptionHandlerTest.FakeController.class)
@Import({GlobalExceptionHandler.class, GlobalExceptionHandlerTest.FakeController.class})
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private KafkaLogPublisher kafkaLogPublisher;


    @RestController
    @RequestMapping("/test")
    @Validated
    public static class FakeController {

        @GetMapping("/credito-not-found")
        public String creditoNotFound() {
            throw new CreditoNotFoundException("Crédito não encontrado");
        }

        @GetMapping("/method-validation")
        public String methodValidation(@RequestParam @Min(value = 10, message = "valor mínimo é 10") int value) {
            return "ok";
        }

        @GetMapping("/constraint-violation")
        public String constraintViolation() {
            throw new ConstraintViolationException("violations", Set.of());
        }

        @GetMapping("/generic")
        public String generic() {
            throw new RuntimeException("boom");
        }
    }

    @Test
    void creditoNotFound_shouldReturn404() throws Exception {
        mockMvc.perform(get("/test/credito-not-found"))
               .andExpect(status().isNotFound())
               .andExpect(jsonPath("$.status").value(404))
               .andExpect(jsonPath("$.error").value("Not Found"))
               .andExpect(jsonPath("$.message", containsString("Crédito não encontrado")));
    }

    @Test
    void methodValidation_shouldReturn400() throws Exception {
        mockMvc.perform(get("/test/method-validation").param("value", "1"))
               .andExpect(status().isBadRequest())
               .andExpect(jsonPath("$.status").value(400))
               .andExpect(jsonPath("$.error").value("Bad Request"));
    }

    @Test
    void constraintViolation_shouldReturn400() throws Exception {
        mockMvc.perform(get("/test/constraint-violation"))
               .andExpect(status().isBadRequest())
               .andExpect(jsonPath("$.status").value(400))
               .andExpect(jsonPath("$.error").value("Bad Request"));
    }

    @Test
    void generic_shouldReturn500() throws Exception {
        mockMvc.perform(get("/test/generic"))
               .andExpect(status().isInternalServerError())
               .andExpect(jsonPath("$.status").value(500))
               .andExpect(jsonPath("$.error").value("Internal Server Error"));
    }
}
