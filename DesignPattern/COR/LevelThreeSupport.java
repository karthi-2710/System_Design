public class LevelThreeSupport extends SupportHandler {

    public LevelThreeSupport(SupportHandler nextHandler) {
        super(nextHandler);
    }

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.HIGHPRIORITY;
    }

    @Override
    protected void processRequest(Ticket ticket) {
        System.out.println("Level Three Support handling ticket ID: " + ticket.getTicketId() + " with description: " + ticket.getDescription());
    }
    
}