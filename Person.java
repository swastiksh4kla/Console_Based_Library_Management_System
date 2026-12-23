package Project;

class Person {
    protected String name;
    protected String phone;

    Person(String name, String phone){
        this.name=name;
        this.phone=phone;
    }

    void displayPerson(){
        System.out.println("    |   Name: "+name+"  |   Phone: "+phone);
    }
}
