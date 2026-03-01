package com.demo.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.demo.entity.Admin;
import com.demo.entity.Order;
import com.demo.entity.Product;
import com.demo.entity.User;
import com.demo.service.AdminService;
import com.demo.service.OrderService;
import com.demo.service.ProductService;
import com.demo.service.UserService;

@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private ProductService productService;

    // ================= ADMIN LOGIN =================

    // ✅ CHANGED GET → POST (VERY IMPORTANT)
    @PostMapping("/admin/verify/credentials")
    public String verifyCredentials(Admin admin, Model model) {

        boolean valid = adminService.verifyCredentials(
                admin.getEmail(),
                admin.getPassword());

        if (valid) {
            return "redirect:/admin/home";
        }

        model.addAttribute("error", "Invalid email or password");
        return "Login";
    }

    // ================= ADMIN HOME =================

    @GetMapping("/admin/home")
    public String adminHomePage(Model model) {

        model.addAttribute("adminList", adminService.getAllAdmin());
        model.addAttribute("userList", userService.getAllUser());
        model.addAttribute("orderList", orderService.getAllOrder());
        model.addAttribute("productList", productService.getAllProduct());

        return "AdminHomePage";
    }

    // ================= ADMIN CRUD =================

    @PostMapping("/add/admin")
    public String createAdmin(Admin admin) {
        adminService.createUser(admin);
        return "redirect:/admin/home";
    }

    @GetMapping("/update/admin/{id}")
    public String update(@PathVariable("id") Long id, Model model) {
        model.addAttribute("admin", adminService.getAdminById(id));
        return "UpdateAdmin";
    }

    @PostMapping("/update/admin")
    public String updateAdmin(Admin admin) {
        adminService.updateAdmin(admin);
        return "redirect:/admin/home";
    }

    @GetMapping("/delete/admin/{id}")
    public String deleteAdmin(@PathVariable Long id) {
        adminService.deleteAdmin(id);
        return "redirect:/admin/home";
    }

    // ================= USER HOME =================

    @GetMapping("/user/home")
    public String userHome(
            @RequestParam("userId") Long userId,
            @RequestParam(value="error", required=false) String error,
            @RequestParam(value="messageSuccess", required=false) String messageSuccess,
            Model model) {

        User user = userService.getUserById(userId);

        model.addAttribute("ordersList",
                orderService.findOrdersByUser(user));

        model.addAttribute("userId", userId);

        if(error != null)
            model.addAttribute("error", error);

        if(messageSuccess != null)
            model.addAttribute("messageSuccess", messageSuccess);

        return "BuyProductPage";
    }

    // ================= USER LOGIN =================

    @PostMapping("/user/login")
    public String userLogin(User user,
                            RedirectAttributes redirectAttributes) {

        if (userService.verifyCredentials(
                user.getEmail(),
                user.getPassword())) {

            user = userService.findUserByEmail(user.getEmail());

            // send userId safely
            redirectAttributes.addAttribute("userId", user.getId());

            return "redirect:/user/home";
        }

        redirectAttributes.addAttribute("error",
                "Invalid email or password");

        return "redirect:/login";
    }



    // ================= PRODUCT SEARCH =================

    @PostMapping("/product/search")
    public String productSearch(String name,
                                Long userId,
                                Model model) {

        Product product = productService.findProductByName(name);
        User user = userService.getUserById(userId);

        model.addAttribute("ordersList",
                orderService.findOrdersByUser(user));

        model.addAttribute("userId", userId);

        if(product != null){
            model.addAttribute("product", product);
        } else {
            model.addAttribute("messageError",
                    "Product not found");
        }

        return "BuyProductPage";
    }


    // ================= PLACE ORDER =================

    @PostMapping("/place/order")
    public String placeOrder(Order order,
                             Long userId,
                             Long productId,
                             RedirectAttributes redirectAttributes) {

        Product product = productService.getProductById(productId);

        order.setProduct(product); // ✅ SAVE PRODUCT

        order.setPrice(product.getPrice());

        double totalAmount =
                product.getPrice() * order.getQuantity();

        order.setAmount(totalAmount);
        order.setDate(new java.sql.Date(System.currentTimeMillis()));

        User user = userService.getUserById(userId);
        order.setUser(user);

        orderService.createOrder(order);

        redirectAttributes.addAttribute("userId", userId);

        return "redirect:/user/home";
    }
}
