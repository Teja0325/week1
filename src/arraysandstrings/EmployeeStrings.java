package arraysandstrings;

public class EmployeeStrings {

    public static void main(String[] args) {

        System.out.println(" String Literal ");

        String company = "Infosys";
        System.out.println(company);

        System.out.println();

        System.out.println(" String Object ");

        String employee = "Teja";
        System.out.println(employee);

        System.out.println();

        System.out.println("StringBuffer ");

        StringBuffer address = new StringBuffer("Hyderabad");
        address.append(", Telangana");
        address.append(", India");

        System.out.println(address);

        System.out.println();

        System.out.println(" StringBuilder");

        StringBuilder project = new StringBuilder("Employee Portal");
        project.append(" Development");
        project.append(" Project");

        System.out.println(project);

        System.out.println();

        System.out.println("String Methods");

        String role = "Software Developer";

        System.out.println("Length : " + role.length());
        System.out.println("Upper Case : " + role.toUpperCase());
        System.out.println("Lower Case : " + role.toLowerCase());
        System.out.println("Character at Index 3 : " + role.charAt(3));
        System.out.println("Contains 'Developer' : " + role.contains("Developer"));
        System.out.println("Substring : " + role.substring(9));
        System.out.println("Replace : " + role.replace("Developer", "Engineer"));
        System.out.println("Index of 'D' : " + role.indexOf('D'));

        System.out.println();

        System.out.println("Traversing String ");

        for(int i = 0; i < role.length(); i++) {
            System.out.print(role.charAt(i) + " ");
        }
    }
}