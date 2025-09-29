package io.github.mrmyhuang.demo_grpc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
public class DemoGrpcClient {

	public static void main(String[] args) {
        var req = HelloRequest.newBuilder().setName("world!").build();
        var context = SpringApplication.run(DemoGrpcClient.class, args);
        var client = context.getBean(HelloServiceGrpc.HelloServiceBlockingStub.class);
        var res = client.sayHello(req);
        System.out.println(res.getMessage());
	}

}
