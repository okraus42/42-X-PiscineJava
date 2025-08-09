/* ************************************************************************** */
/*                                                                            */
/*                                                        :::      ::::::::   */
/*   Program.java                                       :+:      :+:    :+:   */
/*                                                    +:+ +:+         +:+     */
/*   By: okraus <okraus@student.42prague.com>       +#+  +:+       +#+        */
/*                                                +#+#+#+#+#+   +#+           */
/*   Created: 2025/08/09 12:30:24 by okraus            #+#    #+#             */
/*   Updated: 2025/08/09 12:33:06 by okraus           ###   ########.fr       */
/*                                                                            */
/* ************************************************************************** */

public class Program {
	public static void main(String[] args) {
		int number =  479598;
		int sum = 0;
		while (number != 0) {
			sum += number % 10;
			number  /= 10;
		}
		System.out.println(sum);
	}
}

// javac Program.java
// java Program