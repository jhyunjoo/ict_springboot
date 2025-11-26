package fullstack.jwt.back_end.controller;


import java.net.URI;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import fullstack.jwt.back_end.config.UserAuthProvider;
import fullstack.jwt.back_end.dto.CredentialsDTO;
import fullstack.jwt.back_end.dto.SignUpDTO;
import fullstack.jwt.back_end.dto.UserDTO;
import fullstack.jwt.back_end.service.UserService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
public class AuthController {
	
	private static final Logger logger = LoggerFactory.getLogger(AuthController.class);
	private final UserService userService;
	private final UserAuthProvider userAuthProvider;
	
	// http://localhost:8081   -> user / 부트에서 생성한 비밀번호 붙여넣기
	@GetMapping({"", "/"})
	public String index() {
		System.out.println("<<< index >>>");
		
		return "index";   // 주소 아닌 값을 브라우저에 출력
	}
	
	@PostMapping("/login")
	public ResponseEntity<UserDTO> login(@RequestBody CredentialsDTO credentialsDto) {
		System.out.println("<<< AuthController - login() >>>");
		
		UserDTO user = userService.login(credentialsDto);
		
		System.out.println("token : " + userAuthProvider.createToken(user.getId()));
		user.setToken(userAuthProvider.createToken(user.getId()));  // 토큰 생성
		
		return ResponseEntity.ok(user);   // 크롬브라우저 F12 개발자도구 > Headers : 200 OK => 새로 생성한 JWT를 반환
	}
	
	@PostMapping("/register")
	public ResponseEntity<UserDTO> register(@RequestBody SignUpDTO signUpDTO) {
		System.out.println("<<< AuthController - register() >>>");
		
		UserDTO user = userService.register(signUpDTO);  // 리액트에서 넘어온 4개 정보 + 토큰 => insert
		
		System.out.println("token : " + userAuthProvider.createToken(user.getId()));
		user.setToken(userAuthProvider.createToken(user.getId()));  // 토큰 생성
		
		return ResponseEntity.created(URI.create("/users/" + user.getId()))
				.body(user);	// 크롬브라우저 F12 개발자도구 > Headers : 201 OK => Created 반환
	}
			

}
