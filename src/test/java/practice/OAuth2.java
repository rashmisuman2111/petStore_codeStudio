package practice;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
//https://api-m.sandbox.paypal.com/v1/oauth2/token
//AUNZA-OU8CUorKzhf9cAo4B5RC790iry3CS-IFsXU2_E5v7HTCzoBGfBsI92x5UnU9AHxmIZi3CarxJO
//EORnwbtitBSOrFaHltd4N-riR9FtkVivUugwuA9ThBGC7FSkrcgBn7HsuyoFvPvuqEml1e57GgkCT7Li
/*{
    "scope": "https://uri.paypal.com/services/invoicing https://uri.paypal.com/services/checkout/one-click-with-merchant-issued-token https://uri.paypal.com/services/payments/futurepayments https://uri.paypal.com/services/vault/payment-tokens/read https://uri.paypal.com/services/disputes/read-buyer https://uri.paypal.com/services/payments/realtimepayment https://uri.paypal.com/services/subscriptions/confirm-payment https://uri.paypal.com/services/payments/client-payments-eligibility https://api.paypal.com/v1/vault/credit-card https://api.paypal.com/v1/payments/.* https://uri.paypal.com/services/vault/payment-tokens/readwrite https://uri.paypal.com/services/applications/webhooks https://uri.paypal.com/services/pricing/exchange-currency/read https://uri.paypal.com/services/credit/client-offer-presentment/read https://uri.paypal.com/services/disputes/update-seller https://uri.paypal.com/services/payments/payment/authcapture openid Braintree:Vault https://uri.paypal.com/services/disputes/read-seller https://uri.paypal.com/services/payments/orders/client_sdk_orders_api https://uri.paypal.com/services/payments/refund https://uri.paypal.com/services/disputes/create https://uri.paypal.com/services/pricing/quote-exchange-rates/read https://uri.paypal.com/services/documents/disputes/download https://uri.paypal.com/services/billing-agreements https://uri.paypal.com/services/checkout/payment-resources https://uri.paypal.com/payments/payouts https://api.paypal.com/v1/vault/credit-card/.* https://uri.paypal.com/services/subscriptions",
    "access_token": "A21AAITptRSosGQebjqHzPngTydyr27pBy2W1V7Dx7FUvQMeTgTAotDqjEu8LNZXvfYIAbsy_LSNaMPbNy9eHzt8QV9EEKssA",
    "token_type": "Bearer",
    "app_id": "APP-0G7333276J058753B",
    "expires_in": 32400,
    "nonce": "2026-10-29T15:21:36ZkvJUMtM8-JbJml0lZFz9MVWLKKRUZE7Dic_5GN7JPsE"
}*/
public class OAuth2 {
	static String accessToken;
	@Test
	public void oath2GetAccessToken() {
		String clientId="AUNZA-OU8CUorKzhf9cAo4B5RC790iry3CS-IFsXU2_E5v7HTCzoBGfBsI92x5UnU9AHxmIZi3CarxJO";
		String secret ="EORnwbtitBSOrFaHltd4N-riR9FtkVivUugwuA9ThBGC7FSkrcgBn7HsuyoFvPvuqEml1e57GgkCT7Li";
		RequestSpecification reqspecs = RestAssured.given();
		reqspecs.baseUri("https://api-m.sandbox.paypal.com");
		reqspecs.basePath("/v1/oauth2/token");
		Response response = reqspecs.auth().preemptive().basic(clientId, secret).param("grant_type", "client_credentials").post();
		response.prettyPrint();
		 accessToken=response.getBody().path("access_token");
		System.out.println(accessToken);
		
	
	}
@Test(dependsOnMethods="oath2GetAccessToken")
	public void invoices() {
	
	Response response = RestAssured.given().auth().oauth2(accessToken).queryParam("page","3").queryParam("page_size", "4").queryParam("total_count_required","true").get("https://api-m.sandbox.paypal.com/v1/invoicing/invoices");
	response.prettyPrint();
}
}
