package exceptions;

class FinalMethod{
    //  final class FinalMethod{ once its final can not be override
    static final int age;
    final String name;

    public FinalMethod() {
        name="Santosh";
    }
    static
    {
        age=45;
    }

    //when we declare final method it's cannot be implements in child class
    final void display() {
        System.out.println("welcome here");

    }
}

class CopyMethod extends FinalMethod
{

}
public class FinalKeyword {
    static void main(String[] args) {

        System.out.println(FinalMethod.age);
        FinalMethod d=new FinalMethod();
        System.out.println(d.name);

        final String city="Pune";
        //city="Nanded"; once declared final can't modify it
        System.out.println(city);

		/*
		class declared as  final class FinalMethod it's not inherited in child class
		Once a final variable is declared then must be assigned a value , you cannot modify it.
		Final methods cannot be Overrided or cannot be replaced.
		final classes cannot be Inherited or cannot be extented.
		Note: when we call construtor of parent class then super() must be a first in child class constructor
		*/
    }
}
