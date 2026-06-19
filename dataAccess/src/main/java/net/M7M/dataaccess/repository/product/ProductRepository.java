package net.M7M.dataaccess.repository.product;

import net.M7M.dataaccess.entity.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {


    /*
     خلاصه جادو:
         در زیر پیاده‌سازی readBySKU را داریم که به لطف JPA فقط با یک خط زیر میشود.
تو فقط اینترفیس را اعلام می‌کنی، Spring Data JPA در
 زمان اجرا کلاس پیاده‌سازی را می‌سازد،
 کوئری‌های SQL را تولید می‌کند، Connection مدیریت می‌کند،
  تراکنش‌ها را کنترل می‌کند، و نتایج را
 به Entity تبدیل می‌کند. تو فقط از متدها صدا می‌زنی!
پس درست حدس زدی – بدون حلقه و شرط کار می‌کند
 چون همه آن کدهای تکراری (که قبلاً خودت در MockData می‌نوشتی)
 توسط Spring Data JPA به صورت خودکار و بهینه نوشته می‌شوند.

 چه کسی کار را انجام می‌دهد؟

Spring Data JPA (لایه بالاتر):
در هنگام اجرای برنامه، به صورت داینامیک
 یک کلاس پیاده‌سازی برای این اینترفیس می‌سازد (با استفاده از پراکسی).
Hibernate (لایه پایین‌تر):
همان کلاس پیاده‌سازی‌ای که Spring ساخته، برای ذخیره، پیدا کردن، حذف و ...
 از Hibernate استفاده می‌کند تا دستورها SQL را تولید و روی دیتابیس اجرا کند.
JPA (استاندارد):
تضمین می‌کند که اگر روزی بخواهی Hibernate را با
 مثلاً EclipseLink عوض کنی، کدت بدون تغییر کار کند.

     */
    Optional<Product> findBySKUEqualsIgnoreCase(String sku);

    //در زیر چون میخواهیم کلمات مشابه کلمه "هدف" هم را در سرچ پیدا کنیم
    //پس مثلا کاری اضافه است و باید خودمان با کوعری بنویسیم
    // اما میتوان مثل دوتای قبلی هم نوشت فقط برای مثال است
    @Query(nativeQuery = true,
            value = "select * from product as p where p.brand" +
                    "ILIKE CONCAT('%',:brand,'%') ")
    List<Product> findByBrandLike(@Param("brand") String brand);


}
