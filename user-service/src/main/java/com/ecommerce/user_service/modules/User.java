package com.ecommerce.user_service.modules;

import com.ecommerce.user_service.enums.USER_Role;
import lombok.*;
import org.springframework.data.annotation.Id;

import java.util.List;

@Getter
@Setter
@ToString
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class User {
    @Id
    private String id;
    private List<USER_Role> Role;
    private String firstName;
    private String lastName;
    private String password;
    private String email;
}
