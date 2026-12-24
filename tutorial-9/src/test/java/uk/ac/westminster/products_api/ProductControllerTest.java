package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductService service;

    @Test
    void shouldReturn404WhenProductMissing() throws Exception {
        when(service.findById(99L)).thenThrow(new ProductNotFoundException(99L));

        mockMvc.perform(get("/products/99")).andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn201WhenProductAdded() throws Exception {
        mockMvc.perform(post("/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Notes\",\"price\":4.99,\"downloadUrl\":\"/dl/2\",\"fileSizeMB\":1.1}"))
                .andExpect(status().isCreated());
    }

    @Test
    void shouldReturn204WhenProductDeleted() throws Exception {
        mockMvc.perform(delete("/products/1")).andExpect(status().isNoContent());
    }
}
