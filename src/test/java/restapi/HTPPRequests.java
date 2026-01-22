package restapi;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.response.Response;



public class HTPPRequests {
	String id;
	
	@Test(priority=2)
	void getUser()
	{
		given()
		
		
		.when()
		.get("http://localhost:3000/students/"+id)
		
		.then()
		.statusCode(200)
		.log().all();
	}
	
	@Test(priority=1)
	void creatUser()
	{
		HashMap data=new HashMap();
		data.put("Name", "Subhash");
		data.put("age", "27");
		data.put("grade", "Software");
		String subj []= {"Assured","Testing"};
		data.put("subject", subj);
		
		
		 id = given()
		.contentType("application/json")
		.body(data)
		
		
		
		
		
		
		.when()
		.post("http://localhost:3000/students")
		.jsonPath().getString("id");
		
		
		//.then()
		//.statusCode(201)
		//.log().all();
		
		
	}
	@Test(priority=3)
	void deleteUser()
	{
		given()
		
		
		.when()
		.delete("http://localhost:3000/students/"+id)
		
		.then()
		.statusCode(200)
		.log().all();
	}
	

}
