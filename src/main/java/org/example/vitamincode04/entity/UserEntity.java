package org.example.vitamincode04.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
    private Integer id;
    private String userName;
    private String email;
    private RoleEntity role;
}
