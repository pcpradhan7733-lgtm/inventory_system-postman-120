
package studentapp.model; 
import jakarta.persistence.*; 
import lombok.*; 
@Entity 
@Data 
@NoArgsConstructor 
@AllArgsConstructor 
public class Product { 
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY) 
private Integer id; 
private String productname; 
private Integer quantity; 
} 
