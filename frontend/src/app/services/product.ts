
import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { map, Observable } from 'rxjs';
import { Product } from '../common/product';

@Injectable({
  providedIn: 'root',
})
export class ProductService {

  baseUrl: string = 'http://localhost:8080/api/products';

  constructor(private httpClient: HttpClient) {}

  // Get all products or filter by category
  getProducts(categoryId?: number): Observable<Product[]> {

    if (categoryId !== undefined) {

      const url = `${this.baseUrl}/search/findByCategory_CategoryId`;

      const params = new HttpParams()
        .set('categoryId', categoryId.toString())
        .set('page', '0')
        .set('size', '100');

      console.log('Category URL:', url);
      console.log('Category ID:', categoryId);

      return this.httpClient.get<GetResponse>(url, { params }).pipe(
        map(response => response._embedded.products)
      );

    } else {

      const params = new HttpParams()
        .set('page', '0')
        .set('size', '100');

      return this.httpClient.get<GetResponse>(this.baseUrl, { params }).pipe(
        map(response => response._embedded.products)
      );
    }
  }
}

interface GetResponse {
  _embedded: {
    products: Product[];
  };
  page: {
    number: number;
    size: number;
    totalElements: number;
    totalPages: number;
  };
}
