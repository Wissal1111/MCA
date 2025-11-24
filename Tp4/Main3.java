public class Main3 {
     public static void main(String[] args) {
        Stream file = new FileStream();

       

        Stream asciiCompressedFile = new ASCIIConversionStream(new DataCompressionStream(file));

        asciiCompressedFile.write("hello world");
       
    }
}
