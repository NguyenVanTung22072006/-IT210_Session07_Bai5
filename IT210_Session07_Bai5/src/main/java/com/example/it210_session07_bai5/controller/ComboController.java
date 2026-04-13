package com.example.it210_session07_bai5.controller;

import com.example.it210_session07_bai5.model.Combo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.util.*;

@Controller
@RequestMapping("/combo")
public class ComboController {
    private static List<Combo> comboList = new ArrayList<>();
    @GetMapping("/add")
    public String showForm() {
        return "combo-add";
    }
    @PostMapping("/add")
    public String addCombo(
            @RequestParam String name,
            @RequestParam("items") List<String> itemList,
            @RequestParam("banner") MultipartFile file
    ) {
        if (itemList == null || itemList.size() < 2) {
            System.out.println("Combo phải có ít nhất 2 món");
            return "error";
        }
        try {
            String uploadDir = "C:/RikkeiFood_Temp/";
            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File dest = new File(uploadDir + fileName);
            file.transferTo(dest);
            Combo combo = new Combo(name, itemList, dest.getAbsolutePath());
            comboList.add(combo);
            System.out.println("Combo:");
            System.out.println("{");
            System.out.println("  name: " + name);
            System.out.println("  items: " + itemList);
            System.out.println("  banner: " + dest.getAbsolutePath());
            System.out.println("}");

        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
        return "success";
    }
}