package m.jsp.Employee.Management.System.ResponseStructure;

import org.springframework.http.HttpStatus;

// Response structure refers to organizing the response returned by Restful web services
// Response structure should contain Status code , message and data.
// It provides good redability while testing RestAPIs
public class ResponseStructure<T> {
       private HttpStatus statuscode;
       private String message;
       private T data;
	   public HttpStatus getStatuscode() {
		   return statuscode;
	   }
	   public void setStatuscode(HttpStatus statuscode) {
		   this.statuscode = statuscode;
	   }
	   public String getMessage() {
		   return message;
	   }
	   public void setMessage(String message) {
		   this.message = message;
	   }
	   public T getData() {
		   return data;
	   }
	   public void setData(T data) {
		   this.data = data;
	   }
	   
       
}


// Response Entity<ResponseStructure<>> -- It is predefined class provided by spring used to customize
// Http response returned by RESTful webservices. Using this, we can change complete http response
// including body and status code.
// It takes generics as body of response or response structure.
// new ResponseEntity<T>(T body , Http status)