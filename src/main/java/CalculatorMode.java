public enum CalculatorMode {

    STANDARD("Standard"),
    SCIENTIFIC("Scientific");
    
    private final String displayName;
    
    private CalculatorMode(String displayName) {
        
        this.displayName = displayName;
    }
}
