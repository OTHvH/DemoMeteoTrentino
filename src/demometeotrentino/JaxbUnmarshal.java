package demometeotrentino;

import java.io.IOException;
import java.io.InputStream;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
/**
 *
 * @author Arturo
 */
public class JaxbUnmarshal {
    InputStream inputStream;
    JAXBContext jaxbContext;

    public JaxbUnmarshal(InputStream inputStream, Class<?> contextClass) {
        this.inputStream = inputStream;
        try {
            jaxbContext = JAXBContext.newInstance(contextClass);
        } catch (JAXBException e) {
            e.printStackTrace();
        }
    }

    public Object getUnmarshalledObject() throws IOException {
        Unmarshaller unmarshaller = null;
        Object objectJAXB = null;
        try {
            unmarshaller = jaxbContext.createUnmarshaller();
            objectJAXB = unmarshaller.unmarshal(inputStream);
        } catch (JAXBException e) {
            e.printStackTrace();
        }
        return objectJAXB;
    }
}