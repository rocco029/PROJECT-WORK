import {ChangeDetectorRef, Component, ElementRef, OnInit} from '@angular/core';
import {CommonModule, DatePipe} from '@angular/common';
import {DashboardService} from '../services/dashboardService/dashboard-service';

@Component({
  selector: 'app-dashboard',
  imports: [DatePipe,CommonModule],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css',
})
export class Dashboard implements OnInit {


  dashboard: any = {};
  prenotazioniEvento: any[] = [];
  ultimePrenotazioni: any[] = [];
  loading = true;
  eventiConUltimaPrenotazione: any[] = [];


  constructor(
    private service: DashboardService,
    private cdr: ChangeDetectorRef,
  ) {
  }

  ngOnInit() {
    this.loadDashboard();
    this.cdr.detectChanges();
  }

  loadDashboard() {
    this.loading = true;

    this.service.getDashboard().subscribe(res => {
      this.dashboard = res;
      this.ultimePrenotazioni = res.ultimePrenotazioni || [];
      this.prenotazioniEvento = res.prenotazioniEvento || [];
      this.eventiConUltimaPrenotazione = res.eventiConUltimaPrenotazione || [];


      this.loading = false;
      this.cdr.detectChanges();

    });
  }
}
