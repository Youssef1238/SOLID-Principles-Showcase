package com.example.OCP;

public class ReportGenerator {
    private ReportSaver reportSaver;
    
    public ReportGenerator(ReportSaver reportSaver){
        this.reportSaver = reportSaver;
    }

    public void genrateReport(){
        /* if(reportType.equals("PDF")){
            System.out.println("Generating PDF report ...");
        }else if (reportType.equals("HTML")){
            System.out.println("Generating HTML report ...");
        } */
       this.reportSaver.save();
    }
}
