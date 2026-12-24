import java.util.Scanner;

public class AccessRightsChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final int VIEW = 1;    // 001 in binary
        final int EDIT = 2;    // 010 in binary
        final int DELETE = 4;  // 100 in binary

        System.out.print("Enter permission code: ");
        int code = sc.nextInt();

        String canView = ((code & VIEW) != 0) ? "Yes" : "No";
        String canEdit = ((code & EDIT) != 0) ? "Yes" : "No";
        String canDelete = ((code & DELETE) != 0) ? "Yes" : "No";

        System.out.println("Code " + code + " -> View: " + canView + " | Edit: " + canEdit + " | Delete: " + canDelete);

        sc.close();
    }
}