package gg.jte.generated.ondemand.jte;
import edu.cwi.data.User;
import edu.cwi.data.Account;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteaccountsPageGenerated {
	public static final String JTE_NAME = "jte/accountsPage.jte";
	public static final int[] JTE_LINE_INFO = {0,0,1,2,4,4,4,4,13,13,13,13,17,17,17,21,21,23,23,23,27,27,27,32,32,32,36,36,36,36,43,43,53,53,53,4,5,6,6,6,6};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String title, User user, List<Account> accounts) {
		jteOutput.writeContent("\r\n\r\n<!DOCTYPE html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <title>");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(title);
		jteOutput.writeContent("</title>\r\n</head>\r\n<body>\r\n\r\n    <h1>Welcome, ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</h1>\r\n\r\n    <h2>Accounts</h2>\r\n\r\n    ");
		for (Account account : accounts) {
			jteOutput.writeContent("\r\n        <div>\r\n            <p>Account ID: ");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(account.getId());
			jteOutput.writeContent("</p>\r\n \r\n                <p>\r\n                    <strong>Account Type:</strong>\r\n                    ");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(account.getAccountType());
			jteOutput.writeContent("\r\n                </p>\r\n\r\n                <p>\r\n                    <strong>Balance:</strong>\r\n                    $");
			jteOutput.setContext("p", null);
			jteOutput.writeUserContent(account.getBalance());
			jteOutput.writeContent("\r\n                </p>\r\n\r\n                <a\r\n                    href=\"/account/");
			jteOutput.setContext("a", "href");
			jteOutput.writeUserContent(account.getId());
			jteOutput.setContext("a", null);
			jteOutput.writeContent("\"\r\n                >\r\n                    View Account Details\r\n                </a>\r\n\r\n            </div>\r\n\r\n    ");
		}
		jteOutput.writeContent("\r\n\r\n        <form action=\"/logout\" method=\"post\">\r\n            <button type=\"submit\">\r\n                Log Out\r\n            </button>\r\n        </form>\r\n\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String title = (String)params.get("title");
		User user = (User)params.get("user");
		List<Account> accounts = (List<Account>)params.get("accounts");
		render(jteOutput, jteHtmlInterceptor, title, user, accounts);
	}
}
