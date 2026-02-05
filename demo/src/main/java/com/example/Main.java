package com.example;

import com.example.DIP.ElectricPowerSwitcher;
import com.example.DIP.Fan;
import com.example.DIP.LightBulb;
import com.example.ISP.OldPrinter;
import com.example.LSP.LSPList;
import com.example.LSP.NotLSPList;
import com.example.LSP.ReadOnlyLSPList;
import com.example.LSP.WritableNotLSPList;
import com.example.OCP.HtmlSaver;
import com.example.OCP.JsonSaver;
import com.example.OCP.PdfSaver;
import com.example.OCP.ReportGenerator;
import com.example.SRP.EmailService;
import com.example.SRP.EmailValidator;
import com.example.SRP.UserRegistrar;
import com.example.SRP.UserRepository;

public class Main {
    public static void main(String[] args) {
        /* UserRegistrar userRegistrar = new UserRegistrar(); */
        /* EmailService emailService = new EmailService();
        EmailValidator emailValidator = new EmailValidator();
        UserRepository userRepository = new UserRepository();


        UserRegistrar userRegistrar = new UserRegistrar(emailService, emailValidator, userRepository);
        userRegistrar.registerUser("hello", "anything");
        userRegistrar.registerUser("hello@something", "anything"); */

        /* PdfSaver pdfSaver = new PdfSaver();
        HtmlSaver htmlSaver = new HtmlSaver();
        JsonSaver jsonSaver = new JsonSaver();

        ReportGenerator rg = new ReportGenerator(pdfSaver);
        rg.genrateReport();

        rg = new ReportGenerator(htmlSaver);
        rg.genrateReport();

        rg = new ReportGenerator(jsonSaver);
        rg.genrateReport(); */

        
        /* try {
            LSPList lsp = new LSPList(200, true,10);
            System.out.println(lsp.fetch(0));
            System.out.println(lsp.add());
            

            ReadOnlyLSPList RLsp = new ReadOnlyLSPList(200, true , 10);
            System.out.println(RLsp.fetch(0));
            System.out.println(RLsp.add());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } */

        /* try {
            NotLSPList Notlsp = new NotLSPList(200, true,10);
            System.out.println(Notlsp.fetch(0));
            

            WritableNotLSPList WNotLsp = new WritableNotLSPList(200, true , 10);
            System.out.println(WNotLsp.fetch(0));
            System.out.println(WNotLsp.add());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        } */

        /* OldPrinter op = new OldPrinter();

        op.print(); */

        /* ElectricPowerSwitcher eps = new ElectricPowerSwitcher();
        eps.press(); */

        Fan fan = new Fan();
        ElectricPowerSwitcher eps = new ElectricPowerSwitcher(fan);
        eps.press();


        LightBulb bulb = new LightBulb();
        eps = new ElectricPowerSwitcher(bulb);
        eps.press();
        
    }
}