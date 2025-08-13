package lp.bookstore;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.awt.*;

@SpringBootApplication
public class BookstoreApplication {

	public static void main(String[] args) {

		ConfigurableApplicationContext springContext =
				new SpringApplicationBuilder(BookstoreApplication.class)
						.headless(false)
						.web(WebApplicationType.NONE)
						.run(args);

		// run the code to load form
		EventQueue.invokeLater(()->{
			// get form object through Spring
			FormBook formBook = springContext.getBean(FormBook.class);
			formBook.setVisible(true);
		});
	}

}
