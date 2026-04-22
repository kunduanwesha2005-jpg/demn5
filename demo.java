public class HelloApp {
    public static void main(String[] args) {

        if (args.length == 0) {
            // No arguments provided - display default message
            System.out.println("Hello, World!");
        } else {
            // Build greeting using Enhanced For Loop + StringBuilder
            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;

            for (String name : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(name);
                first = false;
            }

            System.out.println("Hello, " + nameBuilder.toString() + "!");
        }
    }
}