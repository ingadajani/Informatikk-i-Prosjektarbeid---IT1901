package com.restserver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.core.User;
import com.core.UserManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;

@SpringBootTest(classes = RestserverApplication.class)
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class UserControllerIntegrationTest {

    //private String endpointURI = "http://localhost:8080/";
    private ObjectMapper objectMapper;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;

    @BeforeEach
    public void setUp() {
        AppPersistence appPersistence = new AppPersistence();
        objectMapper = appPersistence.getObjectMapper();
        userService.getUserManager().removeUser("TesterTest");

        UserManager userManager = new UserManager();
        User testUser = new User("TesterTest", "Password123!", "Tester User", "tester@example.com",
                userManager.getExerciseDatabase());

        userService.createUser(testUser);
    }

    @Test
    public void testGetUserByUsername() throws Exception {
        mockMvc.perform(get("/api/users/TesterTest")).andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.username").value("TesterTest"));
    }

    @Test
    public void testCreateUser() throws Exception {
        UserManager userManager = new UserManager();
        User userTest = new User("exampleTest", "Example123!", "Example Exampleson", "example@testing.com",
                userManager.getExerciseDatabase());

        String jsonString = objectMapper.writeValueAsString(userTest);

        mockMvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonString))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.username").value("exampleTest"))
                .andExpect(jsonPath("$.eMail").value("example@testing.com"));
    }
}
