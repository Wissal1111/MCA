public class ASCIIConversionStream extends StreamDecorator {
    ASCIIConversionStream(Stream stream) { super(stream); }

    void write(String data) {
        String asciiData = toASCII(data);
        Stream.write(asciiData);
    }

    String read() {
        String data = Stream.read();
        return fromASCII(data);
    }

    private String toASCII(String data) { return "data to ascii" ;    }
    private String fromASCII(String data) { return "data to normal"  ; }
}