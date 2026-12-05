import { ChangeDetectorRef, Component, OnInit, inject } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { CurrencyPipe } from '@angular/common';
import { Router } from '@angular/router';
import { ApiResponse } from '../core/api-response';
import { AuthService } from '../auth/auth.service';
import { Producto, ProductoPayload, ProductoService } from './producto.service';

@Component({
  selector: 'app-productos',
  imports: [ReactiveFormsModule, CurrencyPipe],
  templateUrl: './productos.component.html',
  styleUrl: './productos.component.css',
})
export class ProductosComponent implements OnInit {
  private readonly productsApi = inject(ProductoService);
  private readonly changeDetector = inject(ChangeDetectorRef);
  readonly auth = inject(AuthService);
  private readonly router = inject(Router);

  products: Producto[] = [];
  search = '';
  errorMessage = '';
  successMessage = '';
  loading = false;
  editingId: number | null = null;

  readonly form = new FormGroup({
    nombre: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(100)] }),
    descripcion: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(500)] }),
    precio: new FormControl(0, { nonNullable: true, validators: [Validators.required, Validators.min(0.01)] }),
    stock: new FormControl(0, { nonNullable: true, validators: [Validators.required, Validators.min(0)] }),
    tipoProducto: new FormControl('', { nonNullable: true, validators: [Validators.required, Validators.maxLength(50)] }),
  });

  ngOnInit(): void {
    this.loadProducts();
  }

  get isAdmin(): boolean {
    return this.auth.role === 'ADMIN';
  }

  get filteredProducts(): Producto[] {
    const query = this.search.trim().toLocaleLowerCase();
    if (!query) return this.products;
    return this.products.filter((product) =>
      `${product.nombre} ${product.descripcion} ${product.tipoProducto}`.toLocaleLowerCase().includes(query),
    );
  }

  /** Recupera productos protegidos por el token de sesión. */
  loadProducts(): void {
    this.loading = true;
    this.productsApi.list().subscribe({
      next: (response: ApiResponse<Producto[]>) => {
        this.products = response.data ?? [];
        this.loading = false;
        this.changeDetector.markForCheck();
      },
      error: (error: { error?: { message?: string } }) => {
        this.loading = false;
        this.errorMessage = error.error?.message ?? 'No se pudieron cargar los productos.';
        this.changeDetector.markForCheck();
      },
    });
  }

  /** Guarda un producto nuevo o los cambios del producto seleccionado. */
  saveProduct(): void {
    this.errorMessage = '';
    this.successMessage = '';
    if (!this.isAdmin) return;
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const payload: ProductoPayload = this.form.getRawValue();
    const editingId = this.editingId;
    const isCreating = editingId === null;
    const operation = editingId === null
      ? this.productsApi.create(payload)
      : this.productsApi.update(editingId, payload);

    operation.subscribe({
      next: (response: ApiResponse<Producto>) => {
        this.successMessage = response.message;
        if (isCreating) this.search = '';
        this.products = isCreating
          ? [response.data, ...this.products]
          : this.products.map((product) => product.id === response.data.id ? response.data : product);
        this.cancelEdit();
        this.changeDetector.markForCheck();
      },
      error: (error: { error?: { message?: string } }) => {
        this.errorMessage = error.error?.message ?? 'No se pudo guardar el producto.';
        this.changeDetector.markForCheck();
      },
    });
  }

  /** Carga los datos de un producto en el formulario. */
  edit(product: Producto): void {
    this.editingId = product.id;
    this.form.setValue({
      nombre: product.nombre,
      descripcion: product.descripcion,
      precio: product.precio,
      stock: product.stock,
      tipoProducto: product.tipoProducto,
    });
    window.scrollTo({ top: 0, behavior: 'smooth' });
  }

  /** Elimina un producto después de confirmar la acción. */
  delete(product: Producto): void {
    if (!this.isAdmin || !window.confirm(`¿Eliminar “${product.nombre}”?`)) return;
    this.productsApi.delete(product.id).subscribe({
      next: (response: ApiResponse<void>) => {
        this.successMessage = response.message;
        this.products = this.products.filter((item) => item.id !== product.id);
        this.changeDetector.markForCheck();
      },
      error: (error: { error?: { message?: string } }) => {
        this.errorMessage = error.error?.message ?? 'No se pudo eliminar el producto.';
        this.changeDetector.markForCheck();
      },
    });
  }

  /** Limpia el formulario y cierra el modo de edición. */
  cancelEdit(): void {
    this.editingId = null;
    this.form.reset({ nombre: '', descripcion: '', precio: 0, stock: 0, tipoProducto: '' });
  }

  /** Cierra la sesión local y vuelve al login. */
  logout(): void {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
}
