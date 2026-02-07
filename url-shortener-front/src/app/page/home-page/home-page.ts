import {Component, inject, OnInit, signal, WritableSignal} from '@angular/core';
import {HomeService} from './home-service';
import {UrlType} from './type/url.type';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from '@angular/forms';
import {UrlFormType} from './type/url-form.type';
import {UtilitiesUtil} from '../../../util/utilities.util';
import {FormGroupType} from '../../../type/form-group.type';
import {ResponseDefaultType} from '../../../type/response-default.type';
import {environment} from '../../../environments/environment';

@Component({
  selector: 'app-home-page',
  imports: [
    ReactiveFormsModule
  ],
  templateUrl: './home-page.html',
  styleUrl: './home-page.scss',
  providers: [
    HomeService
  ]
})
export class HomePage implements OnInit {

  protected formGroup: FormGroup;
  protected formControlName: { [K in keyof UrlFormType]: keyof UrlFormType };
  protected isSubmit: WritableSignal<boolean> = signal<boolean>(false);
  protected urlList: WritableSignal<Array<UrlType>> = signal<Array<UrlType>>([]);

  private homeService: HomeService = inject(HomeService);
  private readonly utilitiesUtil: UtilitiesUtil = new UtilitiesUtil();

  constructor() {
    this.init();
  }

  public ngOnInit(): void {
    this.listAllUrl();
  }

  public updateStatus(id: string): void {
    this.utilitiesUtil.showLoading();
    this.homeService.updateStatus(id).then(
      (value: ResponseDefaultType): void => {
        this.utilitiesUtil.showAlertSuccess(value.message);
        this.listAllUrl();
      }
    ).finally((): void => this.utilitiesUtil.closeLoading());
  }

  public delete(id: string): void {
    this.utilitiesUtil.showLoading();
    this.homeService.deleteUrl(id).then(
      (): void => {
        this.listAllUrl();
      }
    ).finally((): void => this.utilitiesUtil.closeLoading());
  }

  public save(): void {
    this.isSubmit.set(true);

    if (this.formGroup.valid) {
      this.utilitiesUtil.showLoading();
      this.homeService.newUrlShortener(this.formGroup.controls[this.formControlName.url].value).then(
        (value: ResponseDefaultType): void => {
          this.utilitiesUtil.showAlertSuccess(value.message);
          this.formGroup.reset();
          this.listAllUrl();
        }
      ).finally((): void => this.utilitiesUtil.closeLoading());
    }
  }

  private listAllUrl(): void {
    this.homeService.listAll().then(
      (value: Array<UrlType>): void => {
        for (let i: number = 0; i < value.length; i++) {
          value[i].code = environment.principal + 'url/' + value[i].code;
        }
        this.urlList.set(value);
        console.log('value', value);
        console.log(this.urlList());
      }
    );
  }

  private validateForm(): void {
    this.formGroup = new FormGroup<FormGroupType<UrlFormType>>({
      url: new FormControl(null, [Validators.required]),
    })
  }

  private init(): void {
    this.formControlName = this.utilitiesUtil.createObjectBytype<UrlFormType>({
      url: null
    });
    this.validateForm();
  }

}
