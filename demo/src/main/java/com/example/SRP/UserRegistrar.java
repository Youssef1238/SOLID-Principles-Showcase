package com.example.SRP;


// Not so Illustrative ,but suppose its bloated 

public class UserRegistrar {

    private UserRepository userRepository;
    private EmailService emailService;
    private EmailValidator emailValidator;

    public UserRegistrar(EmailService emailService , EmailValidator emailValidator , UserRepository userRepository){
        this.emailService = emailService;
        this.emailValidator = emailValidator;
        this.userRepository = userRepository;
    }

    public void registerUser(String email, String password){
        /* if(!email.contains("@")){
            System.out.println("this ["+email+"] is not a valid email");
            return;
        }
        System.out.println("saving user ["+email+"] to Database");
        System.out.println("sending welcome to email ["+email+"] "); */

        if(this.emailValidator.isValid(email)){
            this.userRepository.save(email, password);
            this.emailService.sendWelcomeEmail(email);

        }else{
            System.out.println("this ["+email+"] is not a valid email");
            return;
        }

    }
}
