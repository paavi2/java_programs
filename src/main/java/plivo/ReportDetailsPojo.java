package plivo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)

public class ReportDetailsPojo {
    String serviceName;
    String tcName;
    String Status;
    int hours;
}

// Method return - hours, service name, status(fail,pass,skip,aborted),
