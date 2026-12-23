package Project;

class Member extends Person{
    private int memberId;

    Member(int memberId, String name, String phone){
        super(name, phone);     //calling parent constructor    
        this.memberId=memberId;
    }

    void displayMember(){
        System.out.print("Member Id: "+memberId);
        displayPerson();    //parent method
    }

    int getMemberId(){    return memberId;    }
    String getName(){   return name;    }
    String getPhone(){  return phone;   }

    int calculateFine(int days){
        return days*10;
    }
}
