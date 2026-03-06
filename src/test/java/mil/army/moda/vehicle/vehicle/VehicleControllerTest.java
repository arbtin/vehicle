package mil.army.moda.vehicle.vehicle;

import mil.army.moda.vehicle.operator.Operator;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(VehicleController.class)
class VehicleControllerTest {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    VehicleService vehicleService;

    @Captor
    ArgumentCaptor<Vehicle> captor = ArgumentCaptor.forClass(Vehicle.class);

    @Test
    void shouldSaveVehicle() throws Exception {
        // Arrange
        Operator bob = new Operator("Bob");
        //bob.setId(1L);
        Vehicle biplane = new Vehicle("Biplane", "Spad-13", 1918, 6500, bob);
        //biplane.setId(1L);
        when(vehicleService.saveVehicle(any(Vehicle.class))).thenReturn(biplane);
        // Act
        mockMvc.perform(post("/api/vehicle")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(biplane)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.make").value("Biplane"))
                .andExpect(jsonPath("$.model").value("Spad-13"))
                .andExpect(jsonPath("$.operator.name").value("Bob"))
                .andDo(print()
                );

        verify(vehicleService, only()).saveVehicle(captor.capture());
        assertThat(captor.getValue()).usingRecursiveComparison().isEqualTo(biplane);

//        verify(vehicleService, times(1)).saveVehicle(any(Vehicle.class));

    }
}