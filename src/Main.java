public class Main {
    public static String highest(Student[] students){
        int max = students[0].getAvrGrade(), index = 0;
        for (int i=1; i<students.length; i++){
            if (students[i].getAvrGrade() > max){
                max = students[i].getAvrGrade();
                index = i;
            }
        }
        return students[index].getFirstName();
    }

    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student("first1", "last1", 1, 10, 100);
        students[1] = new Student("first2", "last2", 2, 20, 200);
        students[2] = new Student("first3", "last3", 3, 30, 300);
        students[3] = new Student("first4", "last4", 4, 40, 400);
        students[4] = new Student("first5", "last5", 5, 50, 500);

        System.out.println(highest(students));
    }
}