package com.learning.runnerz;

import com.learning.runnerz.user.User;
import com.learning.runnerz.user.UserHttpClient;
import com.learning.runnerz.user.UserRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientExtensionsKt;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import java.util.List;

@SpringBootApplication
public class RunnerzApplication {

    public static void main(String[] args) {
        SpringApplication.run(RunnerzApplication.class, args);
    }

    //private UserRestClient userRestClient;
    @Bean
    UserHttpClient userHttpClient(){
        RestClient restClient = RestClient.create("https://jsonplaceholder.typicode.com/");
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builderFor(
                RestClientAdapter.create(restClient)).build();
        return httpServiceProxyFactory.createClient(UserHttpClient.class);
    }

    @Bean
    CommandLineRunner commandLineRunner(UserHttpClient userRestClient){
        return args -> {
            List<User> userList = userRestClient.findAll();
            System.out.println(userList);

            User userById = userRestClient.findById(1);
            System.out.println(userById);
        };
    }

}
