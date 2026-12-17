class PrintJob {
    public void printMe(PrintJob job) {
        System.out.println("Printing...");
    }

    public void sendToPrinter() {
        // Passing 'this' means passing the current instance of PrintJob
        printMe(this);
    }
}