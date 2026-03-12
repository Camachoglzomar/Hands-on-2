public class SimpleLinearRegression {

    public static void main(String[] args) {
        
        // 1. Entradas: DataSet del Caso Benetton (hardcoded)
        // x = Advertising, y = Sales
        double[] advertising = {43.60, 50.44, 59.01, 66.30, 82.36, 92.15, 100.51, 110.06, 111.51};
        double[] sales = {1261.08, 1475.28, 1657.52, 2059.05, 2303.76, 2512.64, 2751.46, 2787.67, 2939.13};

        int n = advertising.length;
        
        // 2. Calcular las medias de X y Y
        double sumX = 0, sumY = 0;
        for (int i = 0; i < n; i++) {
            sumX += advertising[i];
            sumY += sales[i];
        }
        double meanX = sumX / n;
        double meanY = sumY / n;

        // 3. Calcular los parámetros óptimos del modelo: Beta 1 (Pendiente) y Beta 0 (Intersección)
        double numerator = 0;
        double denominator = 0;
        for (int i = 0; i < n; i++) {
            numerator += (advertising[i] - meanX) * (sales[i] - meanY);
            denominator += Math.pow((advertising[i] - meanX), 2);
        }

        double b1 = numerator / denominator; // Beta_1
        double b0 = meanY - (b1 * meanX);    // Beta_0

        // 4. Salidas: Imprimir la Ecuación de Regresión (como string)
        System.out.println("--- Ecuación de Regresión (Simple Linear Regression) ---");
        // Imprimimos en el formato: y_hat = B_0 + B_1 * x_1
        System.out.printf("y_hat = %.2f + %.2fx_1\n", b0, b1);

        // 5. Salidas: Elegir 5 valores de Advertising no conocidos
        // He seleccionado 5 valores de inversión publicitaria distintos a los del dataset
        double[] unknownAdvertising = {30.0, 75.0, 130.0, 150.0, 200.0};
        
        System.out.println("\n--- Predicciones de Sales ---");
        System.out.println("Sustituyendo los valores en la ecuación calculada:");
        
        for (double adv : unknownAdvertising) {
            // Se calcula la predicción usando la ecuación de regresión
            double predictedSales = b0 + (b1 * adv);
            System.out.printf("Si Advertising = %6.2f -> Sales (Predicción) = %.2f\n", adv, predictedSales);
        }
    }
}