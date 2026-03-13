package lab.gods.minihotel.controller.view;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/login")
    public String login() {
        return "login"; // Tìm file login.html
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard() {
        return "admin/adminDashboard"; // Phải trỏ đúng vào thư mục admin/
    }

    @GetMapping("/customer/dashboard")
    public String customerDashboard() {
        return "customer/customerDashboard"; // Phải trỏ đúng vào thư mục customer/
    }
}
