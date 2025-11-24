public class MemoryStream extends Stream {
    
    @Override
    void write(String data) {
       System.out.println("Writing data to memory: " + data);
    }

    @Override
    String read() {
        System.out.println("Reading data from memory");
        return "data from memory";
    }
}