import java.util.Scanner;

public class AtmMain {

    private ConversationService conversationService;

    public AtmMain(ConversationService conversationService) {
        this.conversationService = conversationService;
    }

    public void start() {

        Scanner sc = new Scanner(System.in);

        System.out.println(conversationService.getWelcomeMeassage());
        System.out.print(conversationService.getEnterPin());

        sc.nextLine();

        while (true) {

            System.out.println();
            System.out.println(conversationService.getSelectOption());

            String option = sc.nextLine();

            switch(option) {

                case "1":
                    System.out.println("Withdrawing Cash...");
                    break;

                case "2":
                    System.out.println("Depositing Cash...");
                    break;

                case "3":
                    System.out.println("Checking Balance...");
                    break;

                case "4":
                    System.out.println(conversationService.getThankYouMessage());
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option. Please try again.");

            }
        }
    }

    public static void main( String args[] ) {

        Scanner sc = new Scanner(System.in);
    
        System.out.println("Choose Language: ");
        System.out.println("1.English");
        System.out.println("1.Malayalam");

        String choice = sc.nextLine();

        ConversationService conversationService = "1".equals(choice) ? new EnglishConversationService() : null;

        AtmMain atm = new AtmMain(conversationService);
        atm.start();

        sc.close();

    }
    
}
