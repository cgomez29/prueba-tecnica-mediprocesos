import { ChangeDetectionStrategy, Component, input } from '@angular/core';
import { EmployeeResponse } from '@employee/interfaces/employee.interface';

@Component({
  selector: 'employee-table',
  imports: [],
  templateUrl: './employee-table.component.html',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class EmployeeTableComponent {
  employees = input.required<EmployeeResponse[]>();
}
