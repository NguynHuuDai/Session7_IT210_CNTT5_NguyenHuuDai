/*
*
*
* Phần 1 - Phân tích logic (Giải thích lỗi Data Binding)

Tại sao Tên cửa hàng lại bị null?

Giải thích: Trong Spring MVC, cơ chế Data Binding hoạt động dựa trên nguyên tắc khớp tên (Name Matching). Thuộc tính name của thẻ <input> trong form HTML bắt buộc phải giống y hệt tên thuộc tính (field) được khai báo trong class POJO RestaurantProfile.

Nguyên nhân lỗi: Fresher đã đặt sai tên thuộc tính name trong HTML (ví dụ: POJO là private String name; nhưng HTML lại viết là <input name="storeName" />). Do tên không khớp, Spring không thể tìm thấy hàm setter tương ứng để gán giá trị, kết quả là thuộc tính này bị bỏ qua và nhận giá trị mặc định của Object là null.

Tại sao ô checkbox trạng thái Active kiểu boolean lại không hoạt động đúng?

Giải thích: Đặc thù của thẻ <input type="checkbox"> trong HTML thuần là: Khi được tích chọn, nó sẽ gửi lên server một chuỗi (thường là "on" hoặc "true"). Nhưng khi không được tích, nó hoàn toàn không gửi bất kỳ dữ liệu nào trong HTTP Request.

Nguyên nhân lỗi: Khi người dùng bỏ tích (muốn set là false), server không nhận được tham số active. Spring Data Binding sẽ không biết cập nhật trường boolean này ra sao (nó có thể giữ nguyên giá trị cũ hoặc báo lỗi type mismatch do không parse được). Để giải quyết, Spring cần một thẻ <input type="hidden"> đi kèm để gửi giá trị mặc định (false) trong trường hợp checkbox không được chọn.
* */


package re.bt1_session7.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.bt1_session7.Model.RestaurantProfile;

@Controller
@RequestMapping("/restaurant")
public class RestaurantController {

    @GetMapping("/profile")
    public String showForm(Model model) {
        model.addAttribute("restaurantProfile", new RestaurantProfile());
        return "profile"; // → WEB-INF/views/profile.jsp
    }

    @PostMapping("/update")
    public String update(@ModelAttribute RestaurantProfile restaurantProfile, Model model) {

        System.out.println(restaurantProfile.getName());
        System.out.println(restaurantProfile.getPhone());
        System.out.println(restaurantProfile.isActive());

        model.addAttribute("restaurantProfile", restaurantProfile);
        model.addAttribute("message", "Update success!");

        return "profile";
    }
}