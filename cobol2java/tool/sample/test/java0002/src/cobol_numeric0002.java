import junker.akiba.cblib.CbNumber;
import junker.akiba.cblib.CbNumeric;
import junker.akiba.cblib.CbFormat;
import junker.akiba.cblib.CbString;
import java.util.stream.Stream;
public class cobol_numeric0002 {
	static int	tmp_argIndex = 0;
	static CbNumeric.DivideResult	tmp_divideResult;
	static CbNumber	var_WRK_ARG_COUNT = new CbNumber(new CbFormat("9(4)"));
	static CbString		var_WRK_ARG_OPERATE = new CbString(new CbFormat("X(3)"));
	static CbString		var_WRK_ARG_NUMERIC1 = new CbString(new CbFormat("X(32)"));
	static CbString		var_WRK_ARG_NUMERIC2 = new CbString(new CbFormat("X(32)"));
	static CbNumber	var_WRK_NUMERIC1 = new CbNumber(new CbFormat("9(32)"));
	static CbNumber	var_WRK_NUMERIC2 = new CbNumber(new CbFormat("9(32)"));
	static CbNumber	var_WRK_RESULT = new CbNumber(new CbFormat("9(32)"));
	static CbNumber	var_WRK_REMAINDER = new CbNumber(new CbFormat("9(32)"));
	public static void main(String[] args) {
		var_WRK_RESULT.numeric = new CbNumeric("2000").add(new CbNumeric(var_WRK_ARG_NUMERIC1.toString()).add(new CbNumeric("10000")));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = new CbNumeric(var_WRK_ARG_NUMERIC1.toString()).add(new CbNumeric("10000"));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_ARG_COUNT.numeric = new CbNumeric(args.length);
		if (CbNumeric.compare(var_WRK_ARG_COUNT.numeric, new CbNumeric("3")) > 0) {
			System.out.println("TEST IF   NEST 1");
			if (CbNumeric.compare(var_WRK_ARG_COUNT.numeric, new CbNumeric("3")) > 0) {
				System.out.println("TEST IF   IF   NEST 2");
			} else {
				System.out.println("TEST IF   ELSE NEST 2");
			}
		} else {
			System.out.println("TEST ELSE NEST 1");
			if (CbNumeric.compare(var_WRK_ARG_COUNT.numeric, new CbNumeric("3")) > 0) {
				System.out.println("TEST ELSE IF   NEST 2");
			} else {
				System.out.println("TEST ELSE ELSE NEST 2");
			}
		}
		switch (var_WRK_ARG_OPERATE.toString()) {
		case "ADD":
			System.out.println("TEST EVALUATE NEST 1 ADD");
			switch (var_WRK_ARG_OPERATE.toString()) {
			case "ADD":
				System.out.println("TEST EVALUATE NEST 1 ADD NEST 2 ADD");
				break;
			case "SUB":
				System.out.println("TEST EVALUATE NEST 1 ADD NEST 2 SUB");
				break;
			case "MUL":
				System.out.println("TEST EVALUATE NEST 1 ADD NEST 2 MUL");
				break;
			case "DIV":
				System.out.println("TEST EVALUATE NEST 1 ADD NEST 2 DIV");
			}
			break;
		case "SUB":
			System.out.println("TEST EVALUATE NEST 1 SUB");
			switch (var_WRK_ARG_OPERATE.toString()) {
			case "ADD":
				System.out.println("TEST EVALUATE NEST 1 SUB NEST 2 ADD");
				break;
			case "SUB":
				System.out.println("TEST EVALUATE NEST 1 SUB NEST 2 SUB");
				break;
			case "MUL":
				System.out.println("TEST EVALUATE NEST 1 SUB NEST 2 MUL");
				break;
			case "DIV":
				System.out.println("TEST EVALUATE NEST 1 SUB NEST 2 DIV");
			}
			break;
		case "MUL":
			System.out.println("TEST EVALUATE NEST 1 MUL");
			switch (var_WRK_ARG_OPERATE.toString()) {
			case "ADD":
				System.out.println("TEST EVALUATE NEST 1 MUL NEST 2 ADD");
				break;
			case "SUB":
				System.out.println("TEST EVALUATE NEST 1 MUL NEST 2 SUB");
				break;
			case "MUL":
				System.out.println("TEST EVALUATE NEST 1 MUL NEST 2 MUL");
				break;
			case "DIV":
				System.out.println("TEST EVALUATE NEST 1 MUL NEST 2 DIV");
			}
			break;
		case "DIV":
			System.out.println("TEST EVALUATE NEST 1 DIV");
			switch (var_WRK_ARG_OPERATE.toString()) {
			case "ADD":
				System.out.println("TEST EVALUATE NEST 1 DIV NEST 2 ADD");
				break;
			case "SUB":
				System.out.println("TEST EVALUATE NEST 1 DIV NEST 2 SUB");
				break;
			case "MUL":
				System.out.println("TEST EVALUATE NEST 1 DIV NEST 2 MUL");
				break;
			case "DIV":
				System.out.println("TEST EVALUATE NEST 1 DIV NEST 2 DIV");
			}
		}
		if (CbNumeric.compare(var_WRK_ARG_COUNT.numeric, new CbNumeric("3")) < 0) {
			System.out.println("TEST QUATE\"TEST\"");
			System.out.println("USAGE : COBOL-NUMERIC OPERATE NUMERIC1 NUMERIC2");
			System.out.println("OPERATE = ADD|SUB|MUL|DIV");
		} else {
			var_WRK_ARG_OPERATE.set(args[tmp_argIndex++]);
			System.out.println("OPERATE: " + var_WRK_ARG_OPERATE.toString());
			var_WRK_ARG_NUMERIC1.set(args[tmp_argIndex++]);
			var_WRK_NUMERIC1.numeric = new CbNumeric(var_WRK_ARG_NUMERIC1.toString());
			System.out.println("NUMERIC1: " + var_WRK_NUMERIC1.toString());
			var_WRK_ARG_NUMERIC2.set(args[tmp_argIndex++]);
			var_WRK_NUMERIC2.numeric = new CbNumeric(var_WRK_ARG_NUMERIC2.toString());
			System.out.println("NUMERIC2: " + var_WRK_NUMERIC2.toString());
			System.out.println(var_WRK_ARG_NUMERIC1.toString() + " NUMERIC1: " + var_WRK_NUMERIC1.toString());
			System.out.println(var_WRK_ARG_NUMERIC2.toString() + " NUMERIC2: " + var_WRK_NUMERIC2.toString());
			switch (var_WRK_ARG_OPERATE.toString()) {
			case "ADD":
				var_WRK_RESULT.numeric = CbNumeric.add(var_WRK_NUMERIC2.numeric, var_WRK_NUMERIC1.numeric);
				break;
			case "SUB":
				var_WRK_RESULT.numeric = CbNumeric.subtract(var_WRK_NUMERIC1.numeric, var_WRK_NUMERIC2.numeric);
				break;
			case "MUL":
				var_WRK_RESULT.numeric = CbNumeric.multiply(var_WRK_NUMERIC1.numeric, var_WRK_NUMERIC2.numeric);
				break;
			case "DIV":
				tmp_divideResult = CbNumeric.divide(var_WRK_NUMERIC1.numeric, var_WRK_NUMERIC2.numeric); var_WRK_RESULT.numeric = tmp_divideResult.quotient; var_WRK_REMAINDER.numeric = tmp_divideResult.remainder;
				System.out.println("REMAINDER: " + var_WRK_REMAINDER.toString());
			}
			System.out.println("RESULT: " + var_WRK_RESULT.toString());
		}
	}
}
