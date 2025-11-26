package fullstack.jwt.back_end.exception;

import org.springframework.http.HttpStatus;

// 사용자정의 Exception
public class AppException extends RuntimeException {
	
	private final HttpStatus code;
	
	public AppException(String message, HttpStatus code) {
		super(message);
		this.code = code;
	}
	
	public HttpStatus getCode() {
		return code;
	}
}
