import {inject, Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {lastValueFrom} from 'rxjs';
import {environment} from '../../../environments/environment';
import {UrlType} from './type/url.type';
import {HttpHeader} from '../../../environments/HttpHead';
import {ResponseDefaultType} from '../../../type/response-default.type';

@Injectable({
  providedIn: 'root',
})
export class HomeService {

  private httpClient: HttpClient = inject(HttpClient);

  public listAll(): Promise<Array<UrlType>> {
    return lastValueFrom<Array<UrlType>>(this.httpClient.get<Array<UrlType>>(environment.principal +
      environment.url.getListAll, HttpHeader.httpHeaders()));
  }

  public newUrlShortener(url: string): Promise<ResponseDefaultType> {
    return lastValueFrom<ResponseDefaultType>(this.httpClient.post<ResponseDefaultType>(environment.principal +
      environment.url.postUrl, {url}, HttpHeader.httpHeaders()));
  }

  public updateStatus(id: string): Promise<ResponseDefaultType> {
    return lastValueFrom<ResponseDefaultType>(this.httpClient.patch<ResponseDefaultType>(environment.principal +
      environment.url.patchUpdateStatus + id, HttpHeader.httpHeaders()));
  }

  public deleteUrl(id: string): Promise<void> {
    return lastValueFrom<void>(this.httpClient.delete<void>(environment.principal +
      environment.url.deleteUrl + id, HttpHeader.httpHeaders()));
  }

}
