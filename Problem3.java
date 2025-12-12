/* 
Problem-3: With a single integer as the input, generate the following until a = x [series of numbers as shown in below examples]
 
  Output: (examples)
    1) input a = 1, then output : 1
    2) input a = 2, then output : 1
    3) input a = 3, then output : 1, 3, 5
    4) input a = 4, then output : 1, 3, 5
    5) input a = 5, then output : 1, 3, 5, 7, 9
    6) input a = 6, then output : 1, 3, 5, 7, 9
    .
    .
    7) input a = x, then output : 1, 3, 5, 7, .......
*/

import java.util.Scanner;

public class Problem3 {
    public void aTimesOfOddNumbers() {
        System.out.print("Enter the input value of a : ");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();

        for (int i = 1; i <= a; i++) {
            int odds = 2 * i - 1;

            if (i % 2 == 0) {
                if (i != a)
                    System.out.println(odds);
            } else
                System.out.println(odds);
        }
    }
}
