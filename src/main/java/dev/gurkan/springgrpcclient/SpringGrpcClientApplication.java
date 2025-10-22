package dev.gurkan.springgrpcclient;

import dev.gurkan.grpc.server.hello.proto.HelloRequest;
import dev.gurkan.grpc.server.hello.proto.SimpleGrpc;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@RequiredArgsConstructor
@SpringBootApplication
public class SpringGrpcClientApplication implements CommandLineRunner {

    private final SimpleGrpc.SimpleBlockingStub stub;

    public static void main(String[] args) {
        SpringApplication.run(SpringGrpcClientApplication.class, args);
    }

    @Override
    public void run(String... args) {
        var hello = HelloRequest.newBuilder().setName("Gurkan").build();
        var result = stub.sayHello(hello);
        System.out.println(result);
    }

}
