package controllerAdvice;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

@ControllerAdvice
public class exceptionHandling {
	
	
	@ExceptionHandler(value = MaxUploadSizeExceededException.class)
	
	public String maxSizeHandler(MaxUploadSizeExceededException e, Model m) {
		
		m.addAttribute("erroSize","File Size Exceeded");
		
		return "image";
		
	}

}
