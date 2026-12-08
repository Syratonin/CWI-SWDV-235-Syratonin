
@import edu.cwi.data.User
@import edu.cwi.data.Account
@import edu.cwi.data.Transaction
@import java.util.List

@param String title
@param User user
@param Account account
@param List<Transaction> transactions

<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>${title}</title>
</head>

<body>

    <div>

        <div>

            <div>
                <h1>Account Details</h1>
                <h4>${user.getFirstName()}</h4>
            </div>

        </div>

        <div>

            <h3>Account Information</h3>

            <p>
                <strong>Account Number:</strong>
                ${account.getId()}
            </p>

            <p>
                <strong>Account Type:</strong>
                ${account.getAccountType()}
            </p>

            <h4>
                Balance: $${account.getBalance()}
            </h4>

        </div>

        <div>

            <h3>Transaction History</h3>

            @if(transactions.isEmpty())

                <p>
                    No transactions to display.
                </p>

            @else

                <table>

                    <thead>
                        <tr>
                            <th>Amount</th>
                            <th>Description</th>
                        </tr>
                    </thead>

                    <tbody>

                        @for(Transaction transaction : transactions)

                            <tr>
                                <td>$${transaction.getAmount()}</td>
                                <td>${transaction.getDescription()}</td>
                            </tr>

                        @endfor

                    </tbody>

                </table>

            @endif

        </div>

        <a href="/accounts">
            Back to Accounts
        </a>

            <form action="/logout" method="post">
                <button type="submit">
                    Log Out
                </button>
            </form>


    </div>

</body>
</html>
