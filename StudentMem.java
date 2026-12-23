package Project;

class StudentMem extends Member{
    StudentMem(int memberId, String name, String phone){
        super(memberId, name, phone);
    }

    @Override
    int calculateFine(int days){
        return days*5;
    }
}
