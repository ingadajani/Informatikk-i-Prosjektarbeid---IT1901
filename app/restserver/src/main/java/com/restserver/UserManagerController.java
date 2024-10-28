package com.restserver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.core.UserManager;

@RestController
@RequestMapping("/usermanager")
public class UserManagerController {

  @Autowired
  UserService userService;

  @GetMapping
  public ResponseEntity<UserManager> getUserManager() {
    UserManager userManager = userService.getUserManager();
    return new ResponseEntity<>(userManager, HttpStatus.OK);
  }

  @PutMapping
  public ResponseEntity<UserManager> setUserManager(@RequestBody UserManager userManager) {
    userService.setUserManager(userManager);
    return new ResponseEntity<>(userManager, HttpStatus.OK);
  }
}
