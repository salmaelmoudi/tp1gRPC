package services;

import io.grpc.stub.StreamObserver;
import stub.UserGrpc;
import stub.UserOuterClass.*;

public class UserService extends UserGrpc.UserImplBase {
    @Override
    public void login(LoginRequest request, StreamObserver<LoginResponse> responseObserver) {
        String login=request.getUserName();
        String password=request.getPassWord();
        LoginResponse.Builder response=LoginResponse.newBuilder();

        if (login.equals(password)) {
            response.setMsgResponse("Success").setIdResponse(1);
        }
        else
            response.setMsgResponse("Fail").setIdResponse(-1);

        responseObserver.onNext(response.build());
        responseObserver.onCompleted();
    }
}
