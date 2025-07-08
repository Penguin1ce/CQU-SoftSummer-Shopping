package com.example.controller.pages;

import com.example.entity.Account;
import com.example.entity.OrderShipping;
import com.example.service.OrderShippingService;
import com.example.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Slf4j
@Controller
public class OrderShippingController {

    @Autowired
    private OrderShippingService orderShippingService;

    @Autowired
    private UserService userService;

    /**
     * 显示编辑收货信息页面
     */
    @GetMapping("/edit")
    public String editShipping(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());
        if (account == null) return "redirect:/login";

        OrderShipping shipping = orderShippingService.findByAid((long) account.getAid());
        if (shipping == null) {
            shipping = new OrderShipping();
        }
        log.info(String.valueOf(shipping));
        model.addAttribute("orderShipping", shipping);
        return "profile";
    }

    /**
     * 提交更新收货信息
     */
    @PostMapping("/update")
    public String updateShipping(@ModelAttribute OrderShipping orderShipping, @AuthenticationPrincipal UserDetails userDetails) {
        Account account = userService.findByEmail(userDetails.getUsername());
        if (account == null) return "redirect:/login";

        orderShipping.setAid(account.getAid());
        orderShippingService.updateByAid(orderShipping);

        return "redirect:/edit?updated=true"; // 页面可识别参数显示弹窗
    }
}
