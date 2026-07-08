public class LevelFourSupport extends SupportHandler {

    public LevelFourSupport(SupportHandler nextHandler) {
        super(nextHandler);
    }

    @Override
    protected boolean canHandle(Ticket ticket) {
        return ticket.getIssueType() == IssueType.HIGHPRIORITY;
    }

    @Override
    protected void processRequest(Ticket ticket) {
        System.out.println("Level Four Support handling ticket ID: " + ticket.getTicketId() + " with description: " + ticket.getDescription());
    }

}