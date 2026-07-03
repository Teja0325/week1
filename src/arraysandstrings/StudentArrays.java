package arraysandstrings;

public class StudentArrays {

    public static void main(String[] args) {

        System.out.println("One-Dimensional Array");
        String[] students = {"Teja", "Rahul", "Anjali", "Priya"};

        for(int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        System.out.println("\nTwo-Dimensional Array ");
        String[][] marks = {
                {"Teja", "90", "85", "88"},
                {"Rahul", "75", "80", "78"},
                {"Anjali", "95", "92", "96"}
        };

        System.out.println("Name  Java  SQL  HTML");

        for(int i = 0; i < marks.length; i++) {
            for(int j = 0; j < marks[i].length; j++) {
                System.out.print(marks[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nThree-Dimensional Array ");
        String[][][] college = {
                {
                        {"Teja", "90"},
                        {"Rahul", "80"}
                },
                {
                        {"Anjali", "95"},
                        {"Priya", "85"}
                }
        };

        for(int i = 0; i < college.length; i++) {
            System.out.println("Section " + (i + 1));

            for(int j = 0; j < college[i].length; j++) {
                for(int k = 0; k < college[i][j].length; k++) {
                    System.out.print(college[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        System.out.println("Jagged Array ");

        String[][] clubs = {
                {"Cricket", "Teja", "Rahul"},
                {"Coding", "Anjali"},
                {"Music", "Priya", "Kiran", "Sai"}
        };

        for(int i = 0; i < clubs.length; i++) {
            for(int j = 0; j < clubs[i].length; j++) {
                System.out.print(clubs[i][j] + " ");
            }
            System.out.println();
        }
    }
}