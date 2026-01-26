import { Component, OnInit } from '@angular/core';
import { IAta } from './interfaces/ata/ata.interface';
import { AtasList } from './data/atas-list';
import { IFilterOptions } from './interfaces/filter-options.interface';
import { isWithinInterval } from 'date-fns';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent implements OnInit {

  ataSelected: IAta = {} as IAta;
  showAtaDetails: boolean = false;

  dataSource: IAta[] = [];
  dataSourceFiltred: IAta[] = [];

  onAtaSelected(ata: IAta) {
    this.ataSelected = ata;
    this.showAtaDetails = true;
  }

  ngOnInit() {
    setTimeout(() => {
      this.dataSource = AtasList;
      this.dataSourceFiltred = this.dataSource;
    }, 3000);
  }

  onFilterSearch(filterOptions: IFilterOptions) {
    console.log('Filter options received in AppComponent:', filterOptions);
    this.dataSourceFiltred = this.filterWorkshopList(filterOptions, this.dataSource);
  }

  filterWorkshopList(filterOptions: IFilterOptions, dataSource: IAta[]): IAta[] {
    let filteredList: IAta[] = dataSource;

    filteredList = this.filterWorkshopByName(filterOptions.workshop, filteredList);

    filteredList = this.filterWorkshopByColaborador(filterOptions.colaborador, filteredList);

    filteredList = this.filteredWorkshopByDate(filterOptions.startDate, filterOptions.endDate, filteredList);

    return filteredList;
  }

  filterWorkshopByName(workshop: string | undefined, dataSource: IAta[]): IAta[] {
    const WORKSHOP_NOT_TYPED = workshop === undefined || workshop.trim() === '';
    if (WORKSHOP_NOT_TYPED) return dataSource;

    const term = workshop.toLowerCase().trim();

    return dataSource.filter(ataItem =>
      ataItem.workshop.nome.toLowerCase().includes(term)
    );
  }

  filterWorkshopByColaborador(colaborador: string | undefined, dataSource: IAta[]): IAta[] {
    const COLABORADOR_NOT_TYPED = colaborador === undefined || colaborador.trim() === '';
    if (COLABORADOR_NOT_TYPED) return dataSource;

    const term = colaborador.toLowerCase().trim();

    return dataSource.filter(ata =>
      ata.colaboradores?.some(c => c.nome.toLowerCase().includes(term))
    );
  }

  filteredWorkshopByDate(
    startDate: Date | undefined,
    endDate: Date | undefined,
    filteredList: IAta[]
  ): IAta[] {
    const DATE_NOT_TYPED = startDate === undefined || endDate === undefined;
    if (DATE_NOT_TYPED) return filteredList;

    return filteredList.filter((ata) =>
      isWithinInterval(new Date(ata.workshop.dataRealizacao), {
        start: startDate,
        end: endDate
      })
    );
  }
}
