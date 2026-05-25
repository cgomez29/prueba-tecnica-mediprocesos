import { ChangeDetectionStrategy, Component } from '@angular/core';

@Component({
  selector: 'employee-navbar',
  imports: [],
  templateUrl: './employee-navbar.component.html',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class EmployeeNavbarComponent {}
