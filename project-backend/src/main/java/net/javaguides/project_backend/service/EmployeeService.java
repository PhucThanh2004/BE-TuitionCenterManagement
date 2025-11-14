package net.javaguides.project_backend.service;

import lombok.RequiredArgsConstructor;
import net.javaguides.project_backend.dto.AddressDTO; // ⚠️ Đảm bảo bạn đã có DTO này
import net.javaguides.project_backend.dto.TeacherBasicDTO;
import net.javaguides.project_backend.dto.TeacherResponseDTO;
import net.javaguides.project_backend.model.AddressModel;
import net.javaguides.project_backend.model.TeacherModel;
import net.javaguides.project_backend.model.UserModel;
import net.javaguides.project_backend.repository.AddressRepository;
import net.javaguides.project_backend.repository.TeacherRepository;
import net.javaguides.project_backend.repository.UserRepository;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
// import org.springframework.data.jpa.domain.Specification; // ⛔ BỎ DÒNG NÀY
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
// import java.util.Date; // ⚠️ Dòng này không được dùng, có thể bỏ
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final TeacherRepository teacherRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final PasswordEncoder passwordEncoder;
    private final FileStorageService fileStorageService;
    
    private static final String AVATAR_UPLOAD_PATH = "uploads/avatars";

    // *** SỬA PHẦN NÀY ***
    public Page<TeacherResponseDTO> getAllTeachers(Pageable pageable, String name, String specialty, String genderStr) {
        
        // 1. Xử lý input 'gender'
        Boolean gender = null;
        if (genderStr != null && !genderStr.isEmpty()) {
            gender = "true".equalsIgnoreCase(genderStr) || "1".equals(genderStr);
        }

        // 2. Gọi câu query mới từ Repository (thay vì dùng Specification)
        Page<TeacherModel> teacherPage = teacherRepository.findTeachersWithFilters(
            name, 
            specialty, 
            gender, 
            pageable
        );
        
        // 3. Chuyển đổi (giữ nguyên)
        List<TeacherResponseDTO> dtos = teacherPage.getContent().stream()
                .map(TeacherResponseDTO::fromEntity)
                .collect(Collectors.toList());
                
        return new PageImpl<>(dtos, pageable, teacherPage.getTotalElements());
    }
    // *** KẾT THÚC SỬA ***

    // Tương đương createNewEmployee (giữ nguyên, đã đúng)
    @Transactional
    public UserModel createNewEmployee(Map<String, String> data, MultipartFile file) {
        // ... (logic của bạn đã đúng)
        String email = data.get("email");
        String roleId = data.get("roleId");

        if (email == null || data.get("password") == null || data.get("fullName") == null || roleId == null) {
            throw new RuntimeException("Thiếu các thông tin bắt buộc.");
        }
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email này đã tồn tại trong hệ thống.");
        }
        if (!List.of("R0", "R1", "R2").contains(roleId)) {
            throw new RuntimeException("roleId không hợp lệ.");
        }

        String imagePath = null;
        if (file != null && !file.isEmpty()) {
            imagePath = fileStorageService.saveFile(file, AVATAR_UPLOAD_PATH);
        }

        String genderStr = data.getOrDefault("gender", "false");
        boolean gender = "true".equalsIgnoreCase(genderStr) || "1".equals(genderStr);
        
        UserModel newUser = new UserModel();
        newUser.setEmail(email);
        newUser.setPassword(passwordEncoder.encode(data.get("password")));
        newUser.setFullName(data.get("fullName"));
        newUser.setPhoneNumber(data.get("phoneNumber"));
        newUser.setGender(gender);
        newUser.setImage(imagePath);
        newUser.setRoleId(roleId);
        userRepository.save(newUser);

        if ("R1".equals(roleId)) {
            AddressModel newAddress = new AddressModel();
            newAddress.setDetails(data.get("address[details]"));
            newAddress.setWard(data.get("address[ward]"));
            newAddress.setProvince(data.get("address[province]"));
            addressRepository.save(newAddress);

            TeacherModel newTeacher = new TeacherModel();
            newTeacher.setUserInfo(newUser);
            newTeacher.setAddressInfo(newAddress);
            newTeacher.setSpecialty(data.get("specialty"));
            // (Xử lý parse Date nếu cần)
            teacherRepository.save(newTeacher);
        }
        return newUser;
    }

    // Tương đương updateEmployeeData (giữ nguyên, đã đúng)
    @Transactional
    public TeacherModel updateEmployeeData(Map<String, String> data, MultipartFile file) {
        // ... (logic của bạn đã đúng)
        Long userId = Long.parseLong(data.get("id"));
        if (userId == null) {
            throw new RuntimeException("Thiếu ID nhân viên.");
        }

        TeacherModel teacher = teacherRepository.findByUserInfo_Id(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giáo viên!"));

        UserModel user = teacher.getUserInfo();

        if (file != null && !file.isEmpty()) {
            if (user.getImage() != null) {
                fileStorageService.deleteFile(user.getImage());
            }
            String newImagePath = fileStorageService.saveFile(file, AVATAR_UPLOAD_PATH);
            user.setImage(newImagePath);
        }

        String genderStr = data.getOrDefault("gender", String.valueOf(user.getGender()));
        boolean gender = "true".equalsIgnoreCase(genderStr) || "1".equals(genderStr);
        
        user.setFullName(data.getOrDefault("fullName", user.getFullName()));
        user.setPhoneNumber(data.getOrDefault("phoneNumber", user.getPhoneNumber()));
        user.setGender(gender);
        userRepository.save(user); 

        teacher.setSpecialty(data.getOrDefault("specialty", teacher.getSpecialty()));
        // (Xử lý parse Date nếu cần)
        
        AddressModel address = teacher.getAddressInfo();
        if (address == null) {
            address = new AddressModel();
        }
        address.setDetails(data.get("address[details]"));
        address.setWard(data.get("address[ward]"));
        address.setProvince(data.get("address[province]"));
        addressRepository.save(address);

        teacher.setAddressInfo(address); 
        return teacherRepository.save(teacher); 
    }

    // Tương đương deleteEmployee (giữ nguyên, đã đúng)
    @Transactional
    public void deleteEmployee(Long userId) {
        // ... (logic của bạn đã đúng)
        Optional<TeacherModel> teacherOpt = teacherRepository.findByUserInfo_Id(userId);
        
        if (teacherOpt.isPresent()) {
            TeacherModel teacher = teacherOpt.get();
            if (teacher.getAddressInfo() != null) {
                addressRepository.delete(teacher.getAddressInfo());
            }
            teacherRepository.delete(teacher);
        }
        
        UserModel user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("Không tìm thấy nhân viên!"));
            
        if (user.getImage() != null) {
            fileStorageService.deleteFile(user.getImage());
        }
        userRepository.delete(user);
    }
    
    // Tương đương deleteMultipleTeachers (giữ nguyên, đã đúng)
    @Transactional
    public void deleteMultipleTeachers(List<Long> userIds) {
        // ... (logic của bạn đã đúng)
        if (userIds == null || userIds.isEmpty()) {
             throw new RuntimeException("Danh sách ID giáo viên không hợp lệ!");
        }
        for (Long userId : userIds) {
            deleteEmployee(userId);
        }
    }

    // Tương đương getTeacherBasicList (giữ nguyên, đã đúng)
    public List<TeacherBasicDTO> getTeacherBasicList() {
        // ... (logic của bạn đã đúng)
        List<TeacherModel> teachers = teacherRepository.findTeachersBasicList();
        return teachers.stream()
                .map(TeacherBasicDTO::fromEntity)
                .collect(Collectors.toList());
    }
    
    // *** SỬA PHẦN NÀY ***
    public byte[] exportTeachersToExcel(String name, String specialty, String genderStr) throws IOException {
        
        // 1. Xử lý input 'gender'
        Boolean gender = null;
        if (genderStr != null && !genderStr.isEmpty()) {
            gender = "true".equalsIgnoreCase(genderStr) || "1".equals(genderStr);
        }

        // 2. Gọi câu query mới (thay vì dùng Specification)
        List<TeacherModel> teachers = teacherRepository.findTeachersWithFiltersList(
            name, 
            specialty, 
            gender
        );

        // 3. Logic tạo Excel (giữ nguyên)
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Danh sách giáo viên");

        Row headerRow = sheet.createRow(0);
        String[] headers = {"ID", "Họ tên", "Email", "Số điện thoại", "Giới tính", "Ngày sinh", "Chuyên môn", "Địa chỉ"};
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
        }

        int rowNum = 1;
        for (TeacherModel t : teachers) {
            Row row = sheet.createRow(rowNum++);
            AddressDTO address = AddressDTO.fromEntity(t.getAddressInfo());
            String fullAddress = String.format("%s, %s, %s", 
                address.getDetails() != null ? address.getDetails() : "", 
                address.getWard() != null ? address.getWard() : "", 
                address.getProvince() != null ? address.getProvince() : ""
            );

            row.createCell(0).setCellValue(t.getUserInfo().getId());
            row.createCell(1).setCellValue(t.getUserInfo().getFullName());
            row.createCell(2).setCellValue(t.getUserInfo().getEmail());
            row.createCell(3).setCellValue(t.getUserInfo().getPhoneNumber());
            row.createCell(4).setCellValue(t.getUserInfo().getGender() ? "Nam" : "Nữ");
            row.createCell(5).setCellValue(t.getDateOfBirth() != null ? t.getDateOfBirth().toString() : "");
            row.createCell(6).setCellValue(t.getSpecialty());
            row.createCell(7).setCellValue(fullAddress);
        }

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();
        return outputStream.toByteArray();
    }
    // *** KẾT THÚC SỬA ***
}