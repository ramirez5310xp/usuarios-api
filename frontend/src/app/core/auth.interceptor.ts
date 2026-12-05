import { HttpInterceptorFn } from '@angular/common/http';

export const authInterceptor: HttpInterceptorFn = (request, next) => {
  const value = sessionStorage.getItem('usuarios-api-session');
  if (!value) return next(request);

  try {
    const token = (JSON.parse(value) as { accessToken?: string }).accessToken;
    if (!token) return next(request);
    return next(request.clone({ setHeaders: { Authorization: `Bearer ${token}` } }));
  } catch {
    sessionStorage.removeItem('usuarios-api-session');
    return next(request);
  }
};
