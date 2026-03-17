package framework.utils;

import java.io.File;
import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import framework.models.UserData;

/**
 * Đọc dữ liệu từ file JSON sử dụng Jackson.
 */
public class JsonReader {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Đọc danh sách user từ file JSON.
     * 
     * @param filePath đường dẫn đến file JSON
     * @return danh sách UserData
     */
    public static List<UserData> readUsers(String filePath) {
        try {
            File file = new File(filePath);
            CollectionType listType = objectMapper.getTypeFactory()
                    .constructCollectionType(List.class, UserData.class);
            return objectMapper.readValue(file, listType);
        } catch (IOException e) {
            throw new RuntimeException("Lỗi khi đọc file JSON: " + filePath, e);
        }
    }

    /**
     * Chuyển đổi danh sách UserData thành Object[][] cho @DataProvider.
     * 
     * @param users danh sách UserData
     * @return Object[][]
     */
    public static Object[][] convertToDataProvider(List<UserData> users) {
        Object[][] data = new Object[users.size()][1];
        for (int i = 0; i < users.size(); i++) {
            data[i][0] = users.get(i);
        }
        return data;
    }
}
