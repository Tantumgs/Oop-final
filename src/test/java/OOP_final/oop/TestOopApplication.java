package OOP_final.oop;

import org.springframework.boot.SpringApplication;

public class TestOopApplication {

	public static void main(String[] args) {
		SpringApplication.from(OopApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
