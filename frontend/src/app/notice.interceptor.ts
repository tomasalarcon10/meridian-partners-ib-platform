import { HttpErrorResponse, HttpInterceptorFn, HttpResponse } from '@angular/common/http';
import { inject } from '@angular/core';
import { catchError, tap, throwError } from 'rxjs';
import { ToastService } from './toast.service';

/** Shows a notice for every successful change and every error the API returns (business rules included). */
export const noticeInterceptor: HttpInterceptorFn = (req, next) => {
  const toast = inject(ToastService);
  return next(req).pipe(
    tap(ev => {
      if (ev instanceof HttpResponse && req.method !== 'GET') toast.show(req.method === 'DELETE' ? 'Registro eliminado' : 'Cambios guardados', 'success');
    }),
    catchError((err: HttpErrorResponse) => {
      const msg = err.status === 0 ? 'No hay conexión con el servidor' : (err.error?.mensaje ?? `Error ${err.status}`);
      toast.show(msg, 'danger');
      return throwError(() => err);
    })
  );
};
