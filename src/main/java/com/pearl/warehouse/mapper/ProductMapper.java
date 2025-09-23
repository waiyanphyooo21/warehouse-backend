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
    @Mapping(source = "productId", target = "productId")  // map entity.productId → dto.productId
    @Mapping(source = "productName", target = "productName")
    @Mapping(source = "code", target = "code")
    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product entity);
}
