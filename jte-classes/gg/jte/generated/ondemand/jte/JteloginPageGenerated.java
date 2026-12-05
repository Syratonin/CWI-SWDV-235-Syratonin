package gg.jte.generated.ondemand.jte;
@SuppressWarnings("unchecked")
public final class JteloginPageGenerated {
	public static final String JTE_NAME = "jte/loginPage.jte";
	public static final int[] JTE_LINE_INFO = {25,25,25,25,25,25,25,25,25,25,25,25};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor) {
		jteOutput.writeContent("<!DOCTYPE html>\r\n<html>\r\n<head>\r\n    <title>Login</title>\r\n</head>\r\n<body>\r\n    <h1>Bank Login</h1>\r\n\r\n    <form action=\"/login\" method=\"post\">\r\n\r\n        <label>Username:</label>\r\n        <input type=\"text\" name=\"username\" required>\r\n\r\n        <br><br>\r\n\r\n        <label>Password:</label>\r\n        <input type=\"password\" name=\"password\" required>\r\n\r\n        <br><br>\r\n\r\n        <button type=\"submit\">Login</button>\r\n\r\n    </form>\r\n</body>\r\n</html>\r\n");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		render(jteOutput, jteHtmlInterceptor);
	}
}
