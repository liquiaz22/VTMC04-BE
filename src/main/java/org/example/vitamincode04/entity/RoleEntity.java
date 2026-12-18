package org.example.vitamincode04.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleEntity extends CommonEntity {
    private Long id;
    private String roleName;
    private String description;
}
