package org.example.vitamincode04.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity extends CommonEntity {
    private Long id;
    private String userName;
    private String email;
    private RoleEntity role;
}
