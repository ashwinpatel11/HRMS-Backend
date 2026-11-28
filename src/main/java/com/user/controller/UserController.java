package com.user.controller;

import com.user.dto.*;
import com.user.entity.PersonalDetail;
import com.user.entity.User;
import com.user.jwt.JwtUtil;
import com.user.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RequestMapping("/user")
@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/addEmp")
    public ResponseEntity<UserResponseDto> addEmp(@Valid @RequestBody UserRequestDto userDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addEmp(userDto,0));
    }

    @PostMapping("/addPersonalDetail")
    public ResponseEntity<String> addPersonalDetail(@Valid @RequestBody PersonalDetailRequestDto personalDetailRequestDto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.addPersonalDetail(personalDetailRequestDto));
    }

    @GetMapping("/getSingleUser/{id}")
    public User getSingleUser(@PathVariable Long id){
        return userService.getSingleUser(id);
    }

    @GetMapping("/getPersonalDetail/{id}")
    public ResponseEntity<PersonalDetailRequestDto> getPersonalDetail(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getPersonalDetail(id));
    }

    @GetMapping("/getAllUsers")
    public List<User> getAllUsers(){
        return userService.getAllUser();
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }

    @GetMapping("/getAllDept")
    public List<String> getAllDept() {
        return userService.getAllDept();
    }

    @GetMapping("/getAllManager")
    public List<User> getAllManager(@RequestParam(required = false,defaultValue = "DEVELOPER") String empType){
        return userService.getAllManager(empType);
    }

    @GetMapping("/getCount")
    public ResponseEntity<DashboardDto> getCount(){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getCount());

    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String> uploadFile(@RequestParam("file") MultipartFile multipartFile) {
        String response = userService.uploadFile(multipartFile);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getLogo")
    public ResponseEntity<String> getLogo() {
        String resource = userService.getLogo();
        return ResponseEntity.status(HttpStatus.OK).body(resource);

    }


}
