public class Main {
    EmailBuilder builder=new EmailBuilder();
    Email email=builder.setTo("adbc@gmail.com")
    .setSubject("Leave mail")
    .setBody("I am not feeling well and Im not attending").build();
    System.out.println(email);
    
}
