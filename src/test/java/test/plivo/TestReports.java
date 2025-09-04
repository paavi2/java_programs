package test.plivo;

import plivo.ReportDetailsPojo;
import plivo.ReportsPojo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class TestReports {


    Map<String, ReportsPojo> data = new HashMap<>();

    public void getData(){
        ReportsPojo lbcReport = ReportsPojo.builder()
                .executionTime(1)
                .name("tc1")
                .status("succes")
                .build();
        data.put("lbc",lbcReport);

        ReportsPojo andromedaReport = ReportsPojo.builder()
                .executionTime(1)
                .name("tc2")
                .status("fail")
                .build();
        data.put("andromeda",andromedaReport);
    }

    public ReportDetailsPojo search(int hours, String tcsName, String status){
        for(String service: data.keySet()){
            ReportsPojo report = data.get(service);
            if(report.getName().equalsIgnoreCase(tcsName)  )
            if(report.getName().equals(tcsName)){ //
                return ReportDetailsPojo.builder()
                        .tcName(tcsName)
                        .serviceName(service)
                        .Status("Pass").build();
            }
        }
        return null;
    }
}
