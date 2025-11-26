package fullstack.jwt.back_end.service;

import java.nio.CharBuffer;  // 주의
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import fullstack.jwt.back_end.dto.CredentialsDTO;
import fullstack.jwt.back_end.dto.SignUpDTO;
import fullstack.jwt.back_end.dto.UserDTO;
import fullstack.jwt.back_end.exception.AppException;
import fullstack.jwt.back_end.mappers.UserMapper;
import fullstack.jwt.back_end.repository.UserRepository;
import lombok.RequiredArgsConstructor;

// 2-2-0.

@RequiredArgsConstructor
@Service
public class UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;
	private final PasswordEncoder passwordEncoder;
	
	
	public UserDTO findById(String id) {
		System.out.println("<<< UserService - findById() >>>");
		
		return userRepository.findById(id)
				.orElseThrow(() -> new AppException("Unkown user", HttpStatus.NOT_FOUND));  // AppException은 사용자 정의 Exception
		
		//return userMapper.toUserDTO(user);
	}
	
	// login
	public UserDTO login(CredentialsDTO credentialsDTO) {
		System.out.println("<<< UserService - login() >>>");
		
		UserDTO user = userRepository.findById(credentialsDTO.getId())  // 로그인 select
				.orElseThrow(() -> new AppException("UnKnown user", HttpStatus.NOT_FOUND));
		
		// PasswordEncoder 클래스의 matches() => 회원가입시의 비밀번호 == 로그인시의 비밀번호
		// import java.nio.CharBuffer;  // 주의
		if(passwordEncoder.matches(CharBuffer.wrap(credentialsDTO.getPassword()), user.getPassword())) { // 이전 비밀번호, 이후 비밀번호
			return user;
		}
		
		throw new AppException("Invalid password", HttpStatus.BAD_REQUEST);
	}
	
	// register - SignUpDTO 사용
	public UserDTO register(SignUpDTO userDTO) {
		System.out.println("<<< UserService - register() >>>");
		System.out.println("FirstName : " + userDTO.getFirst_name());
		System.out.println("LastName : " + userDTO.getLast_name());
		System.out.println("Id : " + userDTO.getId());
		System.out.println("Password : " + userDTO.getPassword());
		System.out.println("Token : " + userDTO.getToken());
		
		// Optional : import java.util.Optional;
		Optional<UserDTO> optionalUser = userRepository.findById(userDTO.getId());
		
		if(optionalUser.isPresent()) {
			throw new AppException("Login already exists!!", HttpStatus.BAD_REQUEST);
		}
		
		UserDTO user = new UserDTO();
		user.setId(userDTO.getId());
		user.setFirst_name(userDTO.getFirst_name());
		user.setLast_name(userDTO.getLast_name());
		user.setToken(userDTO.getToken());
		
		// encode() : passwordEncoder를 사용하여 암호를 일반텍스트로 저장하지 않고 해시한다. 즉 비밀번호를 암호화
		user.setPassword(passwordEncoder.encode(CharBuffer.wrap(userDTO.getPassword())));
		
		UserDTO saveUser = userRepository.save(user);
		
		return saveUser;
	}

}






