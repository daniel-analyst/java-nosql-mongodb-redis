import {inject, Injectable} from '@angular/core';
import {HttpClient} from "@angular/common/http";
import {Observable} from "rxjs";
import {LoginResponseType} from "./type/login-response.type";
import {environment} from "../../environments/environment";
import {LoginRequestType} from "./type/login-request.type";
import {HttpHeader} from "../../environments/http-header";

@Injectable({
  providedIn: 'root',
})
export class HomeService {

  private httpClient: HttpClient = inject<HttpClient>(HttpClient);

  public login(loginRequest: LoginRequestType): Observable<LoginResponseType> {
    return this.httpClient.post<LoginResponseType>(environment.main + environment.login,
      loginRequest, HttpHeader.httpHeaders());
  }

}
