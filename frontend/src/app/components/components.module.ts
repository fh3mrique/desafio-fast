import { NgModule } from "@angular/core";
import { CommonModule } from "@angular/common";
import { AngularMaterialModule } from "../angular-material/angular-material.module";
import { WorkshopDetailsComponent } from './workshop-details/workshop-details.component';
import { FilterComponent } from './filter/filter.component';
import { AtaListComponent } from './ata-list/ata-list.component';

@NgModule({
  declarations: [
    WorkshopDetailsComponent,
    FilterComponent,
    AtaListComponent
  ],
  imports: [
    CommonModule,           // ?? ESSENCIAL (ngIf, ngFor, pipes, etc)
    AngularMaterialModule
  ],
  exports: [
    WorkshopDetailsComponent,
    FilterComponent,
    AtaListComponent
  ]
})
export class ComponentsModule {}
