import { Routes } from '@angular/router';
import { EmployeeLayoutComponet } from './layout/employee-layout/employee-layout.componet';
import { DashboardEmployeePageComponent } from './pages/dashboard-employee-page/dashboard-employee-page.component';

export const authRoutes: Routes = [
  {
    path: '',
    component: EmployeeLayoutComponet,
    children: [
      {
        path: 'employee',
        component: DashboardEmployeePageComponent,
      },
      {
        path: '**',
        redirectTo: 'employee',
      },
    ],
  },
];

export default authRoutes;
