public class PassByValueExample {

    public static void main(String[] args) {
        int x = 10;
        modifyPrimitive(x);
        System.out.println("After modifyPrimitive, x = " + x); // Output: 10

        Person p = new Person("Alice");
        modifyObject(p);
        System.out.println("After modifyObject, name = " + p.name); // Output: Bob

        changeReference(p);
        System.out.println("After changeReference, name = " + p.name); // Output: Bob
    }

    public static void modifyPrimitive(int number) {
        number = 20;
    }

    public static void modifyObject(Person person) {
        person.name = "Bob";
    }

    public static void changeReference(Person person) {
        person = new Person("Charlie");
    }

    static class Person {
        String name;
        Person(String name) {
            this.name = name;
        }
    }
}
