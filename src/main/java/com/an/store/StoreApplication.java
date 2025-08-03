package com.an.store;


import com.an.store.repositories.UserRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);

        var respository = context.getBean(UserRepository.class);
        respository.deleteById(2L);

//        var user = User.builder()
//                .name("An")
//                .email("an@gmail.com")
//                .password("password")
//                .build();
//        respository.save(user);



//        var user = User.builder()
//                .name("An")
//                .password("123456")
//                .email("An@")
//                .build();
//
//        user.addTag("tag1");
//        var profile = Profile.builder()
//                .bio("bio))")
//                .build();
//        user.setProfile(profile);
//        profile.setUser(user);
//        System.out.println(user);
//
//        var product = Product.builder()
//                .name("Iphone x")
//                .price(new BigDecimal("12345.67"))
//                .build();
//        var category = Category.builder()
//                        .name("Iphone")
//                        .build();
//        category.addProduct(product);
//        System.out.println(product);

//        var address = Address.builder()
//                .street("street")
//                .city("city")
//                .state("state")
//                .zip("zip")
//                .build();
//        user.addAddress(address);
//        System.out.println(user);

//        ConfigurableApplicationContext context = SpringApplication.run(StoreApplication.class, args);
//        var orderService = context.getBean(OrderService.class);
//        orderService.placeOrder();
//
//        var resource = context.getBean(HeavyResource.class);
//
//        var userService = context.getBean(UserService.class);
//        userService.registerUser(new User(1L, "an@gmail.com", "2004", "An"));
////        userService.registerUser(new User(1L, "an@gmail.com", "2004", "An"));
//
//        context.close();

//        var orderService = new OrderService(new StripePaymentService());
////        orderService.setPaymentService(new StripePaymentService());
//        orderService.placeOrder();
//
//        var orderService2 = new OrderService(new PayPalPaymentService());
//        orderService2.placeOrder();
    }

}
