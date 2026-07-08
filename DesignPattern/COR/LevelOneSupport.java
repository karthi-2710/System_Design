public class LevelOneSupport extends SupportHandler {

    public LevelOneSupport(SupportHandler nextHandler) {
        super(nextHandler);
    }

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.BASIC;
    }

    @Override
    protected void processRequest(Ticket ticket) {
        System.out.println("Level One Support is handling ticket ID: " + ticket.getTicketId() + " with description: " + ticket.getDescription());
    }

    
}