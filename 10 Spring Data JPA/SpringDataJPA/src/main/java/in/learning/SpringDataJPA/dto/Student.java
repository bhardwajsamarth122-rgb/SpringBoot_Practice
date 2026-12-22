package in.learning.SpringDataJPA.dto;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            length = 255,
            nullable = false
    )
    private String name;

    @Column(
            length = 300,
            unique = true,
            nullable = false
    )
    private String email;

    @Column(
            nullable = true    )
    private int age;

}
