package numbers;

import java.util.*;
import static numbers.ErrorMessages.*;

public class UI {
    Scanner in = new Scanner(System.in);
    Set<String> availableProperties = Set.of("BUZZ", "DUCK", "PALINDROMIC", "SPY", "GAPFUL", "EVEN", "ODD", "SQUARE", "SUNNY", "JUMPING", "HAPPY");

    public void start() throws ArithmeticException {
        System.out.println("Welcome to Amazing Numbers!");
        System.out.println("""
                Supported requests:
                - enter a natural number to know its properties;
                - enter two natural numbers to obtain the properties of the list:
                  * the first parameter represents a starting number;
                  * the second parameter shows how many consecutive numbers are to be printed;
                - two natural numbers and properties to search for;
                - separate the parameters with one space;
                - enter 0 to exit.
                """);
        String request;
        do {
            System.out.println("Enter a request:");
            request = in.nextLine().trim();

            if(request.equals("0")) {
                System.out.println("Goodbye!");
                break;
            }

            String[] params = request.split(" ");


            if(params.length > 2) {
                long start = Long.parseLong(params[0]);
                long count = Long.parseLong(params[1]);
                List<String> properties = List.of(params).subList(2, params.length);
                List<NumberProperty> excluded = new ArrayList<>();
                List<NumberProperty> included = new ArrayList<>();

                if(isNotNatural(start)) {
                    System.out.println(INVALID_PARAM);
                    continue;
                }
                if(isNotNatural(count)) {
                    System.out.println(INVALID_PARAM_2);
                    continue;
                }

                for (String property : properties) {
                    if(property.startsWith("-")) {
                        property = property.substring(1);
                        excluded.add(fromString(property));
                    } else {
                        included.add(fromString(property));
                    }
                }

//                if(!validProperties(properties)) {
//                    printWrongProperties(properties);
//                }

                process(start, count, included, excluded);
            } else if(params.length == 2) {
                long start = Long.parseLong(params[0]);
                long count = Long.parseLong(params[1]);

                if(isNotNatural(start)) {
                    System.out.println("The first parameter should be a natural number.");
                    continue;
                }
                if(isNotNatural(count)) {
                    System.out.println("The second parameter should be a natural number.");
                    continue;
                }

                process(start, count);
            } else {
                long requestNumber = Long.parseLong(request);
                if(isNotNatural(requestNumber)) {
                    System.out.println("The first parameter should be a natural number or zero.");
                    continue;
                }
                process(requestNumber);
            }

        } while (true);
    }

    private void process(long request) {
        AmazingNumber number = new AmazingNumber(request);
        System.out.print(number);
    }

    private void process(long start, long count) {
        for (long i = start; i < start + count; i++) {
            AmazingNumber number = new AmazingNumber(i);
            System.out.print(number.getAsStr() + " is " + String.join(", ", number.getListOfProperties()) + "\n");
        }
    }

    private void process(long start, long count, List<NumberProperty> properties, List<NumberProperty> excludedProperties) {
        for (int i = 0; i < count; start++) {
            AmazingNumber number = new AmazingNumber(start);
            if (number.is(properties, excludedProperties)) {
                count++;
                System.out.print(number.getNumber() + " is " + String.join(", ", number.getListOfProperties()) + "\n");
            }
        }
    }

    // ----- checking properties -----

    private boolean validProperties(List<String> properties) {
        return availableProperties.containsAll(properties);
    }

    private void printWrongProperties(List<String> properties) {
        List<String> wrongProperties = new ArrayList<>();

        for (String property : properties) {
            if(!availableProperties.contains(property)) wrongProperties.add(property);
        }
        System.out.println(
                (properties.size() > 1) ?
                INVALID_PROPERTIES.format(String.join(" ,", wrongProperties))
                : INVALID_PROPERTY.format(wrongProperties.getFirst())
        );
    }

    private static NumberProperty fromString(String property) {
        return NumberProperty.valueOf(property.toUpperCase());
    }

    private boolean isNotNatural(long num) {
        return num <= 0;
    }

}
