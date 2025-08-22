package demo.securitydemo;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class SecuritydemoApplicationTests {
    @Autowired
    private MockMvc mockMvc;


    private String getAccessToken() throws Exception {
        String username = "testUser";
        String password = "secureUserPass123";
        String loginRequest = "{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}";

        MvcResult result = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginRequest))
                .andExpect(status().isOk())
                .andReturn();
        String responseBody = result.getResponse().getContentAsString();
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(responseBody);
        return jsonNode.get("authToken").asText();
    }


    @Test
    void shouldAllowUserToGetAllTutorials() throws Exception {
        String accessToken = getAccessToken();

        mockMvc.perform(get("/tutorials")
                .header("Authorization", "Bearer" + accessToken))
                .andExpect(status().isOk());

    }

    @Test
    void shouldDenyUserAccessToDeleteTutorial() throws Exception {
        String userAccessToken = getAccessToken();
        mockMvc.perform(delete("/tutorials/{title}", "testTutorial2")
                .header("Authorization", "Bearer" + userAccessToken))
                .andExpect(status().isUnauthorized());

    }

    @Test
    void shouldAllowModeratorToDeleteTutorial() throws Exception {
        String moderatorAccessToken = getAccessToken();

        mockMvc.perform(delete("/tutorials/{title}", "testTutorial2")
                .header("Authorization", "Bearer" + moderatorAccessToken))
                .andExpect(status().isOk());
    }

    @Test
    void shouldDenyUnauthenticatedAccessToProtectedEndpoint() throws Exception {
        mockMvc.perform(get("/tutorials"))
                .andExpect(status().isUnauthorized());
    }
}
