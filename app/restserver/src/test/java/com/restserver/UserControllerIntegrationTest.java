package com.restserver;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.core.User;
import com.core.UserManager;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.json.AppPersistence;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@SpringBootTest(classes = RestserverApplication.class)
@AutoConfigureMockMvc
public class UserControllerIntegrationTest {

  private String endpointURI = "http://localhost:8080/";
  private ObjectMapper objectMapper;

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private UserService userService;

  @BeforeEach
  public void setUp() throws Exception {
    AppPersistence appPersistence = new AppPersistence();
    objectMapper = appPersistence.getObjectMapper();
  }

  @Test
  public void testGetUserByUsername() throws Exception {
    mockMvc.perform(get(endpointURI + "api/users/Test")).andExpect(status().isOk());
  }

  @Test
  public void testCreateUser() throws Exception {
    UserManager userManager = new UserManager();
    User user = new User("example", "Example123!", "Example Exampleson", "example@testing.com",
        userManager.getExerciseDatabase());

    String jsonString = objectMapper.writeValueAsString(user);

    when(userService.createUser(any(User.class))).thenReturn(user);

    mockMvc.perform(post("/api/users").contentType(MediaType.APPLICATION_JSON).content(jsonString))
        .andExpect(status().isCreated()).andExpect(jsonPath("$.username").value("example"))
        .andExpect(jsonPath("$.eMail").value("example@testing.com"));
  }
}
