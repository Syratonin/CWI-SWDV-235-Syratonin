package gg.jte.generated.ondemand.jte;
import edu.cwi.data.User;
import edu.cwi.data.Account;
import edu.cwi.data.Transaction;
import java.util.List;
@SuppressWarnings("unchecked")
public final class JteaccountDetailPageGenerated {
	public static final String JTE_NAME = "jte/accountDetailPage.jte";
	public static final int[] JTE_LINE_INFO = {1,1,2,3,4,6,6,6,6,17,17,17,17,28,28,28,39,39,39,44,44,44,48,48,48,57,57,63,63,76,76,79,79,79,80,80,80,83,83,89,89,108,108,108,6,7,8,9,9,9,9};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, String title, User user, Account account, List<Transaction> transactions) {
		jteOutput.writeContent("\r\n<!doctype html>\r\n<html lang=\"en\">\r\n<head>\r\n    <meta charset=\"UTF-8\">\r\n    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\r\n\r\n    <title>");
		jteOutput.setContext("title", null);
		jteOutput.writeUserContent(title);
		jteOutput.writeContent("</title>\r\n</head>\r\n\r\n<body>\r\n\r\n    <div>\r\n\r\n        <div>\r\n\r\n            <div>\r\n                <h1>Account Details</h1>\r\n                <h4>");
		jteOutput.setContext("h4", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("</h4>\r\n            </div>\r\n\r\n        </div>\r\n\r\n        <div>\r\n\r\n            <h3>Account Information</h3>\r\n\r\n            <p>\r\n                <strong>Account Number:</strong>\r\n                ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(account.getId());
		jteOutput.writeContent("\r\n            </p>\r\n\r\n            <p>\r\n                <strong>Account Type:</strong>\r\n                ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(account.getAccountType());
		jteOutput.writeContent("\r\n            </p>\r\n\r\n            <h4>\r\n                Balance: $");
		jteOutput.setContext("h4", null);
		jteOutput.writeUserContent(account.getBalance());
		jteOutput.writeContent("\r\n            </h4>\r\n\r\n        </div>\r\n\r\n        <div>\r\n\r\n            <h3>Transaction History</h3>\r\n\r\n            ");
		if (transactions.isEmpty()) {
			jteOutput.writeContent("\r\n\r\n                <p>\r\n                    No transactions to display.\r\n                </p>\r\n\r\n            ");
		} else {
			jteOutput.writeContent("\r\n\r\n                <table>\r\n\r\n                    <thead>\r\n                        <tr>\r\n                            <th>Amount</th>\r\n                            <th>Description</th>\r\n                        </tr>\r\n                    </thead>\r\n\r\n                    <tbody>\r\n\r\n                        ");
			for (Transaction transaction : transactions) {
				jteOutput.writeContent("\r\n\r\n                            <tr>\r\n                                <td>$");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(transaction.getAmount());
				jteOutput.writeContent("</td>\r\n                                <td>");
				jteOutput.setContext("td", null);
				jteOutput.writeUserContent(transaction.getDescription());
				jteOutput.writeContent("</td>\r\n                            </tr>\r\n\r\n                        ");
			}
			jteOutput.writeContent("\r\n\r\n                    </tbody>\r\n\r\n                </table>\r\n\r\n            ");
		}
		jteOutput.writeContent("\r\n\r\n        </div>\r\n\r\n        <a href=\"/accounts\">\r\n            Back to Accounts\r\n        </a>\r\n\r\n            <form action=\"/logout\" method=\"post\">\r\n                <button type=\"submit\">\r\n                    Log Out\r\n                </button>\r\n            </form>\r\n\r\n\r\n    </div>\r\n\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		String title = (String)params.get("title");
		User user = (User)params.get("user");
		Account account = (Account)params.get("account");
		List<Transaction> transactions = (List<Transaction>)params.get("transactions");
		render(jteOutput, jteHtmlInterceptor, title, user, account, transactions);
	}
}
