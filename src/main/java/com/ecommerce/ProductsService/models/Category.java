package com.ecommerce.ProductsService.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name="categories",
        uniqueConstraints={@UniqueConstraint(name="uk_category_name",columnNames = "name")}
)
public class Category extends  Base{
    private String name;
    private String description;
}
