class DataCompressionStream extends StreamDecorator {
    DataCompressionStream(Stream stream) { 
        super(stream); 
    }

    void write(String data) {
        String compressed = compress(data);
        Stream.write(compressed);
    }

    String read() {
        String data = Stream.read();
        return decompress(data);
    }

    private String compress(String data) { return "[compressed]" + data; }
    private String decompress(String data) { return data.replace("[compressed]", ""); }
}