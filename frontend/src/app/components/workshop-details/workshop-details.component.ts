import { Component, Input } from '@angular/core';
import { IAta } from 'src/app/interfaces/ata/ata.interface';

@Component({
  selector: 'app-workshop-details',
  templateUrl: './workshop-details.component.html',
  styleUrls: ['./workshop-details.component.scss']
})
export class WorkshopDetailsComponent {
  @Input() ata: IAta | null = null;
}
