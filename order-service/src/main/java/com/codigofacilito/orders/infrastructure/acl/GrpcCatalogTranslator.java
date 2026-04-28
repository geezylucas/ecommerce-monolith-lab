package com.codigofacilito.orders.infrastructure.acl;

import com.codigofacilito.catalog.grpc.ProductInfo;
import com.codigofacilito.catalog.grpc.ProductPriceResponse;
import com.codigofacilito.orders.domain.model.CatalogProduct;
import com.codigofacilito.orders.domain.model.Money;

/**
 * Translator: Catalog BC gRPC types → Orders BC domain model
 *
 * This is the heart of the ACL. It converts Catalog's external language
 * (gRPC-generated classes) into the Orders BC's internal language (CatalogProduct).
 *
 * If Catalog renames a proto field, adds a new field, or changes a type,
 * only this single class needs to change. The Orders domain model remains stable.
 *
 * Package-private: only CatalogServiceACL may call this translator.
 */
class GrpcCatalogTranslator {

    private GrpcCatalogTranslator() {}

    /**
     * Combines product identity/name from ProductInfo with pricing from ProductPriceResponse
     * into a single CatalogProduct value in the Orders BC language.
     */
    static CatalogProduct toCatalogProduct(ProductInfo productInfo, ProductPriceResponse priceResponse) {
        return new CatalogProduct(
                productInfo.getProductId(),
                productInfo.getName(),                   // snapshot: name at order time
                Money.of(priceResponse.getUnitPrice()),  // snapshot: price at order time
                priceResponse.getInStock(),
                Money.of(priceResponse.getTotalPrice())
        );
    }
}
