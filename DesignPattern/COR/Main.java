public class Main {

    public static void main(String[] args) {
        SupportHandler levelOneSupport = new LevelOneSupport();
        SupportHandler levelTwoSupport = new LevelTwoSupport();
        SupportHandler levelThreeSupport = new LevelThreeSupport();
        SupportHandler levelFourSupport = new LevelFourSupport();

        levelOneSupport.setNextHandler(levelTwoSupport);
        levelTwoSupport.setNextHandler(levelThreeSupport);
        levelThreeSupport.setNextHandler(levelFourSupport);

        Ticket ticket1 = new Ticket(101, IssueType.BASIC, "Basic Issue");
        Ticket ticket2 = new Ticket(102, IssueType.TECHNICAL, "Hardware Issue");
        Ticket ticket3 = new Ticket(103, IssueType.HIGHPRIORITY, "Software Issue");
        Ticket ticket4 = new Ticket(104, IssueType.BILLING, "Other");

        levelOneSupport.handleRequest(ticket1);
        levelTwoSupport.handleRequest(ticket2);
        levelThreeSupport.handleRequest(ticket3);
        levelFourSupport.handleRequest(ticket4);
    }
}