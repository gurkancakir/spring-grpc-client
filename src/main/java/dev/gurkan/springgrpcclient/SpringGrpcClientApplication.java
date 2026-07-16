package dev.gurkan.springgrpcclient;

import dev.gurkan.grpc.server.hello.proto.HelloRequest;
import dev.gurkan.grpc.server.hello.proto.SimpleGrpc;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.ImportGrpcClients;

@SpringBootApplication
@ImportGrpcClients(target = "simple", types = SimpleGrpc.SimpleBlockingStub.class)
public class SpringGrpcClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringGrpcClientApplication.class, args);
    }

    @Bean
    CommandLineRunner runner(SimpleGrpc.SimpleBlockingStub stub) {
        return _ -> {
            var hello = HelloRequest.newBuilder().setName("Gurkan").build();
            var result = stub.sayHello(hello);
            System.out.println(result);
        };
    }

}
