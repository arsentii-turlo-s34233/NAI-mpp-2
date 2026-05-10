import java.util.ArrayList;
import java.util.List;
import java.util.Random;
public class Perceptron {
    // net = (sum of input_i * weights_i) - threshold
    // if net >= 0:
    //            y_pred = 1
    //        else:
    //            y_pred = 0

    // error = y - y_pred

    // nowy_weight = old_weight + learningrate * error * input
    // nowy_threshold  = stary_threshold + learningrate * error
    public double[] weights;
    public double bias;
    double learningRate;
    int num_epochs;
    List<String> classLabels = new ArrayList<String>();

    Perceptron(double learningRate, int num_epochs){
        this.learningRate = learningRate;
        this.num_epochs = num_epochs;
    }
    private double net (double[] vector){
        double sum = 0.0;
        for (int i = 0; i < vector.length; i++){
            sum += vector[i] * weights[i];
        }
        return sum - bias;
    }
    public int step (double net){
        if (net >= 0)
            return 1;
        else
            return 0;
    }

    public void train(List<double []> features, List<String> labels){

        for (String label : labels) {
            if (!classLabels.contains(label) && classLabels.size() < 2) {
                classLabels.add(label);
            }
        }

        int numWeights = features.getFirst().length;
        weights = new double[numWeights];
        Random random = new Random();
        for (int i = 0; i < numWeights; i++){
            weights[i] = random.nextDouble();
        }
        bias = random.nextDouble();

        for (int epoch = 0; epoch < num_epochs; epoch++){
            double errorSum = 0.0;

            for (int i = 0; i < features.size(); i++){
                double[] featureVector = features.get(i);
                int expected = classLabels.indexOf(labels.get(i));
                int actual = step(net(featureVector));
                int diff = expected - actual;

                for (int j = 0; j < weights.length; j++){
                    weights[j] += learningRate * diff * featureVector[j];
                }
                bias -= learningRate * diff;

                errorSum += diff * diff;
            }

            double error = errorSum / features.size();
            System.out.println("Epoch " + (epoch + 1) + " | Error: " + error);

            if (error == 0.0){
                System.out.println("Converged at epoch " + (epoch + 1));
                break;
            }
        }
    }
    public String predict(double[] vector){
        return classLabels.get(step(net(vector)));
    }
}

