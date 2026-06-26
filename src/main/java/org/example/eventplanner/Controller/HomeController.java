package org.example.eventplanner.Controller;
import org.example.eventplanner.Model.d.CartItem;
import org.example.eventplanner.Model.d.EventDetails;
import org.example.eventplanner.Model.d.User;
import org.springframework.ui.Model;
import org.example.eventplanner.Model.d.Item;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import java.time.LocalDate;
import java.util.ArrayList;

@Controller
public class HomeController {

    String currentUser;
    ArrayList<CartItem> cart =new ArrayList<>();
    ArrayList<User> users=new ArrayList<>();

 EventDetails eventDetails;


    ArrayList<Item> list=new ArrayList<>();
    public HomeController(){
        list.add(new Item("Chicken Biryani",280,"Food"));
        list.add(new Item("Pizza",150,"Food"));
        list.add(new Item("Soft Drinks",20,"Food"));
        list.add(new Item("Mutton Biryani",320,"Food"));
        list.add(new Item("Custom Cake",750,"Food"));
        list.add(new Item("Cake ",500,"Food"));

        list.add(new Item("Cricket Kit",150,"Games"));
        list.add(new Item("Volley Ball",100,"Games"));
        list.add(new Item("Carrom",100,"Games"));

        list.add(new Item("Balloons Packet",150,"Decor"));
        list.add(new Item("Snow spray",70,"Decor"));
        list.add(new Item("Candles",50,"Decor"));


    }
    @GetMapping("/event")
    public String event(){
        return "event";
    }
    @GetMapping("/home")
    public String home(){
        return "home";
    }
    @GetMapping("/confirmOrder")
    public String hio(){
        return "confirmOrder";
    }
    @GetMapping("/login")
    public String loginpage(){
        return "login";
    }

    @GetMapping("/about")
    public String about() { return "about"; }

    @GetMapping("/menu")
    public String menu(Model model){
        int total = 0;

        for(CartItem c : cart){
            total += c.getItem().getPrice() * c.getQnty();
        }

        model.addAttribute("items", list);
        model.addAttribute("userName", currentUser);

        model.addAttribute("cartItems", cart);
        model.addAttribute("total", total);
        return "menu";
    }
    @GetMapping("/payment")
    public String payment(Model model){

        int total = 0;

        for(CartItem c : cart){
            total += c.getItem().getPrice() * c.getQnty();
        }

        double advanceAmount = total * 0.40;

        double remainingAmount = total - advanceAmount;

        model.addAttribute("total", total);
        model.addAttribute("advanceAmount", advanceAmount);
        model.addAttribute("remainingAmount", remainingAmount);

        return "payment";
    }

    @GetMapping("/contact")
        public String contact(){
            return "contact";
    }
    @GetMapping("/cart")
    public String cart(Model model) {
            int total = 0;
            for (CartItem c : cart) {
                total = total + (c.getItem().getPrice() * c.getQnty());
            }
            model.addAttribute("cartItems", cart);
            model.addAttribute("total", total);
        if(eventDetails!=null) {
            model.addAttribute("eventDate", eventDetails.getEventDate());
            model.addAttribute("deliveryDate", eventDetails.getEventDate().minusDays(2));
        }

        return "cart"; }

    @GetMapping("/register")

    public String register(){
        return "register";
    }

    @PostMapping("/confirmOrder")
    public String confirmOrder(){

        return "confirmOrder";
    }


    @PostMapping("/addCart")
    public String addCart(@RequestParam int index){
        Item selectedItem = list.get(index);

        boolean found = false;

        for (CartItem c : cart) {

            if (c.getItem().getName().equals(selectedItem.getName())) {

                c.setQnty(c.getQnty() + 1);

                found = true;

                break;
            }
        }

        if (!found) {

            CartItem cartItem = new CartItem(selectedItem, 1);

            cart.add(cartItem);
        }


        return  "redirect:/menu#item"+ --index;
    }
    @PostMapping("/removeItem")
    public String removeItem(@RequestParam int index){

        cart.remove(index);

        return "redirect:/menu";
    }

    @PostMapping("/home")
    public String hom(){
        return "home";
    }

    @PostMapping("/food")
    public String food(){
        return "food";
    }
    @PostMapping("/cart")
    public String cart(){
        return "cart";
    }

    @PostMapping("/increase")
    public String increase(@RequestParam int index) {

        CartItem item = cart.get(index);

        item.setQnty(item.getQnty() + 1);

        return "redirect:/menu";
    }

    @PostMapping("/saveEvent")
    public String event(@RequestParam String eventName,
    @RequestParam LocalDate eventDate){
    LocalDate minDate=LocalDate.now().plusDays(5);
    if(eventDate.isBefore(minDate)){
        return "redirect:/event";
    }

        eventDetails = new EventDetails(eventName, eventDate);
        LocalDate deliveryDate = eventDetails.getEventDate().minusDays(2);

        return "redirect:/menu";
    }


    @PostMapping("/decrease")
    public String decrease(@RequestParam int index) {

        CartItem item = cart.get(index);

        if (item.getQnty() > 1) {
            item.setQnty(item.getQnty() - 1);
        }

        return "redirect:/menu";
    }
    @PostMapping("/login")
    public String login(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String password,
            Model model) {
        for(User user : users){

            if(user.getEmail().equals(email)
                    && user.getPassword().equals(password)) {

                return "redirect:/home";
            }
        }
        model.addAttribute(
                "error",
                "Invalid Email or Password");
        return "login";
    }@PostMapping("/register")
    public String register(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            Model model) {

        if (email == null || email.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

            model.addAttribute(
                    "error",
                    "Email and Password are required");

            return "register";
        }

        // Check for duplicate email
        for (User userr : users) {

            if (userr.getEmail().equalsIgnoreCase(email)) {

                model.addAttribute(
                        "error",
                        "User already exists. Please Login.");

                model.addAttribute(
                        "showLogin",
                        true);

                return "register";
            }
        }

        // Add new user after checking all users
        User user = new User(name, email, password);

        users.add(user);

        currentUser = name;

        model.addAttribute(
                "success",
                "Registration Successful!");

        return "event";
    }}
