/* see: https://rosettacode.org/wiki/Luhn_test_of_credit_card_numbers

Straight-forward implementation based on Java Streams for additional clarity.
Calculation of s2 can be improved further by using LUT with [0..9] preprocessed.

*/

static final Pattern DIGITS_ONLY = Pattern.compile("^\\d+$");

boolean isValidCreditCardNumber(String number) {
    if (!DIGITS_ONLY.matcher(number).matches()) {
        throw new IllegalArgumentException("Only digits are allowed in credit card number!");
    }
    var reversed = new StringBuilder(number).reverse();
    var s1 = IntStream.iterate(0, i -> i < reversed.length(), i -> i + 2)
            .map(i -> reversed.charAt(i) - '0')
            .sum();
    var s2 = IntStream.iterate(1, i -> i < reversed.length(), i -> i + 2)
            .map(i -> reversed.charAt(i) - '0')
            .map(x -> x * 2)
            .map(x -> x / 10 + x % 10)
            .sum();
    return (s1 + s2) % 10 == 0;
}

void main() {
    IO.println(isValidCreditCardNumber("49927398716"));
    IO.println(isValidCreditCardNumber("49927398717"));
    IO.println(isValidCreditCardNumber("1234567812345678"));
    IO.println(isValidCreditCardNumber("1234567812345670"));
}
