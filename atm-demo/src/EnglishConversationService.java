public class EnglishConversationService implements ConversationService {

    @Override public String getWelcomeMeassage() {
        return "Welcome to the ATM";
    }

    @Override public String getEnterPin() {
        return "Please enter your PIN: ";
    }

    @Override public String getSelectOption() {
        return "Select an option: 1. Withdraw Cash 2. Deposit Cash 3. Check Balance 4. Exit";
    }

    @Override public String getThankYouMessage() {
        return "Thank you for using the ATM. Goodbye!";
    }
    
}