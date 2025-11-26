package fullstack.jwt.back_end.config;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;  // 주의
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import lombok.RequiredArgsConstructor;

// 2-2-2.
// 모든 엔드포인트를 구성하기 위해 보안구성

@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter { // 요청당 한번만 사용되기를 원하므로 OncePerRequestFilter 사용
	
	private final UserAuthProvider userAuthProvider;  // 2-2-1.

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		System.out.println("<<< JwtAuthFilter - doFilterInternal() >>>");
		
		String header = request.getHeader(HttpHeaders.AUTHORIZATION);
		
		// 리액트
		// const token = localStorage.getItem('auth_token');
		// const headers = token ? {Authorization: 'Bearer ${token}'} : {};
		    
		if(header != null) { // 길이가 정확하고 Bearer 토큰이어야 한다.
			String[] elements = header.split(" ");
			
			if(elements.length == 2 && "Bearer".equals(elements[0])) {
				try {
					// 자격증명(JWT)이 유효하면 보안 컨텍스트에 인증빈을 추가한다. 검증통과
					SecurityContextHolder.getContext().setAuthentication(userAuthProvider.validationToken(elements[1]));
				} catch(RuntimeException e) {
					SecurityContextHolder.clearContext();
					throw e;
				}
			}
		}
		
		filterChain.doFilter(request, response);   // 필터끝에서 doFilter() 메서드 호출
		
	} 

}
