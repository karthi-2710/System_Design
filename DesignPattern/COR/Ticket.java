public class Ticket {
    private int ticketId;
    private IssueType issueType;
    private  String description;
    public String getDescription(){
        return description;
    }
    public IssueType getIssueType(){
        return issueType;
    }
    public int getTicketId(){
        return ticketId;
    }
    public Ticket (int ticketId,IssueType issueType, String description ){
        this.ticketId=ticketId;
        this.issueType=issueType;
        this.description=description;
    }

    
}
