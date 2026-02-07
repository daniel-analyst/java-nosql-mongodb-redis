import {HttpHeaders} from '@angular/common/http';

export class HttpHeader {

    /**
     * Header of requests that do not require an access key.
     *
     * @author Daniel Silva Marcelino
     */
    public static httpHeaders(): { headers: HttpHeaders } {
        return {
            headers: new HttpHeaders({
              Accept: 'application/json',
              'Content-Type': 'application/json'
            })
        };
    }

    /**
     * Header of requests that require an access key.
     *
     * @author Daniel Silva Marcelino
     */
    public static httpHeadersKey(): { headers: HttpHeaders } {
        return {
            headers: new HttpHeaders({
              Accept: 'application/json',
              'Content-Type': 'application/json',
              Authorization: ''
            })
        };
    }
}
