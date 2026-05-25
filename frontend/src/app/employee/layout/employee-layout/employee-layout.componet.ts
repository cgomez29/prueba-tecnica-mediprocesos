import { ChangeDetectionStrategy, Component } from '@angular/core';
import { EmployeeNavbarComponent } from "@employee/components/employee-navbar/employee-navbar.component";
import { RouterOutlet } from "@angular/router";

@Component({
  selector: 'aemployee-layout',
  imports: [EmployeeNavbarComponent, RouterOutlet],
  templateUrl: './employee-layout.componet.html',
  changeDetection: ChangeDetectionStrategy.OnPush,
})
export class EmployeeLayoutComponet {}
