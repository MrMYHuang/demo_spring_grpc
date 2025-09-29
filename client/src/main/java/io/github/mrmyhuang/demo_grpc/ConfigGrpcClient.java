package io.github.mrmyhuang.demo_grpc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.GrpcChannelFactory;

@Configuration
public class ConfigGrpcClient {
    @Bean
    HelloServiceGrpc.HelloServiceBlockingStub stub(GrpcChannelFactory channels) {
        return HelloServiceGrpc.newBlockingStub(channels.createChannel("local"));
    }
}
