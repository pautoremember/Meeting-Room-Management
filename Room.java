package project.portfolio.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
/*@Entity

public class Room {

//Atributos
@Nonnull
@Id //Le dice que el ID de la BBDD es el que la variable id
@GeneratedValue (strategy = GenerationType.AUTO) //Se generan automáticamente ids diferentes
String id;
Date finalDate;
Date starDate;


}*/
@Entity
@Table(name = "rooms") // Explícito siempre es mejor que implícito
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id; // Long es el tipo estándar para IDs numéricos autogenerados

    @Column(nullable = false)
    private String name; // "Sala de juntas A", "Sala Madrid"...

    private int capacity; // cuántas personas caben

    // Aquí irá la relación con Booking cuando la crees
}