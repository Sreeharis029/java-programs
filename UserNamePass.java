import java.util.Scanner;


class UsernameException extends Exception {
    UsernameException(String msg) {
        System.out.println(msg);
    }
}


class PasswordException extends Exception {
    PasswordException(String msg) {
        System.out.println(msg);
    }
}


public class UserNamePass {
    public static void main(String args[]) {

        Scanner reader = new Scanner(System.in);
        String username, password;

        System.out.println("Enter username:");
        username = reader.nextLine();

        System.out.println("Enter password:");
        password = reader.nextLine();

        int len = username.length();

        try {
            if (len < 8) {
                throw new UsernameException("Username must be at least 8 characters");
            }
            else if (!password.equals("admin")) {
                throw new PasswordException("Incorrect password");
            }
            else {
                System.out.println("Login successful");
            }
        }

        catch (UsernameException u) {
            System.out.println(u);
        }

        catch (PasswordException p) {
            System.out.println(p);
        }

        reader.close();
    }
}


//Start

Define user-defined exceptions:

UsernameException

PasswordException

Read username and password

Find length of username

Use try block:

If length < 8 → throw UsernameException

Else if password incorrect → throw PasswordException

Else → print login successful

Catch exceptions and display message

Stop
