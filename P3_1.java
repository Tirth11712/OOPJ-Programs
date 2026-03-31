class University{
    static int totalStudents;
    static String universityName;
    static{
        universityName = "ABC University";
        System.out.println("Static block executed");
    }
    {
        System.out.println("Instance block executed");
    }
    University(){
        totalStudents++;
        System.out.println("Student object created");
    }
    static int getTotalStudents(){
        return totalStudents;
    }
}
class P3_1{
    public static void main(String[] args){
        University s1 = new University();
        University s2 = new University();
        University s3 = new University();
        System.out.println("University Name: " + University.universityName);
        System.out.println("Total Students: " + University.getTotalStudents());
    }
}

