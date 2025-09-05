package interview.telusdigital;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
public class ResponsePojo {

    String name;
    String job;
    Integer id;
    String createdAt;

}
