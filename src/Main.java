import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        double learningRate = Double.parseDouble(args[0]);
        int epochs = Integer.parseInt(args[1]);
        String trainFilePath = args[2];
        String testFilePath = args[3];
        // Load and parse training and test datasets
        List<String[]> trainRows = DataLoader.load(trainFilePath);
        List<String[]> testRows = DataLoader.load(testFilePath);
        List<double[]> trainFeatures = DataLoader.extractFeatures(trainRows);
        List<String> trainLabels = DataLoader.extractLabels(trainRows);
        List<double[]> testFeatures = DataLoader.extractFeatures(testRows);
        List<String> testLabels = DataLoader.extractLabels(testRows);
        // Train the model and predict on the test set
        Perceptron model = new Perceptron(learningRate, epochs);
        model.train(trainFeatures, trainLabels);
        List<String> predictedLabels = new ArrayList<>();
        for (double[] testVector : testFeatures) {
            predictedLabels.add(model.predict(testVector));
        }
        // Print accuracy and start interactive mode
        double accuracy = EvaluationMetrics.measureAccuracy(testLabels, predictedLabels);
        System.out.println("Accuracy: " + accuracy);
        UI.run(model, testFeatures.get(0).length);
    }
}