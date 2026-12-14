import junker.akiba.cblib.CbNumber;
public class cobol_numeric0002 {
	static int	tmp_argIndex = 0;
	static CbNumber	tmp_A;
	static CbNumber	tmp_B;
	static CbNumber	tmp_C;
	static CbNumber	tmp_D;
	static CbNumber.DivResult	tmp_divResult;
	static int	var_WRK_ARG_COUNT = 0;
	static String		var_WRK_ARG_OPERATE = "";
	static String		var_WRK_ARG_NUMERIC1 = "";
	static String		var_WRK_ARG_NUMERIC2 = "";
	static CbNumber	var_WRK_NUMERIC1 = new CbNumber();
	static CbNumber	var_WRK_NUMERIC2 = new CbNumber();
	static CbNumber	var_WRK_RESULT = new CbNumber();
	static CbNumber	var_WRK_REMAINDER = new CbNumber();
	public static void main(String[] args) {
		var_WRK_RESULT = new CbNumber("2000").add(new CbNumber(new CbNumber(var_WRK_ARG_NUMERIC1).add(new CbNumber("10000"))));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_ARG_NUMERIC1).add(new CbNumber("10000"));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_ARG_COUNT = args.length;
		if (CbNumber.compare(new CbNumber(var_WRK_ARG_COUNT), new CbNumber("3")) > 0) {
			System.out.println("TEST IF   NEST 1");
			if (CbNumber.compare(new CbNumber(var_WRK_ARG_COUNT), new CbNumber("3")) > 0) {
				System.out.println("TEST IF   IF   NEST 2");
			} else {
				System.out.println("TEST IF   ELSE NEST 2");
			}
		} else {
			System.out.println("TEST ELSE NEST 1");
			if (CbNumber.compare(new CbNumber(var_WRK_ARG_COUNT), new CbNumber("3")) > 0) {
				System.out.println("TEST ELSE IF   NEST 2");
			} else {
				System.out.println("TEST ELSE ELSE NEST 2");
			}
		}
		switch (var_WRK_ARG_OPERATE) {
		case "ADD":
			System.out.println("TEST EVALUATE NEST 1 ADD");
			switch (var_WRK_ARG_OPERATE) {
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
			switch (var_WRK_ARG_OPERATE) {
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
			switch (var_WRK_ARG_OPERATE) {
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
			switch (var_WRK_ARG_OPERATE) {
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
		if (CbNumber.compare(new CbNumber(var_WRK_ARG_COUNT), new CbNumber("3")) < 0) {
			System.out.println("TEST QUATE\"TEST\"");
			System.out.println("USAGE : COBOL-NUMERIC OPERATE NUMERIC1 NUMERIC2");
			System.out.println("OPERATE = ADD|SUB|MUL|DIV");
		} else {
			var_WRK_ARG_OPERATE = args[tmp_argIndex++];
			System.out.println("OPERATE: " + var_WRK_ARG_OPERATE);
			var_WRK_ARG_NUMERIC1 = args[tmp_argIndex++];
			var_WRK_NUMERIC1 = new CbNumber(var_WRK_ARG_NUMERIC1);
			System.out.println("NUMERIC1: " + var_WRK_NUMERIC1.toString());
			var_WRK_ARG_NUMERIC2 = args[tmp_argIndex++];
			var_WRK_NUMERIC2 = new CbNumber(var_WRK_ARG_NUMERIC2);
			System.out.println("NUMERIC2: " + var_WRK_NUMERIC2.toString());
			System.out.println(var_WRK_ARG_NUMERIC1 + " NUMERIC1: " + var_WRK_NUMERIC1.toString());
			System.out.println(var_WRK_ARG_NUMERIC2 + " NUMERIC2: " + var_WRK_NUMERIC2.toString());
			switch (var_WRK_ARG_OPERATE) {
			case "ADD":
				var_WRK_RESULT = CbNumber.add(var_WRK_NUMERIC2, var_WRK_NUMERIC1);
				break;
			case "SUB":
				var_WRK_RESULT = CbNumber.sub(var_WRK_NUMERIC1, var_WRK_NUMERIC2);
				break;
			case "MUL":
				var_WRK_RESULT = CbNumber.mul(var_WRK_NUMERIC1, var_WRK_NUMERIC2);
				break;
			case "DIV":
				tmp_divResult = CbNumber.divInteger(var_WRK_NUMERIC1, var_WRK_NUMERIC2); var_WRK_RESULT = tmp_divResult.quotient(); var_WRK_REMAINDER = tmp_divResult.remainder();
				System.out.println("REMAINDER: " + var_WRK_REMAINDER.toString());
			}
			System.out.println("RESULT: " + var_WRK_RESULT.toString());
		}
	}
}
