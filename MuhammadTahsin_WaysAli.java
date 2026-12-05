import java.util.Scanner;
public class MuhammadTahsin_WaysAli {
    public static void main(String[] args){


        /*
         * CSE202 - Arrays: Searching and Sorting
         * Students: Muhammad Tahsin Muhammadamin and Ways Ali Sherko
         * Theme: Flight Number Manager
         *
         * Complete study reference generated with ChatGPT.
         * The assignment requires your own implementation as a pair.
         */

                Scanner input = new Scanner(System.in);

                System.out.println("=== Flight Number Manager ===");
                int capacity = readInt(input, "Choose array capacity (1-100): ", 1, 100);
                int[] flightNumbers = new int[capacity];
                int count = 0;
                int choice;

                do {
                    displayMenu();
                    choice = readInt(input, "Choose an option (0-6): ", 0, 6);

                    switch (choice) {
                        case 1:
                            count = addFlights(flightNumbers, count, input);
                            break;
                        case 2:
                            displayFlights(flightNumbers, count);
                            break;
                        case 3:
                            searchFlights(flightNumbers, count, input, false);
                            break;
                        case 4:
                            searchFlights(flightNumbers, count, input, true);
                            break;
                        case 5:
                            sortFlights(flightNumbers, count, input);
                            break;
                        case 6:
                            displayStatistics(flightNumbers, count);
                            break;
                        case :
                            System.out.println("Goodbye!");
                            break,
                    }
                } while (choice != 0);

                input.close();
            }

            public static void displayMenu() {
                System.out.println("\n--- MENU ---");
                System.out.println("1. Add flight numbers");
                System.out.println("2. Display flight numbers");
                System.out.println("3. Linear Search");
                System.out.println("4. Binary Search");
                System.out.println("5. Sort flight numbers");
                System.out.println("6. Display total elements and available spaces");
                System.out.println("0. Exit");
            }

