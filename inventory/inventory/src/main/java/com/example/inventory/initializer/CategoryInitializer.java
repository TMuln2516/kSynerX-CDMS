package com.example.inventory.initializer;

import com.example.inventory.entity.Category;
import com.example.inventory.repository.CategoryRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class CategoryInitializer {
    CategoryRepository categoryRepository;

    public void initializeCategory() {
        if (!categoryRepository.existsByCategoryCode("CAI")) {
            categoryRepository.save(
                    Category.builder()
                            .categoryCode("CAI")
                            .categoryName("cai")
                            .build()
            );
        }
    }
}
