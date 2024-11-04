package com.restserver;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.core.User;

@SpringBootTest(classes = RestserverApplication.class)
public class UserServiceIntegrationTest {

  @Autowired
  private UserService userService;

  @Test
  public void testFindUserByUsername() {
    User user = userService.getUserByUsername("Test");
    assertNotNull(user);
  }
}
