package Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class configFileReader {
private Properties p;

public Properties init_prop() throws FileNotFoundException {
	p=new Properties();
	FileInputStream filePath=new FileInputStream("C:\\Users\\ASUS\\Desktop\\JavaWorkspace\\cucumber\\src\\test\\resources\\config.properties");
	try {
		p.load(filePath);
	} catch (IOException e) {
		e.printStackTrace();
	}
	return p;
}

}
