public class FileStream extends Stream {
    
    @Override
    void write(String data) {
       System.out.println("Writing data to file: " + data);
    }

    @Override
    String read() {
        System.out.println("Reading data from file");
        return "data from file";
    }
}