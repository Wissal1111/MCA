

public class AwsFacade {
    private S3Service s3Service;
    private EC2Service ec2Service;
    private DynamoDBService dynamoDBService;

    public AwsFacade() {
        s3Service = new S3Service();
        ec2Service = new EC2Service();
        dynamoDBService = new DynamoDBService();
    }
     
    public void deployApplication(String fileName, String instanceID) {
        System.out.println(" Deploying Application...\n");
        s3Service.uploadFile(fileName);
        ec2Service.startInstance(instanceID);
        System.out.println("Application deployed successfully!\n");
    }

    // Simplified operation for DynamoDB
    public void saveData(String key, String value) {
        System.out.println("Saving Data...\n");
        dynamoDBService.putItem(key, value);
        System.out.println("Data saved successfully!\n");
    }
    public S3Service getS3Service() {
        return s3Service;
    }
    public EC2Service getEC2Service() {
        return ec2Service;
    }
    public DynamoDBService getDynamoDBService() {
        return dynamoDBService;
    }

}
