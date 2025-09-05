class Hello_world {
    // ANSI escape codes for colors
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_CYAN = "\u001B[36m";

    public static void main(String[] args) throws InterruptedException {
        String text = "Hello, world!";

        
        // Start printing in cyan
        System.out.print(ANSI_CYAN);

        for (char c : text.toCharArray()) {
            System.out.print(c); 
            Thread.sleep(100);  
        }
        System.out.println(); 
        // Reset the color and move to the next line
        System.out.println(ANSI_RESET);
    }
}

