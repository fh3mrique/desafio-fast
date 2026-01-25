import { Component } from '@angular/core';
import { IWorkshop } from 'src/app/interfaces/ata/workshop.interface';

export interface AtaListItem {
  id: number;
  workshop: string;
  data: string;
  colaboradores: number;
}

@Component({
  selector: 'app-ata-list',
  templateUrl: './ata-list.component.html',
  styleUrls: ['./ata-list.component.scss']
})
export class AtaListComponent {

  displayedColumns: string[] = [
    'id',
    'workshop',
    'data',
    'colaboradores'
  ];

  dataSource: AtaListItem[] = [
    {
      id: 1,
      workshop: 'Clean Code na Prática',
      data: '16/01/2025',
      colaboradores: 3
    },
    {
      id: 2,
      workshop: 'Arquitetura Hexagonal',
      data: '20/01/2025',
      colaboradores: 5
    },
    {
      id: 3,
      workshop: 'Spring Boot Avançado',
      data: '25/01/2025',
      colaboradores: 4
    }
  ];

  onWorkshopSelected(Workshop: IWorkshop): void {
      console.log('Workshop selecionado:', Workshop);
  }

}
