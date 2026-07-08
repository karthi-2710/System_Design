public class LevelTwoSupport extends SupportHandler {

    public LevelTwoSupport(SupportHandler nextHandler) {
        super(nextHandler);
    }

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.TECHNICAL;
    }

    @Override
    protected void processRequest(Ticket ticket) {
        System.out.println("Level Two Support handling ticket ID: " + ticket.getTicketId() + " with issue type: " + ticket.getIssueType());
    }

    
}


