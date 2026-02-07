import Swal from 'sweetalert2';

export class UtilitiesUtil {

  /**
   * Show information alert.
   *
   * @param message
   *      Information message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public showAlertInfo(message: string): void {
    Swal.fire({
      icon: 'info',
      allowOutsideClick: false,
      text: message,
    }).then((): void => {});
  }

  /**
   * Displays attention alert.
   *
   * @param message
   *      Information message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public showAlertAttention(message: string): void {
    Swal.fire({
      icon: 'warning',
      allowOutsideClick: false,
      text: message,
    }).then((): void => {});
  }

  /**
   * Show error alert.
   *
   * @param mensagem
   *      Error message to be displayed.
   *
   * @author Daniel Silva Marcelino
   */
  public showAlertError(mensagem: string): void {
    Swal.fire({
      icon: 'error',
      buttonsStyling: true,
      allowOutsideClick: false,
      confirmButtonColor: '#dd2a53',
      text: mensagem,
    }).then((): void => {});
  }

  /**
   * Shows success alert.
   *
   * @param menssage
   *      Message to be displayed upon success.
   *
   * @author Daniel Silva Marcelino
   */
  public showAlertSuccess(menssage: string): void {
    Swal.fire({
      text: menssage,
      buttonsStyling: true,
      allowOutsideClick: false,
      confirmButtonColor: '#28a745',
      icon: 'success'
    }).then((): void => {});
  }

  /**
   * Shows charging alert.
   *
   * @author Daniel Silva Marcelino
   */
  public showLoading(): void {
    Swal.fire({
      title: 'Wait...',
      allowOutsideClick: false,
      showConfirmButton: false,
      showCancelButton: false,
      willOpen: (): void => {
        Swal.showLoading();
      }
    }).then((): void => {});
  }

  /**
   * Closes loading alert.
   *
   * @author Daniel Silva Marcelino
   */
  public closeLoading(): void {
    if (Swal.isLoading()) {
      Swal.hideLoading();
      Swal.close();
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
