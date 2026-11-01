import { Component, OnInit, signal } from '@angular/core';
import { ProductService } from '../../services/product';
import { Product } from '../../common/product';

@Component({
  selector: 'app-menu-item',
  imports: [],
  templateUrl: './menu-item.html',
  styleUrl: './menu-item.css',
})
export class MenuItem implements OnInit {

  products = signal<Product[]>([]);

  constructor(private productService: ProductService) { }

  ngOnInit(): void {
    this.listProducts();
  }

  listProducts() {
  this.productService.getProducts().subscribe({
  next: (response) => {
    const products = response.map((item: any) => {
      const id = Number(item._links.self.href.split('/').pop());

      return new Product(
        id,
        item.productName,
        item.productImage,
        item.productImageAlt,
        item.productDescription,
        item.productPrice,
        new Date(item.createdDate),
        new Date(item.updatedDate)
      );
    });

    this.products.set(products);

    console.log('Mapped products:', this.products());
    console.log('Product 1:', this.products()[0]);
    console.log('Product 2:', this.products()[1]);
    console.log('Product 3:', this.products()[2]);
    console.log('Product 4:', this.products()[3]);
    console.log('Product 5:', this.products()[4]);
  },
  error: (error) => {
    console.error('Failed to load products:', error);
  }
});

  }
}