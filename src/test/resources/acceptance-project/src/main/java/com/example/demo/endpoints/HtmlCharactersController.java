package com.example.demo.endpoints;

import org.springframework.context.annotation.Profile;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Profile("html-characters")
@RestController
public class HtmlCharactersController {

	@GetMapping(value = "/html-characters-api-docs", produces = MediaType.APPLICATION_JSON_VALUE)
	public String apiDocs() {
		return "{\"openapi\":\"3.0.1\",\"paths\":{\"/\":{\"get\":{\"responses\":{\"200\":{\"description\":"
				+ "\"a=b <c> & d\"}}}}}}";
	}
}
