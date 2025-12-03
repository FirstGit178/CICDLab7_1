package ie.atu.cicd_lab7_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CicdLab71Application {

    public static void main(String[] args) {
        SpringApplication.run(CicdLab71Application.class, args);
    }

}
