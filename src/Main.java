public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                total += arr[i].getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {

        Student s1 = new Student("Dilyara Didarkyzy", "260101", "Software Engineering");
        Student s2 = new Student("Milana Gumerova", "260102", "Computer Science");
        Student s3 = new Student("Jungkook Jeon", "260103", "Cybersecurity");
        Student s4 = new Student("Taehung Kim", "260104", "Big Data Analysis");
        Student s5 = new Student("Yoongi Min", "260105", "Media Technologies");

        s1.updateGPA(3.9);
        s1.addCredits(32);

        s2.updateGPA(3.2);
        s2.addCredits(28);

        s3.updateGPA(3.75);
        s3.addCredits(35);

        s4.updateGPA(2.8);
        s4.addCredits(24);

        s5.updateGPA(3.6);
        s5.addCredits(30);

        System.out.println("=== Student List ===");
        Student[] studentArray = {s1, s2, s3, s4, s5};
        for (int i = 0; i < studentArray.length; i++) {
            System.out.println(studentArray[i]);
        }

        System.out.println("\n=== Course Summary ===");
        Course oopCourse = new Course("Object-Oriented Programming", "Aidana Aidynkyzy", 5);
        oopCourse.addStudent(s1, 0);
        oopCourse.addStudent(s2, 1);
        oopCourse.addStudent(s3, 2);
        oopCourse.addStudent(s4, 3);
        oopCourse.addStudent(s5, 4);

        System.out.println(oopCourse);
        System.out.printf("Course Average GPA: %.2f\n", oopCourse.courseAverageGPA());
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== Array Processing Results ===");
        System.out.println("Top GPA Student: " + getTopStudent(studentArray));
        System.out.println("Total Honors Students: " + countHonors(studentArray));
        System.out.println("Total Earned Credits: " + totalCredits(studentArray));
    }
}
