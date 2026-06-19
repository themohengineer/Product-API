package net.M7M.service.product;

import net.M7M.dataaccess.entity.product.Product;
import net.M7M.dataaccess.repository.product.ColorRepository;
import net.M7M.dataaccess.repository.product.ProductRepository;
import net.M7M.dto.product.ProductDto;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    //  نکته: میتوان برای موجودیت Color هم یک کلاس سرویس عین همین ساخت... یعنی
    //اینطور نیست که کل سرویس ها همینجا باشند
    //  private final ColorRepository colorRepository;


    private final ProductRepository repository;

    private final ModelMapper mapper;

    @Autowired
    public ProductService(ProductRepository repository,
                          ColorRepository colorRepository,
                          ModelMapper mapper) {
        this.repository = repository;
        // this.colorRepository = colorRepository;
        this.mapper = mapper;
    }
    // Final !!!!

    //The Class that does the CRUD & Logic

    public ProductDto read(Long id) {
        Product product = repository.findById(id).orElseThrow();
        return mapper.map(product, ProductDto.class);
        /* در زیر مپ کردن بصورت دستی را نوشتیم که سخت و طولانی است و
         باعث زیاد شدن کدها میشود چون باید برای هر فیلد انجام شود
        return ProductDto.builder()
                .id(product.getId())
                .brand(product.getBrand())
                .SKU(product.getSKU())
                .price(product.getPrice())
                .model(product.getModel())
                .build();
         */
    }


    //در زیر متدی مینویسیم برای مثالی از زمانی که میخواهیم بر اساس چیزی جستجو کنیم، اما
    //در JPA Repository آماده نداریم پس خودمان باید بنویسیم.
    //نه فقط برای جستجو به‌طور کلی برای وقتی که چیزی اضافه تر بخواهیم انجام دهیم
    //چون در JPA فقط findByID هست !
    //چون ممکن است نال باشد پس باید آپشنال باشد <>
    // و در اینترفیس ProductRepository  نوشته میشود.
    public ProductDto readBySKU(String sku) {
        Product product = repository.findBySKUEqualsIgnoreCase(sku).orElseThrow();
        return mapper.map(product, ProductDto.class);
    }

    public List<ProductDto> readAll() {
        //این کد یک لیست از Entityها (محصولات) را از دیتابیس می‌خواند، آن‌ها را
        // به DTO تبدیل می‌کند، و در نهایت یک لیست از DTOها برمی‌گرداند.
        return repository.findAll()
                .stream()
                .map(x -> mapper.map(x, ProductDto.class))
                .toList();
   /*
          اینم معادل کد بالا بدون لامبدا
          List<Product> products = repository.findAll();
          List<ProductDto> dtos = new ArrayList<>();
          for (Product product : products) {
          ProductDto dto = mapper.map(product, ProductDto.class);
          dtos.add(dto);
          }
          return dtos;
    */
    }

    public List<ProductDto> readByBrand(String brand) {
        return repository.findByBrandLike(brand)
                .stream()
                .map(x -> mapper.map(x, ProductDto.class))
                .toList();
    }


    public ProductDto create(ProductDto dto) throws Exception {

        //بررسی می‌کند که فیلدهای اجباری (مثل brand, model, price, SKU) null
        // یا خالی نباشند. اگر مشکلی باشد، Exception پرتاب می‌کند.
        modelValidation(dto);

        //هر id که کلاینت فرستاده باشد (حتی اگر اشتباهی فرستاده باشد) را null می‌کند. این کار
        // به Hibernate می‌گوید که این یک رکورد جدید است (نه آپدیت).
        // اگر id را null نکنی و کلاینت یک id موجود بفرستد، Hibernate
        // به جای insert، عملیات update انجام می‌دهد (و ممکن است رکورد قبلی را Overwrite کند!).
        dto.setId(null);

        //ProductDto --> Product (Entity) در زیر تبدیل
        //	 همه فیلدهای ساده کپی می‌شوند. فیلد colors در DTO وجود ندارد
        //	بنابراین در Entity مقدار null می‌گیرد
        //متد save هم در DB ثبت میکند و آن را هم برمیگرداند که
        // در متغیر زیر ذخیره میشود که حالا id هم دارد!
        Product savedData = repository.save(mapper.map(dto, Product.class));
//دوباره Entity را به DTO تبدیل میکند که ID هم دارد و به کلاینت برمیگرداند!
        return mapper.map(savedData, ProductDto.class);
    }


    public ProductDto update(Long id, ProductDto product) throws Exception {
        // ۱. اعتبارسنجی
        modelValidation(product);
        // ۲. پیدا کردن محصول موجود
        ProductDto existingProduct = read(id);
        // ۳. آپدیت فقط فیلدهای مجاز
        updateAllowedFields(existingProduct, product);
        // ۴. ذخیره
        Product savedData = repository.save(mapper.map(existingProduct, Product.class));
        return mapper.map(savedData, ProductDto.class);
    }

    private void updateAllowedFields(ProductDto existing, ProductDto newData) {
        // آپدیت فیلدهای قابل تغییر برای امنیت:
        existing.setBrand(newData.getBrand());
        existing.setSKU(newData.getSKU());
        existing.setModel(newData.getModel());
        existing.setPrice(newData.getPrice());
        // بعضی فیلدها نباید تغییر کنن
        // existing.setId(...); ❌
        // existing.setCreatedDate(...); ❌
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    //region private methods for model validation
    private static void modelValidation(ProductDto product) throws Exception {
        if (product == null)
            throw new Exception("Product is null !");
        if (product.getId() == null || product.getId() <= 0)
            throw new Exception("Product id is null !");

        if (product.getBrand() == null || product.getBrand().isEmpty())
            throw new Exception("Brand is null !");

        if (product.getModel() == null || product.getModel().isEmpty())
            throw new Exception("Model is null !");

        if (product.getSKU() == null || product.getSKU().isEmpty())
            throw new Exception("SKU is null !");

        if (product.getPrice() == null || product.getPrice() < 0)
            throw new Exception("Price is null !");
    }
    //endregion

}
