import java.util.*;
public class Layer implements NeuralComponent {
    List<Neuron> neurons = new ArrayList<>();

    public Layer(int count) {
        for (int i = 0; i < count; i++) {
            neurons.add(new Neuron());
        }
    }

    @Override
    public void connect(NeuralComponent other) {
        for (Neuron n : neurons) {
            n.connect(other);
        }
    }
}
