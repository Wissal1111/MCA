public class Main2 {
    public static void main(String[] args) {
        Neuron n1 = new Neuron();
        Neuron n2 = new Neuron();
        Layer layer1 = new Layer(3);
        Layer layer2 = new Layer(4);

      
        n1.connect(n2);
        n1.connect(layer1);
        layer1.connect(layer2);

        System.out.println("Neural network connections created using Composite pattern!");
    }
}