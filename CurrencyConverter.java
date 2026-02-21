import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import org.json.JSONObject;

public class CurrencyConverter {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base currency code (e.g., USD): ");
        String base = sc.nextLine().toUpperCase();

        System.out.print("Enter target currency code (e.g., EUR): ");
        String target = sc.nextLine().toUpperCase();

        System.out.print("Enter amount to convert: ");
        double amount = sc.nextDouble();

        String endpoint = "https://currencyrateapi.com/api/latest?"
                + "base=" + base + "&codes=" + target;

        URL url = new URL(endpoint);
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("GET");

        BufferedReader in = new BufferedReader(
                new InputStreamReader(con.getInputStream()));

        StringBuilder response = new StringBuilder();
        String line;
        while ((line = in.readLine()) != null) {
            response.append(line);
        }
        in.close();

        JSONObject json = new JSONObject(response.toString());
        JSONObject rates = json.getJSONObject("rates");

        double rate = rates.getDouble(target);
        double converted = amount * rate;

        System.out.println(amount + " " + base + " = " + converted + " " + target);

        sc.close();
    }
}