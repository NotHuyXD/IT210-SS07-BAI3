package com.rikkeifood.controller;

import com.rikkeifood.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();

    @ModelAttribute("categories")
    public List<String> categories() {
        return Arrays.asList("Khai vị", "Món chính", "Tráng miệng", "Đồ uống");
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("food", new Food());
        return "food-add";
    }

    @PostMapping("/add")
    public String processAddFood(
            @ModelAttribute("food") Food food,
            @RequestParam("image") MultipartFile file,
            Model model) {

        if (food.getPrice() < 0) {
            model.addAttribute("error", "Giá tiền không được nhỏ hơn 0!");
            return "food-add";
        }

        if (file.isEmpty()) {
            model.addAttribute("error", "Vui lòng đính kèm hình ảnh món ăn!");
            return "food-add";
        }

        String fileName = file.getOriginalFilename();
        if (fileName != null && !fileName.toLowerCase().matches(".*\\.(jpg|png|jpeg)$")) {
            model.addAttribute("error", "Định dạng file không hợp lệ. Chỉ chấp nhận .jpg, .png, .jpeg!");
            return "food-add";
        }

        try {

            String uploadDirPath = "C:/RikkeiFood_Temp/";
            File uploadDir = new File(uploadDirPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File destinationFile = new File(uploadDir, fileName);
            file.transferTo(destinationFile);

            food.setImageFileName(fileName);

        } catch (IOException e) {
            model.addAttribute("error", "Lỗi trong quá trình lưu file lên Server: " + e.getMessage());
            return "food-add";
        }

        foodList.add(food);

        System.out.println("========== THÔNG BÁO HỆ THỐNG ==========");
        System.out.println("-> Đã thêm thành công món: " + food.getName() + " (" + food.getCategory() + ")");
        System.out.println("-> Giá bán: " + food.getPrice());
        System.out.println("-> File đính kèm: " + food.getImageFileName());
        System.out.println("-> TỔNG SỐ MÓN TRONG MENU HIỆN TẠI: " + foodList.size());
        System.out.println("========================================");

        model.addAttribute("success", "Thêm món ăn thành công!");
        model.addAttribute("food", new Food());
        return "food-add";
    }
}