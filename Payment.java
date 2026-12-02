import java.math.BigDecimal;

public class Payment {
    public static void main(String[] args) {
        System.out.println("Payment processing started.");
        
        BigDecimal amount1 = new BigDecimal("100.50");
        BigDecimal amount2 = new BigDecimal("200.75");

        BigDecimal totalAmount = amount1.add(amount2);
        System.out.println("Total Amount: " + totalAmount);
    }
}

/**
 *  ====================== A RETENIR ======================
 *  - BigDecimal est utilisé pour les calculs financiers précis.
 *  - Utilisez la méthode add() pour additionner des BigDecimal.
 *  - Utilisez la méthode subtract() pour soustraire des BigDecimal.
 *  - Utilisez la méthode multiply() pour multiplier des BigDecimal.
 *  - Utilisez la méthode divide() pour diviser des BigDecimal.
 *  - Évitez d'utiliser les types primitifs float et double pour les calculs financiers en raison des problèmes de précision.
 *  - BigDecimal est immuable, donc chaque opération retourne un nouvel objet BigDecimal.
 *  - Pour créer un BigDecimal à partir d'une chaîne, utilisez le constructeur BigDecimal(String).
 *  - Pour créer un BigDecimal à partir d'un double, utilisez le constructeur BigDecimal(double), mais soyez conscient des problèmes de précision.
 *  - Pour comparer deux BigDecimal, utilisez la méthode compareTo() au lieu de equals().
 *  - Pour formater un BigDecimal en chaîne, utilisez la méthode toString() ou le formatage avec DecimalFormat.
 *  - Pour arrondir un BigDecimal, utilisez la méthode setScale() avec le mode d'arrondi approprié.
 *  - BigDecimal est souvent utilisé dans les applications financières, bancaires et de commerce électronique pour garantir la précision des calculs monétaires.
 */