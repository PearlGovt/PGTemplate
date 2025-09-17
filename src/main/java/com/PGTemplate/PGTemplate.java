package com.PGTemplate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class PGTemplate {
	@Autowired
	RestTemplate rt;

	@GetMapping(value = "/PGTemp")  //http://localhost:8282/PGTemp
	public List<PojoProduct> getAllValue() {
		String url1 = "http://localhost:8585/PRODUCT/API/PROgetAll";
		String url2 = "http://localhost:8989/gst/api/getPer/";
		ResponseEntity <List<PojoProduct>> p = rt.exchange(url1, HttpMethod.GET, null, new ParameterizedTypeReference<List<PojoProduct>>() {});
          List<PojoProduct> m = p.getBody();
		m.forEach(x -> {
			int a = rt.exchange(url2 + x.getHsncode(), HttpMethod.GET, null, Integer.class).getBody();
			x.setPrice(x.getPrice() + x.getPrice() * a / 100);
		});
		return m;
	}

}
