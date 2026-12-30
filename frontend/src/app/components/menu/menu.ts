import { Component, OnInit, signal } from '@angular/core';
import { ProductService } from '../../services/product';
import { Product } from '../../common/product';
import { ActivatedRoute, RouterLink } from '@angular/router';
import { CategoryService } from '../../services/category';
import { Category } from '../../common/category';

@Component({
  selector: 'app-menu',
  imports: [RouterLink],
  templateUrl: './menu.html',
  styleUrl: './menu.css',
})
export class Menu implements OnInit {

  products = signal<Product[]>([]);
  categories = signal<Category[]>([]);
  categoryId: number = 1;

  constructor(private productService: ProductService, private categoryService: CategoryService, private route: ActivatedRoute
  ) { }

  ngOnInit(): void {

  this.route.paramMap.subscribe(params => {

      const categoryId = params.get('categoryId');

      console.log('Selected category:', categoryId);

      if (categoryId) {
        this.listProducts(Number(categoryId));
      } else {
        this.listProducts();
      }
    });

    this.listCategories();
  }


listProducts(categoryId?: number) {
    this.productService.getProducts(categoryId).subscribe({
        next: (response) => {
            const products = response.map((item: any) => {
                const id = Number(
                    item._links.self.href.split('/').pop()
                );

                return new Product(
                    id,
                    item.productName,
                    item.productImage,
                    item.productImageAlt,
                    item.productDescription,
                    item.productPrice,
                    item.category,
                    new Date(item.createdDate),
                    new Date(item.updatedDate)
                );
            });

            this.products.set(products);
        },
        error: (error) => console.error(
            'Failed to load products:', error
        )
    });
}

  listCategories() {
    this.categoryService.getCategories().subscribe({
      next: (response) => {
        const categories = response.map((item: any) => {
          const id = Number(item._links.self.href.split('/').pop());

          return new Category(id, item.categoryType);
        });

        this.categories.set(categories);
        console.log('Mapped categories:', categories);
      },
      error: (error) => console.error('Failed to load categories:', error)
    });
  }
}
