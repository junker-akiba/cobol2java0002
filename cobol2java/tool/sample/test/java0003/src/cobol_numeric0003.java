import junker.akiba.cblib.CbNumber;
public class cobol_numeric0003 {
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
	static CbNumber	var_W1 = new CbNumber();
	static CbNumber	var_W2 = new CbNumber();
	static CbNumber	var_W3 = new CbNumber();
	public static void main(String[] args) {
		var_W1 = new CbNumber("1234");
		var_W2 = new CbNumber("4321");
		if (!(CbNumber.compare(var_W1, new CbNumber("1234")) > 0) && (!(CbNumber.compare(var_W2, new CbNumber("1234")) > 0))) {
			System.out.println("01B NG");
		} else {
			System.out.println("01B OK");
		}
		if (!(CbNumber.compare(var_W1, new CbNumber("1234")) > 0)) {
			System.out.println("01A OK");
		} else {
			System.out.println("01A NG");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0 || (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0))) {
			System.out.println("01 NG");
		} else {
			System.out.println("01 OK");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0 || (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0))) {
			System.out.println("01 NG");
		} else {
			System.out.println("01 OK");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 || (CbNumber.compare(var_W2, new CbNumber("1234")) > 0) && (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0)) {
			System.out.println("02 OK");
		} else {
			System.out.println("02 NG");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0) && (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0)) {
			System.out.println("03 NG");
		} else {
			System.out.println("03 OK");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 || (CbNumber.compare(var_W2, new CbNumber("1234")) > 0) && (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0)) {
			System.out.println("04 OK");
		} else {
			System.out.println("04 NG");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0) || (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0)) {
			System.out.println("05 OK");
		} else {
			System.out.println("05 NG");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0 || (CbNumber.compare(var_W1, new CbNumber("1234")) >= 0))) {
			System.out.println("06 NG");
		} else {
			System.out.println("06 OK");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0)) {
			System.out.println("NG WRK-NUMERIC1 > 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 > 1234");
		}
		if (CbNumber.compare(var_W1, new CbNumber("1234")) > 0 && (CbNumber.compare(var_W2, new CbNumber("1234")) > 0)) {
			System.out.println("NG WRK-NUMERIC1 > 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 > 1234");
		}
		var_WRK_NUMERIC1 = new CbNumber("1234");
		var_WRK_NUMERIC2 = new CbNumber("4321");
		if (CbNumber.compare(var_WRK_NUMERIC1, new CbNumber("1234")) > 0) {
			System.out.println("NG WRK-NUMERIC1 > 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 > 1234");
		}
		if (CbNumber.compare(var_WRK_NUMERIC1, new CbNumber("1234")) < 0) {
			System.out.println("NG WRK-NUMERIC1 < 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 < 1234");
		}
		if (CbNumber.compare(var_WRK_NUMERIC1, new CbNumber("1234")) >= 0) {
			System.out.println("OK WRK-NUMERIC1 >= 1234");
		} else {
			System.out.println("NG WRK-NUMERIC1 >= 1234");
		}
		if (CbNumber.compare(var_WRK_NUMERIC1, new CbNumber("1234")) <= 0) {
			System.out.println("OK WRK-NUMERIC1 <= 1234");
		} else {
			System.out.println("NG WRK-NUMERIC1 <= 1234");
		}
		if (CbNumber.compare(var_WRK_NUMERIC1, new CbNumber("1234")) == 0) {
			System.out.println("OK WRK-NUMERIC1 = 1234");
		} else {
			System.out.println("NG WRK-NUMERIC1 = 1234");
		}
		if (CbNumber.compare(var_WRK_NUMERIC1, new CbNumber("1234")) != 0) {
			System.out.println("NG WRK-NUMERIC1 NOT = 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 NOT = 1234");
		}
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.add(var_WRK_NUMERIC2)).add(new CbNumber(new CbNumber(var_WRK_NUMERIC1.add(new CbNumber("3000"))).add(new CbNumber("2000"))));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.mul(var_WRK_NUMERIC2)).add(new CbNumber(new CbNumber(var_WRK_NUMERIC1.add(new CbNumber("3000"))).div(new CbNumber("2000"))));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.add(var_WRK_NUMERIC2)).mul(new CbNumber(new CbNumber(var_WRK_NUMERIC1.mul(new CbNumber("3000"))).div(new CbNumber("2000"))));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.add(var_WRK_NUMERIC2)).mul(new CbNumber(new CbNumber(var_WRK_NUMERIC1.add(new CbNumber("3000"))).div(new CbNumber("2000"))));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber("2000").add(new CbNumber(new CbNumber(var_WRK_ARG_NUMERIC1).add(new CbNumber("10000"))));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_ARG_NUMERIC1).add(new CbNumber("10000"));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.pow(new CbNumber("3"));
		System.out.println("POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_NUMERIC1 = new CbNumber("123");
		var_WRK_NUMERIC2 = new CbNumber("12");
		var_WRK_RESULT = var_WRK_NUMERIC1.add(new CbNumber(var_WRK_NUMERIC2.pow(new CbNumber("3"))));
		System.out.println("01 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.sub(new CbNumber(var_WRK_NUMERIC2.pow(new CbNumber("3"))));
		System.out.println("02 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.mul(new CbNumber(var_WRK_NUMERIC2.pow(new CbNumber("3"))));
		System.out.println("03 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.div(new CbNumber(var_WRK_NUMERIC2.pow(new CbNumber("3"))));
		System.out.println("04 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.add(var_WRK_NUMERIC2)).pow(new CbNumber("3"));
		System.out.println("05 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.sub(var_WRK_NUMERIC2)).pow(new CbNumber("3"));
		System.out.println("06 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.mul(var_WRK_NUMERIC2)).pow(new CbNumber("3"));
		System.out.println("07 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.div(var_WRK_NUMERIC2)).pow(new CbNumber("3"));
		System.out.println("08 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.add(new CbNumber(var_WRK_NUMERIC2.mul(new CbNumber("3"))));
		System.out.println("01 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.sub(new CbNumber(var_WRK_NUMERIC2.mul(new CbNumber("3"))));
		System.out.println("02 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.mul(var_WRK_NUMERIC2).mul(new CbNumber("3"));
		System.out.println("03 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.div(var_WRK_NUMERIC2).mul(new CbNumber("3"));
		System.out.println("04 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.add(var_WRK_NUMERIC2)).mul(new CbNumber("3"));
		System.out.println("05 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.sub(var_WRK_NUMERIC2)).mul(new CbNumber("3"));
		System.out.println("06 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.mul(var_WRK_NUMERIC2)).mul(new CbNumber("3"));
		System.out.println("07 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.div(var_WRK_NUMERIC2)).mul(new CbNumber("3"));
		System.out.println("08 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.add(new CbNumber(var_WRK_NUMERIC2.div(new CbNumber("3"))));
		System.out.println("01 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.sub(new CbNumber(var_WRK_NUMERIC2.div(new CbNumber("3"))));
		System.out.println("02 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.mul(var_WRK_NUMERIC2).div(new CbNumber("3"));
		System.out.println("03 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = var_WRK_NUMERIC1.div(var_WRK_NUMERIC2).div(new CbNumber("3"));
		System.out.println("04 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.add(var_WRK_NUMERIC2)).div(new CbNumber("3"));
		System.out.println("05 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.sub(var_WRK_NUMERIC2)).div(new CbNumber("3"));
		System.out.println("06 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.mul(var_WRK_NUMERIC2)).div(new CbNumber("3"));
		System.out.println("07 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT = new CbNumber(var_WRK_NUMERIC1.div(var_WRK_NUMERIC2)).div(new CbNumber("3"));
		System.out.println("08 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
	}
}
