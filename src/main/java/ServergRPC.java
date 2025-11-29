import io.grpc.Server;
import io.grpc.ServerBuilder;
import services.UserService;

import java.io.IOException;

public class ServergRPC {
    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = ServerBuilder.forPort(8085).addService(new UserService()).build();
        server.start();
        System.out.println("Server started on port : "+server.getPort());
        server.awaitTermination();
    }
}
