package org.scopevisio.insurancecalc.infrastructure.persistence.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "postcode_states")
@Getter
@Setter
@NoArgsConstructor
public class PostcodeStateEntity {
    @Id
    private String postcode;

    private String state;

    public PostcodeStateEntity(String postcode, String state) {
        this.postcode = postcode;
        this.state = state;
    }
}
