import { Component, OnInit } from '@angular/core';
import { IAta } from './interfaces/ata/ata.interface';
import { AtasList } from './data/atas-list';
import { IFilterOptions } from './interfaces/filter-options.interface';
import { IWorkshop } from './interfaces/ata/workshop.interface';
import { filter } from 'rxjs';

@Component({
  selector: 'app-root',
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.scss']
})
export class AppComponent implements OnInit {
  
  ataSelected: IAta = {} as IAta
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
  }, 3000) 
}

 onFilterSearch(filterOptions: IFilterOptions) {
    console.log('Filter options received in AppComponent:', filterOptions);

    this.dataSourceFiltred = this.filterWorkshopList(filterOptions, this.dataSource)
  }

  filterWorkshopList(filterOptions: IFilterOptions, dataSource: IAta[]): IAta[] {
     let filteredList: IAta[] = [];

     filteredList = this.filterWorkshopByName(filterOptions.workshop, dataSource);

     return filteredList
  }

  filterWorkshopByName(workshop: string, dataSource: IAta[]): IAta[] {
  const WORKSHOP_NOT_TYPPED = workshop === undefined
  
  if (WORKSHOP_NOT_TYPPED) {
    return dataSource
  }

  const filteredList = dataSource.filter(ataItem => 
    ataItem.workshop.nome.toLowerCase().includes(workshop.toLowerCase())
  );

  return filteredList;
}

}