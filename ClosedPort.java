public class ClosedPort extends Port {
    private boolean isClosed = true;

    public ClosedPort(String name) {
        super(name);
    }

    public void openPort() {
        this.isClosed = false;
    }

    public boolean isClosed() {
        return isClosed;
    }

    /* TODO: Come up with opening condition for this Port */
    public boolean checkOpenCondition() {
        return true;
    }
}