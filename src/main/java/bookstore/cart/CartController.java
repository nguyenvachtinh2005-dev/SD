
package bookstore.cart;

import bookstore.catalog.Catalog;
import bookstore.order.OrderService;
import bookstore.user.UserService;

import jakarta.servlet.http.HttpSession;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CartController {

    private final Catalog catalog;
    private final OrderService orders;
    private final UserService users;

    public CartController(
            Catalog catalog,
            OrderService orders,
            UserService users) {

        this.catalog = catalog;
        this.orders = orders;
        this.users = users;
    }

    private Cart cart(HttpSession session) {

        Cart c = (Cart) session.getAttribute("cart");

        if (c == null) {
            c = new Cart();
            session.setAttribute("cart", c);
        }

        return c;
    }

    @GetMapping("/cart")
    public String view(HttpSession session, Model model) {

        model.addAttribute("cart", cart(session));

        return "cart";
    }

    @PostMapping("/cart/add")
    public String add(
            @RequestParam("id") long id,
            @RequestParam("quantity") int quantity,
            HttpSession session,
            RedirectAttributes flash) {

        try {

            cart(session).addBook(
                    catalog.findById(id),
                    quantity
            );

            flash.addFlashAttribute(
                    "message",
                    "Thêm sách vào giỏ hàng thành công!"
            );

            System.out.println(
                    "Đã thêm sách ID: " + id
                    + " - Số lượng: " + quantity
            );

        } catch (IllegalArgumentException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/cart";
    }

    @PostMapping("/cart/update")
    public String update(
            @RequestParam("id") long id,
            @RequestParam("quantity") int quantity,
            HttpSession session,
            RedirectAttributes flash) {

        try {

            cart(session).update(
                    catalog.findById(id),
                    quantity
            );

        } catch (IllegalArgumentException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );
        }

        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String remove(
            @RequestParam("id") long id,
            HttpSession session) {

        cart(session).removeBook(id);

        return "redirect:/cart";
    }

    @PostMapping("/orders")
    public String checkout(
            HttpSession session,
            Principal principal,
            Model model,
            RedirectAttributes flash) {

        try {

            var order = orders.placeOrder(
                    users.find(principal.getName()),
                    cart(session)
            );

            cart(session).clear();

            model.addAttribute("order", order);

            return "success";

        } catch (IllegalArgumentException e) {

            flash.addFlashAttribute(
                    "error",
                    e.getMessage()
            );

            return "redirect:/cart";
        }
    }
}
