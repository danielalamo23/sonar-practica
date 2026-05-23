public class Calculator {
    
    public int divide(int a, int b) {
        // Añadimos el if para proteger la división por cero
        if (b == 0) {
            return 0;
        }
        return a / b;
    }
    
    public String status(int val) {
        String s = null;
        if (val > 0) s = "positive";
        else {
            s = "negative";
        }
        return s.toUpperCase(); 
    }
    
    // Aqui iría el método unused pero como no se usa se borro
}