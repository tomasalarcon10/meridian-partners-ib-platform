import { Routes } from '@angular/router';
import { HomeComponent } from './components/home.component';
import { EntityListComponent } from './components/entity-list.component';
import { EntityDetailComponent } from './components/entity-detail.component';
import { EntityFormComponent } from './components/entity-form.component';
import { NotFoundComponent } from './components/not-found.component';

export const routes: Routes = [
  { path: '', component: HomeComponent, title: 'Inicio' },
  { path: 'e/:entity', component: EntityListComponent },
  { path: 'e/:entity/nuevo', component: EntityFormComponent },
  { path: 'e/:entity/:id', component: EntityDetailComponent },
  { path: '**', component: NotFoundComponent, title: 'No encontrado' }
];
