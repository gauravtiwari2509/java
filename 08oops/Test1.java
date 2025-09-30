 class Animal{
    String name;
    int lifespan;
    void drinkWater(){
        System.out.println("drinking water");
    }
    void sayMyName(){
        System.out.println(this.name);
    }
    void lifespan(){
        System.out.println(this.lifespan);
    }
}
 class Cat extends Animal{
    void speak(){
        System.out.println("meow meow..");
    }
} 
public class Test1{
    public static void main(String args[]){
        Cat cat1=new Cat();
        cat1.name="appy";
        cat1.speak();
        cat1.sayMyName();
        cat1.lifespan();
    }
}