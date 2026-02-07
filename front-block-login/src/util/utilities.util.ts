import {AlertController, LoadingController} from "@ionic/angular";

export class UtilitiesUtil {

  private loading: HTMLIonLoadingElement;

  constructor(private alertController: AlertController, private loadingController: LoadingController) {
  }

  /**
   * Attention alert.
   *
   * @param message
   *      Message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public async alertAttention(message: string): Promise<void> {
    const alert: HTMLIonAlertElement = await this.alertController.create({
      header: 'Atenção',
      message: message,
      buttons: ['OK']
    });
    await alert.present();
  }

  /**
   * Success alert.
   *
   * @param message
   *      Message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public async alertSuccess(message: string): Promise<void> {
    const alert: HTMLIonAlertElement = await this.alertController.create({
      header: 'Sucesso',
      message: message,
      buttons: ['OK']
    });
    await alert.present();
  }

  /**
   * Error alert.
   *
   * @param message
   *      Message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public async alertError(message: string): Promise<void> {
    const alert: HTMLIonAlertElement = await this.alertController.create({
      header: 'Erro',
      message: message,
      buttons: ['OK']
    });
    await alert.present();
  }

  /**
   * Loading window.
   *
   * @param message
   *      Message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public async alertLoading(message?: string): Promise<void> {
    this.loading = await this.loadingController.create({
      message: message ? message : 'Aguarde...'
    });
    await this.loading.present();
  }

  /**
   * Closes the loading window.
   *
   * @author Daniel Silva Marcelino
   */
  public closeAlertLoading(): void {
    if (this.loading) {
      this.loading.dismiss().then((): void => {});
    }
  }

  /**
   * Transforms a given type into an array containing the key and value being the key of the type.
   *
   * @param objectType
   *    Object of the informing type, values can be null.
   *
   * @author Daniel Silva Marcelino
   */
  public createObjectBytype<T>(objectType: T): { [K in keyof T]: keyof T } {
    const result: { [K in keyof T]: keyof T } = {} as { [K in keyof T]: keyof T };

    for (const key in objectType) {
      result[key] = key as keyof T;
    }

    return result;
  }
}
