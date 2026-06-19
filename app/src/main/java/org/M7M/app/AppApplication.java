package org.M7M.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//حواست به org در خط پایین باشه
@ComponentScan(
        basePackages =
                {
                        "org.M7M", "net.M7M"
                        //اینطوری مناسب و دقیق
                        //__________________________________________

                        /*
                        "org.*",
                        "net.*"
                        اینطوری خیلی کلی اسکن میکند که خوب نیست
                        کارایی پایین – اسپرینگ تمام پکیج‌های org.* و net.* را
                         اسکن می‌کند که شامل هزاران کلاس از کتابخانه‌های خود
                        اسپرینگ، لومبوک، جکسون و غیره می‌شود.
                         این کار زمان بوت برنامه را افزایش می‌دهد.
اسکن ناخواسته – ممکن است Beanهای سیستمی
                         (مثل org.springframework خودش) دوباره اسکن شوند و تداخل ایجاد کنند.
____________________________________________________________________________________________________

                       "org.M7M.app",
                       "net.M7M.service",
                      "net.M7M.dataaccess",
                       "net.M7M.config"
                         */
//                             اینطوری هم کاملا جزئی و دقیق !!

                }
)
@EntityScan(basePackages = {"net.M7M.dataaccess"})
@EnableJpaRepositories(basePackages = "net.M7M.dataaccess")
public class AppApplication {

    public static void main(String[] args) {

        SpringApplication.run(AppApplication.class, args);
    }

}
