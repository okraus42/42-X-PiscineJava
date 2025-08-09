/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Program.java                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: okraus <okraus@student.42prague.com>       +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/08/09 12:30:24 by okraus            #+#    #+#             */
/*   Updated: 2025/08/09 13:19:07 by okraus           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("-> ");
		if (scanner.hasNextLine()) { // read one line
			//add .trim() if not caring about spaces
			String line = scanner.nextLine();
			try {
				int num = Integer.parseInt(line); // checks format and overflow
				if (num < 2) {
					System.err.println("IllegalArgument.");
					scanner.close();
					System.exit(-1);
				}
				else {
					int		iter = 1;
					boolean	isPrime = true;
					while (iter < 46341 && iter * iter < num && num > 3) {
						++iter;
						if (num % (iter) == 0) {
							isPrime = false;
							System.out.println("   false " + (iter - 1));
							break ;
						}
					}
					if (isPrime) {
						System.out.println("   true " + (iter - 1));
					}
				}
			} catch (NumberFormatException e) {
				System.err.println("Invalid input: not a valid integer.");
				scanner.close();
				System.exit(-1);
			}
		}
		else {
			System.err.println("No input (EOF detected).");
			scanner.close();
			System.exit(-1);
		}
		scanner.close();
	}
}

// javac Program.java
// java Program