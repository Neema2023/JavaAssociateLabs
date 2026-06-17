package com.assessment.lab1.comparator;

import com.assessment.lab1.model.Product;
import java.util.Comparator;

public class ProductComparator {

    public static final Comparator<Product> BY_CATEGORY_ASC_PRICE_DESC =
            Comparator.comparing(
                    Product::getCategory,
                    Comparator.nullsLast(String::compareTo)
            ).thenComparing(
                    Product::getPrice,
                    Comparator.nullsLast(Comparator.reverseOrder())
            );
}