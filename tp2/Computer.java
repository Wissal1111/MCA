package tp2;


public class Computer {
    private String cpu;
    private int ram;
    private int storage;
    private String gpu;
    private boolean hasBluetooth;
    private boolean hasWifi;

    
    private Computer(Builder builder) {
        this.cpu = builder.cpu;
        this.ram = builder.ram;
        this.storage = builder.storage;
        this.gpu = builder.gpu;
        this.hasBluetooth = builder.hasBluetooth;
        this.hasWifi = builder.hasWifi;
    }

 
    public static class Builder {
       
        private String cpu;
        private int ram;
       
        private int storage = 0;
        private String gpu = "Integrated";
        private boolean hasBluetooth = false;
        private boolean hasWifi = false;

      
        public Builder(String cpu, int ram) {
            this.cpu = cpu;
            this.ram = ram;
        }

       
        public Builder storage(int storage) {
            this.storage = storage;
            return this;
        }

        public Builder gpu(String gpu) {
            this.gpu = gpu;
            return this;
        }
                                                    
        public Builder hasBluetooth(boolean value) {
            this.hasBluetooth = value;
            return this;
        }

        public Builder hasWifi(boolean value) {
            this.hasWifi = value;
            return this;
        }

        
        public Computer build() {
            return new Computer(this);
        }
    }

   public void printComputerInfo() {
        System.out.println("CPU: " + cpu);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("GPU: " + gpu);
        System.out.println("Bluetooth: " + (hasBluetooth ? "Yes" : "No"));
        System.out.println("WiFi: " + (hasWifi ? "Yes" : "No"));
    }
    
}
