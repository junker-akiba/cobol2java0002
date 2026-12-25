import junker.akiba.cblib.CbNumber;
import junker.akiba.cblib.CbNumeric;
import junker.akiba.cblib.CbFormat;
import junker.akiba.cblib.CbString;
import java.util.stream.Stream;
public class cobol_numeric0003 {
	static int	tmp_argIndex = 0;
	static CbNumeric.DivideResult	tmp_divideResult;
	static CbNumber	var_WRK_ARG_COUNT = new CbNumber(new CbFormat("9(4)"));
	static CbString		var_WRK_ARG_OPERATE = new CbString(new CbFormat("X(3)"));
	static CbString		var_WRK_ARG_NUMERIC1 = new CbString(new CbFormat("X(32)"));
	static CbString		var_WRK_ARG_NUMERIC2 = new CbString(new CbFormat("X(32)"));
	static CbNumber	var_WRK_NUMERIC1 = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_WRK_NUMERIC2 = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_WRK_RESULT = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_WRK_REMAINDER = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_W1 = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_W2 = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_W3 = new CbNumber(new CbFormat("S9(32)"));
	static CbNumber	var_C1 = new CbNumber(new CbFormat("S9(32)"), "1234");
	static CbNumber	var_C2 = new CbNumber(new CbFormat("S9(32)"), "-1234");
	static CbNumber	var_C3 = new CbNumber(new CbFormat("S9(32)"), "+1234");
	static CbString		var_S1 = new CbString(new CbFormat("X(10)"), "ABCDEFGHIJ");
	static CbString		var_S2 = new CbString(new CbFormat("X(10)"), "abcdefghij");
	static CbString		var_S3 = new CbString(new CbFormat("X(10)"), "1234567890");
	static CbNumber	var_M1 = new CbNumber(new CbFormat("-----9"));
	static CbNumber	var_M2 = new CbNumber(new CbFormat("ZZZZZ9"));
	static CbNumber	var_M3 = new CbNumber(new CbFormat("--,--9"));
	public static void main(String[] args) {
		var_W1.numeric = new CbNumeric("1234");
		var_W2.numeric = new CbNumeric("4321");
		if (!(CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0) && (!(CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0))) {
			System.out.println("01B NG");
		} else {
			System.out.println("01B OK");
		}
		if (!(CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0)) {
			System.out.println("01A OK");
		} else {
			System.out.println("01A NG");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0 || (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0))) {
			System.out.println("01 NG");
		} else {
			System.out.println("01 OK");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0 || (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0))) {
			System.out.println("01 NG");
		} else {
			System.out.println("01 OK");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 || (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0) && (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0)) {
			System.out.println("02 OK");
		} else {
			System.out.println("02 NG");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0) && (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0)) {
			System.out.println("03 NG");
		} else {
			System.out.println("03 OK");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 || (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0) && (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0)) {
			System.out.println("04 OK");
		} else {
			System.out.println("04 NG");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0) || (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0)) {
			System.out.println("05 OK");
		} else {
			System.out.println("05 NG");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0 || (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) >= 0))) {
			System.out.println("06 NG");
		} else {
			System.out.println("06 OK");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0)) {
			System.out.println("NG WRK-NUMERIC1 > 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 > 1234");
		}
		if (CbNumeric.compare(var_W1.numeric, new CbNumeric("1234")) > 0 && (CbNumeric.compare(var_W2.numeric, new CbNumeric("1234")) > 0)) {
			System.out.println("NG WRK-NUMERIC1 > 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 > 1234");
		}
		var_WRK_NUMERIC1.numeric = new CbNumeric("1234");
		var_WRK_NUMERIC2.numeric = new CbNumeric("4321");
		if (CbNumeric.compare(var_WRK_NUMERIC1.numeric, new CbNumeric("1234")) > 0) {
			System.out.println("NG WRK-NUMERIC1 > 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 > 1234");
		}
		if (CbNumeric.compare(var_WRK_NUMERIC1.numeric, new CbNumeric("1234")) < 0) {
			System.out.println("NG WRK-NUMERIC1 < 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 < 1234");
		}
		if (CbNumeric.compare(var_WRK_NUMERIC1.numeric, new CbNumeric("1234")) >= 0) {
			System.out.println("OK WRK-NUMERIC1 >= 1234");
		} else {
			System.out.println("NG WRK-NUMERIC1 >= 1234");
		}
		if (CbNumeric.compare(var_WRK_NUMERIC1.numeric, new CbNumeric("1234")) <= 0) {
			System.out.println("OK WRK-NUMERIC1 <= 1234");
		} else {
			System.out.println("NG WRK-NUMERIC1 <= 1234");
		}
		if (CbNumeric.compare(var_WRK_NUMERIC1.numeric, new CbNumeric("1234")) == 0) {
			System.out.println("OK WRK-NUMERIC1 = 1234");
		} else {
			System.out.println("NG WRK-NUMERIC1 = 1234");
		}
		if (CbNumeric.compare(var_WRK_NUMERIC1.numeric, new CbNumeric("1234")) != 0) {
			System.out.println("NG WRK-NUMERIC1 NOT = 1234");
		} else {
			System.out.println("OK WRK-NUMERIC1 NOT = 1234");
		}
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(var_WRK_NUMERIC2.numeric).add(var_WRK_NUMERIC1.numeric.add(new CbNumeric("3000")).add(new CbNumeric("2000")));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(var_WRK_NUMERIC2.numeric).add(var_WRK_NUMERIC1.numeric.add(new CbNumeric("3000")).div(new CbNumeric("2000")));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(var_WRK_NUMERIC2.numeric).mul(var_WRK_NUMERIC1.numeric.mul(new CbNumeric("3000")).div(new CbNumeric("2000")));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(var_WRK_NUMERIC2.numeric).mul(var_WRK_NUMERIC1.numeric.add(new CbNumeric("3000")).div(new CbNumeric("2000")));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = new CbNumeric("2000").add(new CbNumeric(var_WRK_ARG_NUMERIC1.toString()).add(new CbNumeric("10000")));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = new CbNumeric(var_WRK_ARG_NUMERIC1.toString()).add(new CbNumeric("10000"));
		System.out.println("WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.pow(new CbNumeric("3"));
		System.out.println("POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_NUMERIC1.numeric = new CbNumeric("123");
		var_WRK_NUMERIC2.numeric = new CbNumeric("12");
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(new CbNumeric(var_WRK_NUMERIC2.numeric.pow(new CbNumeric("3"))));
		System.out.println("01 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.sub(new CbNumeric(var_WRK_NUMERIC2.numeric.pow(new CbNumeric("3"))));
		System.out.println("02 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(new CbNumeric(var_WRK_NUMERIC2.numeric.pow(new CbNumeric("3"))));
		System.out.println("03 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.div(new CbNumeric(var_WRK_NUMERIC2.numeric.pow(new CbNumeric("3"))));
		System.out.println("04 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(var_WRK_NUMERIC2.numeric).pow(new CbNumeric("3"));
		System.out.println("05 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.sub(var_WRK_NUMERIC2.numeric).pow(new CbNumeric("3"));
		System.out.println("06 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(var_WRK_NUMERIC2.numeric).pow(new CbNumeric("3"));
		System.out.println("07 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.div(var_WRK_NUMERIC2.numeric).pow(new CbNumeric("3"));
		System.out.println("08 POWER WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(new CbNumeric(var_WRK_NUMERIC2.numeric.mul(new CbNumeric("3"))));
		System.out.println("01 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.sub(new CbNumeric(var_WRK_NUMERIC2.numeric.mul(new CbNumeric("3"))));
		System.out.println("02 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(var_WRK_NUMERIC2.numeric).mul(new CbNumeric("3"));
		System.out.println("03 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.div(var_WRK_NUMERIC2.numeric).mul(new CbNumeric("3"));
		System.out.println("04 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(var_WRK_NUMERIC2.numeric).mul(new CbNumeric("3"));
		System.out.println("05 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.sub(var_WRK_NUMERIC2.numeric).mul(new CbNumeric("3"));
		System.out.println("06 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(var_WRK_NUMERIC2.numeric).mul(new CbNumeric("3"));
		System.out.println("07 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.div(var_WRK_NUMERIC2.numeric).mul(new CbNumeric("3"));
		System.out.println("08 MUL WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(new CbNumeric(var_WRK_NUMERIC2.numeric.div(new CbNumeric("3"))));
		System.out.println("01 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.sub(new CbNumeric(var_WRK_NUMERIC2.numeric.div(new CbNumeric("3"))));
		System.out.println("02 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(var_WRK_NUMERIC2.numeric).div(new CbNumeric("3"));
		System.out.println("03 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.div(var_WRK_NUMERIC2.numeric).div(new CbNumeric("3"));
		System.out.println("04 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.add(var_WRK_NUMERIC2.numeric).div(new CbNumeric("3"));
		System.out.println("05 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.sub(var_WRK_NUMERIC2.numeric).div(new CbNumeric("3"));
		System.out.println("06 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.mul(var_WRK_NUMERIC2.numeric).div(new CbNumeric("3"));
		System.out.println("07 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		var_WRK_RESULT.numeric = var_WRK_NUMERIC1.numeric.div(var_WRK_NUMERIC2.numeric).div(new CbNumeric("3"));
		System.out.println("08 DIV WRK-RESULT: " + var_WRK_RESULT.toString());
		System.out.println("10 C1: " + var_C1.toString());
		System.out.println("11 C2: " + var_C2.toString());
		System.out.println("12 C3: " + var_C3.toString());
		System.out.println("13 S1: " + var_S1.toString());
		System.out.println("14 S2: " + var_S2.toString());
		System.out.println("15 S3: " + var_S3.toString());
		var_W1.numeric = new CbNumeric(var_S3.toString());
		System.out.println("16 W1: " + var_W1.toString());
		var_W2.numeric = new CbNumeric(new CbString("12345").toString());
		System.out.println("17 W2: " + var_W2.toString());
		var_W3.numeric = new CbNumeric(new CbString("12345") + new CbString("123").toString());
		System.out.println("18 W3: " + var_W3.toString());
		var_M1.numeric.load(var_C1.toString());
		System.out.println("19 M1: " + var_M1.toString());
		var_M2.numeric.load(var_C2.toString());
		System.out.println("19 M2: " + var_M2.toString());
		var_M3.numeric.load(var_C3.toString());
		System.out.println("19 M3: " + var_M3.toString());
		var_M1.numeric.load("2345");
		var_M2.numeric.load("2345");
		var_M3.numeric.load("2345");
		System.out.println("20 M1 M2 M3: " + var_M1.toString() + var_M2.toString() + var_M3.toString());
	}
}
