import jakarta.persistence.*;

@Entity
public class FinancialAdvisor
{
@Id
@GeneratedValue(Strategy=GenerationType.IDENTITY)
private Long advisorId;
private String advisorName;
private String email;
private String phone;
}
