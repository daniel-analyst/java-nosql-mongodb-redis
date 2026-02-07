import {Component, inject} from '@angular/core';
import {
  IonContent,
  IonCard,
  IonCardHeader,
  IonLabel,
  IonCardContent, IonInput, IonRow, IonCol, IonButton
} from '@ionic/angular/standalone';
import {FormControl, FormGroup, ReactiveFormsModule, Validators} from "@angular/forms";
import {FormGroupType} from "../../type/form-group.type";
import {UserFormType} from "./type/user-form.type";
import {FormControlNameType} from "../../type/form-control-name.type";
import {UtilitiesUtil} from "../../util/utilities.util";
import {AlertController, LoadingController} from "@ionic/angular";
import {HomeService} from "./home-service";
import {LoginRequestType} from "./type/login-request.type";
import {LoginResponseType} from "./type/login-response.type";
// @ts-ignore
import {HttpErrorResponse} from "@angular/common/module.d";

@Component({
  selector: 'app-home',
  templateUrl: 'home.page.html',
  styleUrls: ['home.page.scss'],
  imports: [
    IonContent,
    IonCard,
    IonCardHeader,
    IonLabel,
    IonCardContent,
    IonInput,
    IonRow,
    IonCol,
    IonButton,
    ReactiveFormsModule
  ],
  providers: [
    HomeService
  ]
})
export class HomePage {

  protected formGroup: FormGroup<FormGroupType<UserFormType>>;
  protected loginFormControlName: FormControlNameType<UserFormType>;
  protected isSubmit: boolean;

  private utilitiesUtil: UtilitiesUtil;
  private homeService: HomeService = inject<HomeService>(HomeService);
  private alertController: AlertController = inject<AlertController>(AlertController);
  private loadingController: LoadingController = inject<LoadingController>(LoadingController);

  constructor() {
    this.initialize();
  }

  protected login(): void {
    this.isSubmit = true;

    if (this.formGroup.valid) {
      const data: LoginRequestType = {
        email: <string>this.formGroup.controls[this.loginFormControlName.email].value,
        password: <string>this.formGroup.controls[this.loginFormControlName.password].value
      };

      this.homeService.login(data).subscribe({
        next: (result: LoginResponseType): void => {
          this.utilitiesUtil.alertSuccess(result.mensagem).then((): void => {});
        },
        error: (error: HttpErrorResponse): void => {
          this.utilitiesUtil.alertError(error.error.mensagem).then((): void => {});
        }
      })
    }
  }

  private validForm(): void {
    this.formGroup = new FormGroup<FormGroupType<UserFormType>>({
      email: new FormControl(null, [Validators.required, Validators.email]),
      password: new FormControl(null, [Validators.required, Validators.maxLength(6)]),
    });
  }

  private initialize(): void {
    this.utilitiesUtil = new UtilitiesUtil(this.alertController, this.loadingController);
    this.loginFormControlName = this.utilitiesUtil.createObjectBytype<UserFormType>({
      email: null,
      password: null,
    });
    this.isSubmit = false;
    this.validForm();
  }
}
