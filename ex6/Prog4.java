import java.io.*;
import java.util.*;

class SensorData implements Serializable {

    private static final long serialVersionUID = 1L;

    double temperature;
    double humidity;
    double pressure;

    SensorData(double temperature, double humidity, double pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
    }

    @Override
    public String toString() {
        return "Temperature: " + temperature +
               "°C, Humidity: " + humidity +
               "%, Pressure: " + pressure + " hPa";
    }
}

// Custom FilterInputStream
class SensorFilterInputStream extends FilterInputStream {

    SensorFilterInputStream(InputStream in) {
        super(in);
    }
}

public class SensorDataProcessor {

    public static void main(String[] args) {

        // Example serialized sensor data
        SensorData sensor =
                new SensorData(35.5, 65.0, 1012.5);

        try {

            // Serialize object into a byte array
            ByteArrayOutputStream byteOutput =
                    new ByteArrayOutputStream();

            ObjectOutputStream objectOutput =
                    new ObjectOutputStream(byteOutput);

            objectOutput.writeObject(sensor);
            objectOutput.close();

            byte[] data = byteOutput.toByteArray();

            // 1. Read byte array using ByteArrayInputStream
            ByteArrayInputStream byteInput =
                    new ByteArrayInputStream(data);

            // 2. Use FilterInputStream
            SensorFilterInputStream filterInput =
                    new SensorFilterInputStream(byteInput);

            // 3. Deserialize using ObjectInputStream
            ObjectInputStream objectInput =
                    new ObjectInputStream(filterInput);

            SensorData received =
                    (SensorData) objectInput.readObject();

            objectInput.close();

            // 4. Filter temperature above 30°C
            List<SensorData> filteredReadings =
                    new ArrayList<>();

            double threshold = 30.0;

            if (received.temperature > threshold) {
                filteredReadings.add(received);
            }

            // Display filtered readings
            System.out.println("Filtered Sensor Readings:");

            for (SensorData reading : filteredReadings) {
                System.out.println(reading);
            }

            System.out.println(
                "Total filtered readings: "
                + filteredReadings.size()
            );

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}