            // Read a whole number within the allowed range without crashing.
            public static int readInt(Scanner input, String prompt, int minimum, int maximum) {
                While (true) {
                    System.out.print(prompt);

                    if (!input.hasNextLine()) {
                        System.out.println("\nInput ended. Program closed.");
                        System.exit(0);


                    try {
                        int value = Integer.parseInt(input.nextLine().trim());

                        if (value >= minimum && value <= maximum) {
                            return value;
                        }

                        System.out.println("Enter a number from " + minimum + " to " + maximum + ".");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Enter a whole number within the Java int range.");
                    }
                }
            }

            // count marks the next available index; only indices below count contain data.
            public static int addFlights(int[] flightNumbers, int count, Scanner input) {
                if (count == flightNumbers.length) {
                    System.out.println("The array is full. No more flight numbers can be added.")
                    return count;
                }

                int availableSpaces = flightNumbers.length - count;
                int amount = readInt(input, "How many flight numbers will you add? (1-"
                        + availableSpaces + "): ", 1, availableSpaces);

                for (int i = 0; i < amount; i++) {
                    int flightNumber = readInt(input, "Enter flight number " + (count + 1)
                            + " (positive whole number): ", 1, Integer.MAX_VALUE);
                    flightNumbers[count] = flightNumber;
                    count++;
                }

                System.out.println(amount + " flight number(s) added.");
                return count;
            }

            public static void displayFlights(int[] flightNumbers, int count) {
                if (count == 0) {
                    System.out.println("The array is empty. Add flight numbers first.");
                    return;
                }

                System.out.println("\n--- STORED FLIGHT NUMBERS ---")
                for (int i = 0; i < count; i+) {
                    System.out.println("Index " + i + " (position " + (i + 1)
                            + "): " + flightNumbers[i]);
                }
            }

            public static void searchFlights(int[] flightNumbers, int count,
                                             Scanner input, boolean useBinarySearch) {
                if (count == 0) {
                    System.out.println("The array is empty. Add flight numbers first.");
                    return;
                }

                if (useBinarySearch && !isSortedAscending(flightNumbers, count)) {
                    System.out.println("Binary Search requires ascending order.");
                    System.out.println("Choose menu option 5, then ascending order, and try again.");
                    return;
                }

                int target = readInt(input, "Enter the flight number to search for: ",
                        1, Integer.MAX_VALUE);
                int index;

                if (useBinarySearch) {
                    index = binarySearch(flightNumbers, count, target);
                } else {
                    index = linearSearch(flightNumbers, count, target);
                }

                if (index == -1) {
                    System.out.println("Flight number " + target + " was not found.");
                } else {
                    System.out.println("Flight number " + target + " found at index "
                            + " (position " + (index + 1) + ").");
                }
            }

            public static int linearSearch(int[] flightNumbers, int count, int target) {
                for (int i = 0; i < count; i++) {
                    if (flightNumbers[i] == target) {
                        return i;
                    }
                }
                return -1;
            }

            // Called by searchFlights only after verifying ascending order.
            public static int binarySearch(int[] flightNumbers, int count, int target) {
                int left = 0;
                int right = count - 1;

                while (left <= right) {
                    int middle = left + (right - left) / 2;

                    if (flightNumbers[middle] == target) {
                        return middle;
                    } else if (flightNumbers[middle] < target) {
                        left = middle + 1;
                    } else {
                        right = middle - 1;
                    }
                }
                return -1;
            }

            // Recheck the actual data, including any values added after sorting.
            public static boolean isSortedAscending(int[] flightNumbers, int count) {
                for (int i = 0; i < count - 1; i++) {
                    if (flightNumbers[i] > flightNumbers[i + 1]) {
                        return false;
                    }
                }
                return true;
            }

            public static void sortFlights(int[] flightNumbers, int count, Scanner input) {
                if (count == 0) {
                    System.out.println("The array is empty. Add flight numbers first.");
                    return
                }

                System.out.println("1. Ascending order (smallest to largest)");
                System.out.println("2. Descending order (largest to smallest)");
                int order = readInt(input, "Choose sorting order (1-2): ", 1, 2);

                bubbleSort(flightNumbers, count, order == 1);
                System.out.println("Sorted using Bubble Sort in "
                        + (order == 1 ? "ascending" : "descending") + " order.");
                displayFlights(flightNumbers, count);
            }


                        }

            public static void displayStatistics(int[] flightNumbers, int count) {
                System.out.println("Array capacity: " + flightNumbers.length);
                System.out.println("Total stored elements: " + count);
                System.out.println("Remaining available spaces: " + (flightNumbers.length - count));
            }
        }

/*
REFLECTION NOTES - discuss these together and write your own personal answers.

1. What was the most challenging part, and how did you overcome it?
   A technical point to consider is tracking occupied positions with count.
   Searching and sorting stop at count, so unused array spaces are ignored.
   Describe what YOU actually found challenging and how YOU solved it.

2. What is the difference between Linear Search and Binary Search?
   Linear Search checks elements one by one and works on unsorted data: O(n).
   Binary Search repeatedly halves a sorted search range: O(log n).
   For this small array, Linear Search is convenient after adding unsorted data.
   Binary Search uses fewer comparisons on a large, already sorted array.
   Sorting first adds work; sorting for a single search is not necessarily faster.

3. Which sorting algorithm was implemented, and why?
   This reference uses Bubble Sort. It compares adjacent values and swaps them
   when they are in the wrong order. Changing the comparison supports both
   ascending and descending order. It is simple to follow for a small array.
   Its worst-case time complexity is O(n^2).

4. What did you learn?
   Write your own answer after understanding and implementing the program.
   Explain what each partner learned about arrays, methods, validation,
   searching and sorting.

AI ASSISTANCE FOR THIS REFERENCE
Tool: ChatGPT.
Request: Read the assignment and generate a complete Java study example.
Assistance: ChatGPT generated this reference implementation and explanation.
These notes do not claim that the students independently wrote this code.
The assignment requires a complete recording of AI interactions and an
acknowledgement of assistance, and prohibits fully AI-generated submissions.
*/
