import { CommonModule } from '@angular/common';
import { HttpClientModule } from '@angular/common/http';
import { Component, signal, HostListener } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { PolicyService } from './Policy.service';

@Component({
  selector: 'app-root',
  standalone: true, 
  imports: [RouterOutlet, CommonModule, HttpClientModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('InsuranceClaimManagement');

  constructor(private policyService: PolicyService) {
    this.policyService.resetIdleTimer();
  }
  // User Interaction
  @HostListener('document:mousemove')
  @HostListener('document:click')
  @HostListener('document:keypress')
  @HostListener('document:scroll')
  resetTimer() {
    this.policyService.resetIdleTimer();
  }
}