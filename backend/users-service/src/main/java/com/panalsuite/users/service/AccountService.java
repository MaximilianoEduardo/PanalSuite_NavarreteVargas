package com.panalsuite.users.service;
import com.panalsuite.users.entity.*;
import com.panalsuite.users.dto.*;
import com.panalsuite.users.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.util.List;
import java.nio.charset.StandardCharsets;
@Service public class AccountService {
 private final AccountRepository repo; private final PasswordEncoder encoder;
 public AccountService(AccountRepository repo,PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
 private Account find(long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuario no encontrado"));}
 public UserResponse get(long id){return UserResponse.from(find(id));}
 public List<UserResponse> list(){return repo.findAll().stream().map(UserResponse::from).toList();}
 private void assign(Account a,UserRequest r){
 if(r.password().getBytes(StandardCharsets.UTF_8).length>72) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Contraseña demasiado larga");
 repo.findByUsername(r.username()).filter(other->!other.id.equals(a.id)).ifPresent(other->{throw new ResponseStatusException(HttpStatus.CONFLICT,"Usuario existente");});
 a.username=r.username();a.passwordHash=encoder.encode(r.password());a.role=r.role();}
 @Transactional public UserResponse create(UserRequest r){Account a=new Account();assign(a,r);return UserResponse.from(repo.saveAndFlush(a));}
 @Transactional public UserResponse update(long id,UserRequest r,String actor){Account a=find(id);if(a.username.equals(actor)&&r.role()!=Role.ADMINISTRADOR) throw new ResponseStatusException(HttpStatus.CONFLICT,"No puedes quitar tu propio rol administrador");assign(a,r);return UserResponse.from(repo.saveAndFlush(a));}
 @Transactional public void delete(long id,String actor){Account a=find(id);if(a.username.equals(actor)) throw new ResponseStatusException(HttpStatus.CONFLICT,"No puedes eliminar tu propia cuenta");repo.delete(a);}
 public UserResponse current(String username){return UserResponse.from(repo.findByUsername(username).orElseThrow());}
}