abstract class StreamDecorator extends Stream {
    protected Stream Stream;
    StreamDecorator(Stream stream) { 
        this.Stream = stream;
     }
}