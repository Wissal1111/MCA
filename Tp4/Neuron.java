import java.util.ArrayList;
import java.util.List;

public class Neuron implements NeuralComponent {
    
    List<Neuron> inputs = new ArrayList<>();
    List<Neuron> outputs = new ArrayList<>();


    @Override
    public void connect(NeuralComponent other) {
        switch (other) {
            case Neuron neuron -> {
                outputs.add(neuron);
                neuron.inputs.add(this);
            }
            case Layer layer -> {
                for (Neuron n : layer.neurons) {
                    outputs.add(n);
                    n.inputs.add(this);
                }
            }
            default -> {
            }
        }
    }    
}
