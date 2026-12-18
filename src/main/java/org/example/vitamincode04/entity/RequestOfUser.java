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
    private Long id;
    private String username;
    private String email;
    private String question;
    private Long userProfileId;

    public RequestOfUser(String username, String email, String question) {
        this.username = username;
        this.email = email;
        this.question = question;
    }
}
