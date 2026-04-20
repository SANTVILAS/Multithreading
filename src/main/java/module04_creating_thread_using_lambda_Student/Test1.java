package module04_creating_thread_using_lambda_Student;

public class Test1 {

    public static void main(String[] args) {
        Student engineeringStudent = new Student() {
            @Override
            public String getBio(String name) {
                return name+ " Engineering student";
            }
        };

        Student lawStundent = (String name)-> {
            return name+ "law Student ";
        };

        String bio = engineeringStudent.getBio("Ram");
        System.out.println(bio);
    }

}
