package org.example.vitamincode04.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RequestOfUser {
    private long id;
    private String username;
    private String email;
    private String question;
}
