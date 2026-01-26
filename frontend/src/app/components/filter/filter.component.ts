import { Component, EventEmitter, Output } from '@angular/core';
import { IFilterOptions } from 'src/app/interfaces/filter-options.interface';

@Component({
  selector: 'app-filter',
  templateUrl: './filter.component.html',
  styleUrls: ['./filter.component.scss']
})
export class FilterComponent {

  filterOptions: IFilterOptions = {
    workshop: '',
    startDate: undefined,
    endDate: undefined,
    colaborador: ''
  }

  @Output('onSearch') onSearchEmitt = new EventEmitter<IFilterOptions>();

  onSearch(): void {
    this.onSearchEmitt.emit(this.filterOptions);
  }

}
