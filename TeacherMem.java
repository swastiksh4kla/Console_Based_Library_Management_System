package Project;

class TeacherMem extends Member{
    TeacherMem(int memberId, String name, String phone){
        super(memberId, name, phone);
    }

    @Override
    int calculateFine(int days){
        return days*2;
    }
}
