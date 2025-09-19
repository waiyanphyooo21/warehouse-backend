//package com.pearl.warehouse.mapper;
//
//import com.pearl.warehouse.dto.input.ProductInput;
//import com.pearl.warehouse.model.Product;
//import org.mapstruct.Mapper;
//
//@Mapper(componentModel = "spring")
//public interface ProductMapper {
//    Product toEntity(ProductInput dto);
//}

package com.pearl.warehouse.mapper;

import com.pearl.warehouse.dto.ProductDto;
import com.pearl.warehouse.dto.input.ProductInput;
import com.pearl.warehouse.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    // Convert Input → Entity
    @Mapping(target = "category.id", source = "categoryId")
    Product toEntity(ProductInput dto);

    // Convert Entity → Dto
    @Mapping(target = "id", source = "productId")
    @Mapping(target = "productName", source = "productName")
    @Mapping(target = "code", source = "code")
    @Mapping(target = "categoryId", source = "category.id")
    ProductDto toDto(Product entity);
}
