package ManagementSystem.fpt.Services.File;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileStorageService {

    private final Path rootLocation = Paths.get("uploads");

    public String saveFile(MultipartFile file, String folder) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        // Tạo thư mục con (nếu chưa tồn tại)
        Path folderPath = rootLocation.resolve(folder);
        if (!Files.exists(folderPath)) {
            Files.createDirectories(folderPath);
        }

        // Tạo tên file ngẫu nhiên để tránh trùng
        String originalFileName = file.getOriginalFilename();
        String extension = "";
        if (originalFileName != null && originalFileName.contains(".")) {
            extension = originalFileName.substring(originalFileName.lastIndexOf("."));
        }
        String fileName = UUID.randomUUID().toString() + extension;

        // Lưu file
        Path destination = folderPath.resolve(fileName);
        Files.copy(file.getInputStream(), destination, StandardCopyOption.REPLACE_EXISTING);

        // Trả về đường dẫn tương đối
        return folder + "/" + fileName;
    }
}
