package fullstack.jwt.back_end.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// 조회 DTO

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@Entity
@Table(name="react_login_tbl")
public class UserDTO {
	
	@Id
	@Column(name="id")
	private String id;
	private String password;
	
	// @Column("first_name")   // 별칭
	private String first_name;
	private String last_name;
	private String token;
}
