import { Component, EventEmitter, Input, Output } from '@angular/core';
import { AtasList } from 'src/app/data/atas-list';
import { IAta } from 'src/app/interfaces/ata/ata.interface';

@Component({
  selector: 'app-ata-list',
  templateUrl: './ata-list.component.html',
  styleUrls: ['./ata-list.component.scss']
})
export class AtaListComponent {
  @Output("ataSelected") ataSelectedEmitt = new EventEmitter<IAta>();

  displayedColumns: string[] = ['id', 'workshop', 'data', 'colaboradores'];

  @Input({required: true}) dataSource: IAta[] = [];

  onAtaSelected(ata: IAta): void {
    this.ataSelectedEmitt.emit(ata);
  }
}
