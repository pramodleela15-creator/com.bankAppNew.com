package tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import utils.CsvDataReader;
import utils.JsonDataReader;

import java.util.List;
import java.util.Map;

public class LoginDDTTest {

    @DataProvider(name = "loginJsonData")
    public Object[][] readJsonData() {
        List<Map<String, String>> dataList =
                JsonDataReader.getJsonData("data/loginData.json");

        Object[][] data = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i);
        }
        return data;
    }

    @DataProvider(name = "loginCsvData")
    public Object[][] readCsvData() {
        List<String[]> csv = CsvDataReader.getCsvData("data/loginData.csv");

        Object[][] data = new Object[csv.size()][3];
        for (int i = 0; i < csv.size(); i++) {
            data[i][0] = csv.get(i)[0];
            data[i][1] = csv.get(i)[1];
            data[i][2] = csv.get(i)[2];
        }
        return data;
    }

    @Test(dataProvider = "loginJsonData")
    public void testLoginUsingJson(Map<String, String> row) {
        System.out.println("Running JSON data test: " + row);
        Assert.assertNotNull(row.get("username"));
    }

    @Test(dataProvider = "loginCsvData")
    public void testLoginUsingCsv(String username, String password, String result) {
        System.out.println("Running CSV test -> " + username);
        Assert.assertFalse(username.isEmpty());
    }
}
