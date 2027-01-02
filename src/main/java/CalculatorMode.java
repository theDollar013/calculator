public enum CalculatorMode {

    STANDARD("Standard"),
    SCIENTIFIC("Scientific");
    
    private final String displayName;
    
    CalculatorMode(String displayName) {
        
        this.displayName = displayName;
    }
    
    @Override
    public String toString() {
        
        return displayName;
    }
}
