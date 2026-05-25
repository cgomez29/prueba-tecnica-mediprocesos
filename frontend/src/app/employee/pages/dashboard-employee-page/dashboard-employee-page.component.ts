import { ChangeDetectionStrategy, Component, inject } from '@angular/core';
import { rxResource } from '@angular/core/rxjs-interop';
import { EmployeeTableComponent } from '@employee/components/employee-table/employee-table.component';
import { EmployeeService } from '@employee/services/employee.service';

@Component({
  selector: 'app-dashboard-employee-page',
  imports: [EmployeeTableComponent],
  templateUrl: './dashboard-employee-page.component.html',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class DashboardEmployeePageComponent {
  employeesService = inject(EmployeeService);

  employeesResource = rxResource({
    stream: () => this.employeesService.getEmployee(),
  });
}
