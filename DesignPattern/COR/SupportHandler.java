public abstract class SupportHandler {
    protected SupportHandler nextHandler;


    public SupportHandler(SupportHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    
    public void handleRequest(Ticket ticket) {
        if (canHandle(ticket)) {
            processRequest(ticket);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(ticket);
        }
    }

   protected abstract boolean canHandle(Ticket ticket);
   protected abstract void processRequest(Ticket ticket);
}