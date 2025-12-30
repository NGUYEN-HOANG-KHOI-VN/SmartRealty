package Controller;

import Entities.Users;
import Session.UsersFacade;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.Date;

@Named(value = "userBean")
@SessionScoped
public class UserBean implements Serializable {

    @EJB
    private UsersFacade usersFacade;

    // Đối tượng lưu trữ người dùng đang đăng nhập
    private Users currentUser;

    // Thông tin đăng nhập & đăng ký cơ bản
    private String email;
    private String password;
    private String fullName;
    private String role;
    private Date dateOfBirth;

    // Thông tin chi tiết (Dùng cho cả Đăng ký và Chỉnh sửa hồ sơ)
    private String phone;
    private String companyName;
    private String website;
    private String workingHours;
    private Integer experienceYears;
    private String bio;
    private String facebookUrl;
    private String zaloNumber;

    // ================= 1. ĐĂNG NHẬP (LOGIN) =================
    public String login() {
        currentUser = usersFacade.login(email, password);
        
        if (currentUser != null) {
            // Đổ dữ liệu từ thực thể (Entity) vào các thuộc tính của Bean 
            // để sẵn sàng cho việc hiển thị hoặc chỉnh sửa
            syncBeanWithCurrentUser();
            
            if ("ADMIN".equalsIgnoreCase(currentUser.getRole())) {
                return "/admin/dashboard?faces-redirect=true";
            }
            return "/index?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lỗi!", "Email hoặc mật khẩu không chính xác."));
            return null;
        }
    }

    // ================= 2. ĐĂNG KÝ (REGISTER) =================
    public String register() {
        if (usersFacade.checkEmailExists(email)) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_WARN, "Lỗi!", "Email này đã được đăng ký."));
            return null;
        }

        Users newUser = new Users();
        newUser.setFullName(fullName);
        newUser.setEmail(email);
        newUser.setPasswordHash(password); // Lưu ý: thực tế nên mã hóa password trước khi set
        newUser.setRole(this.role); 
        newUser.setDateOfBirth(dateOfBirth);
        newUser.setCreatedAt(new Date());
        newUser.setIsActive(true);
        

        // Gán các thông tin chi tiết từ form đăng ký
        newUser.setPhone(phone);
        newUser.setCompanyName(companyName);
        newUser.setWebsite(website);
        newUser.setWorkingHours(workingHours);
        newUser.setExperienceYears(experienceYears != null ? experienceYears : 0);
        newUser.setBio(bio);
        newUser.setFacebookUrl(facebookUrl);
        newUser.setZaloNumber(zaloNumber);

        try {
            usersFacade.create(newUser);
            clearForm();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Thành công!", "Tài khoản đã được tạo."));
            return "/login?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Lỗi hệ thống", "Không thể hoàn tất đăng ký."));
            return null;
        }
    }

    // ================= 3. CẬP NHẬT HỒ SƠ (UPDATE PROFILE) =================
    public String updateProfile() {
        if (currentUser == null) return "/login?faces-redirect=true";

        try {
            // Cập nhật dữ liệu mới từ các ô nhập liệu vào đối tượng currentUser
            currentUser.setFullName(this.fullName);
            currentUser.setPhone(this.phone);
            currentUser.setDateOfBirth(this.dateOfBirth);
            currentUser.setCompanyName(this.companyName);
            currentUser.setWebsite(this.website);
            currentUser.setWorkingHours(this.workingHours);
            currentUser.setExperienceYears(this.experienceYears);
            currentUser.setBio(this.bio);
            currentUser.setFacebookUrl(this.facebookUrl);
            currentUser.setZaloNumber(this.zaloNumber);

            usersFacade.edit(currentUser);
            
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_INFO, "Thành công", "Hồ sơ đã được cập nhật."));
            return "/profile?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Thất bại", "Không thể lưu thay đổi."));
            return null;
        }
    }

    // ================= 4. ĐĂNG XUẤT (LOGOUT) =================
    public String logout() {
        currentUser = null;
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/login?faces-redirect=true";
    }

    // ================= HÀM HỖ TRỢ (HELPER METHODS) =================
    
    private void syncBeanWithCurrentUser() {
        if (currentUser != null) {
            this.fullName = currentUser.getFullName();
            this.email = currentUser.getEmail();
            this.dateOfBirth = currentUser.getDateOfBirth();
            this.phone = currentUser.getPhone();
            this.companyName = currentUser.getCompanyName();
            this.website = currentUser.getWebsite();
            this.workingHours = currentUser.getWorkingHours();
            this.experienceYears = currentUser.getExperienceYears();
            this.bio = currentUser.getBio();
            this.facebookUrl = currentUser.getFacebookUrl();
            this.zaloNumber = currentUser.getZaloNumber();
        }
    }

    private void clearForm() {
        this.email = null;
        this.password = null;
        this.fullName = null;
        this.phone = null;
        this.companyName = null;
        this.bio = null;
        this.dateOfBirth = null;
        this.experienceYears = null;
    }

    public String goToDashboard() {
        if (currentUser == null) return "/login?faces-redirect=true";
        String r = currentUser.getRole();
        if ("ADMIN".equalsIgnoreCase(r)) return "/admin/dashboard?faces-redirect=true";
        if ("AGENT".equalsIgnoreCase(r)) return "/agent/dashboard?faces-redirect=true";
        if ("ENTERPRISE".equalsIgnoreCase(r)) return "/enterprise/dashboard?faces-redirect=true";
        return "/index?faces-redirect=true";
    }

    public boolean isManagerRole() {
        if (currentUser == null) return false;
        String r = currentUser.getRole();
        return "ADMIN".equalsIgnoreCase(r) || "AGENT".equalsIgnoreCase(r) || "ENTERPRISE".equalsIgnoreCase(r);
    }

    // ================= GETTER / SETTER =================
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Users getCurrentUser() { return currentUser; }
    public void setCurrentUser(Users currentUser) { this.currentUser = currentUser; }

    public Date getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Date dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public String getWorkingHours() { return workingHours; }
    public void setWorkingHours(String workingHours) { this.workingHours = workingHours; }

    public Integer getExperienceYears() { return experienceYears; }
    public void setExperienceYears(Integer experienceYears) { this.experienceYears = experienceYears; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getFacebookUrl() { return facebookUrl; }
    public void setFacebookUrl(String facebookUrl) { this.facebookUrl = facebookUrl; }

    public String getZaloNumber() { return zaloNumber; }
    public void setZaloNumber(String zaloNumber) { this.zaloNumber = zaloNumber; }
}