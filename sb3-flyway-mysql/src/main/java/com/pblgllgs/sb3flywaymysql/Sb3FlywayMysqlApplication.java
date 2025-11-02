package com.pblgllgs.sb3flywaymysql;

import com.pblgllgs.sb3flywaymysql.entity.User;
import com.pblgllgs.sb3flywaymysql.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SpringBootApplication
@RestController
@RequiredArgsConstructor
public class Sb3FlywayMysqlApplication {

    private final UserRepository userRepository;

    public static void main(String[] args) {
        SpringApplication.run(Sb3FlywayMysqlApplication.class, args);
    }

    @GetMapping("/find-all")
    public ResponseEntity<List<User>> findAll(){
        return ResponseEntity.ok(this.userRepository.findAll());
    }

}
