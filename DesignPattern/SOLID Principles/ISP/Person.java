package Inter;

public class Person implements Eat,Sleep,Work {

@Override
public void eat(){
    System.out.println("Person is Eating");
}

@Override
public void sleep(){
    System.out.println("Person is Sleeping");
}
@Override
public void work(){
        System.out.println("Person is Working");
    }

    
}
