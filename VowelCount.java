import java.util.Scanner;

public class VowelCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int a = 0, e = 0, i = 0, o = 0, u = 0;

        for (int j = 0; j < str.length(); j++) {

            char ch = str.charAt(j);

            switch (ch) {
                case 'a':
                case 'A':
                    a++;
                    break;

                case 'e':
                case 'E':
                    e++;
                    break;

                case 'i':
                case 'I':
                    i++;
                    break;

                case 'o':
                case 'O':
                    o++;
                    break;

                case 'u':
                case 'U':
                    u++;
                    break;
            }
        }

        System.out.println("a = " + a);
        System.out.println("e = " + e);
        System.out.println("i = " + i);
        System.out.println("o = " + o);
        System.out.println("u = " + u);
		System.out.println("total vowel count:"+(a+e+i+o+u));
    }
}