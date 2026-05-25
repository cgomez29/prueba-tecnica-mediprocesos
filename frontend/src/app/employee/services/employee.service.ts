import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { EmployeeResponse } from '@employee/interfaces/employee.interface';
import { Observable, tap } from 'rxjs';
import { environment } from '../../../environments/environment';

const baseUrl = environment.baseUrl;

@Injectable({ providedIn: 'root' })
export class EmployeeService {
  private http = inject(HttpClient);

  getEmployee(): Observable<EmployeeResponse[]> {

    return this.http
      .get<EmployeeResponse[]>(`${baseUrl}/v1/employee`)
      .pipe(tap(console.log));
  }

}
