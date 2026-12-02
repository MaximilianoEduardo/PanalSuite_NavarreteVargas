package com.panalsuite.users.controller;
import com.panalsuite.users.dto.*;
import com.panalsuite.users.service.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.security.Principal;
import java.util.List;
@RestController @RequestMapping("/api") public class UserController {
 private final AccountService service; public UserController(AccountService service){this.service=service;}
 @PostMapping("/auth/login") public UserResponse login(Principal p){return service.current(p.getName());}
 @GetMapping("/users") public List<UserResponse> list(){return service.list();}
 @GetMapping("/users/{id}") public UserResponse get(@PathVariable long id){return service.get(id);}
 @PostMapping("/users") @ResponseStatus(HttpStatus.CREATED) public UserResponse create(@Valid @RequestBody UserRequest r){return service.create(r);}
 @PutMapping("/users/{id}") public UserResponse update(@PathVariable long id,@Valid @RequestBody UserRequest r,Principal p){return service.update(id,r,p.getName());}
 @DeleteMapping("/users/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable long id,Principal p){service.delete(id,p.getName());}
}