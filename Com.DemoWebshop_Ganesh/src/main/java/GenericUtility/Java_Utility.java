package GenericUtility;

import java.time.LocalDateTime;

public class Java_Utility {                           
	public String LocalDateAndTime() {
		String value = LocalDateTime.now().toString().replace(".", "").replace("-", "").replace(":", "");
		return value;
	}

}
