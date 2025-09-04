package plivo;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder(toBuilder = true)

public class ReportsPojo {

    String name;
    int executionTime;
    String status;

}
