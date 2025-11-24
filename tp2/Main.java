package tp2;
public class Main {
    public static void main(String[] args) {
        Computer myComputer = new Computer.Builder("Intel i5", 16)
                .storage(512)
                .gpu("NVIDIA GTX 1660")
                .hasBluetooth(true)
                .hasWifi(true)
                .build();

        myComputer.printComputerInfo();
    }
    
}