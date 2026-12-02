import junker.akiba.cblib.CbNumeric;
public class cobol_numeric {
	static int	tmp_argIndex = 0;
	static CbNumeric	tmp_A = new CbNumeric();
	static CbNumeric	tmp_B = new CbNumeric();
	static CbNumeric	tmp_C = new CbNumeric();
	static CbNumeric	tmp_D = new CbNumeric();
	static CbNumeric.DivideResult	tmp_divResult = new CbNumeric.DivideResult();
	static int	var_WRK_ARG_COUNT = 0;
	static String		var_WRK_ARG_OPERATE = "";
	static String		var_WRK_ARG_NUMERIC1 = "";
	static String		var_WRK_ARG_NUMERIC2 = "";
	static CbNumeric	var_WRK_NUMERIC1 = new CbNumeric();
	static CbNumeric	var_WRK_NUMERIC2 = new CbNumeric();
	static CbNumeric	var_WRK_RESULT = new CbNumeric();
	static CbNumeric	var_WRK_REMAINDER = new CbNumeric();
	public static void main(String[] args) {
		var_WRK_ARG_COUNT = args.length;
		if (var_WRK_ARG_COUNT < 3) {
			System.out.println("USAGE : COBOL-NUMERIC OPERATE NUMERIC1 NUMERIC2");
			System.out.println("OPERATE = ADD|SUB|MUL|DIV");
		} else {
			var_WRK_ARG_OPERATE = args[tmp_argIndex++];
			System.out.println("OPERATE: " + var_WRK_ARG_OPERATE);
			var_WRK_ARG_NUMERIC1 = args[tmp_argIndex++];
			var_WRK_NUMERIC1.load(var_WRK_ARG_NUMERIC1);
			System.out.println("NUMERIC1: " + var_WRK_NUMERIC1.save());
			var_WRK_ARG_NUMERIC2 = args[tmp_argIndex++];
			var_WRK_NUMERIC2.load(var_WRK_ARG_NUMERIC2);
			System.out.println("NUMERIC2: " + var_WRK_NUMERIC2.save());
			switch (var_WRK_ARG_OPERATE) {
			case "ADD":
				tmp_A.load(var_WRK_NUMERIC2.save()); tmp_B.load(var_WRK_NUMERIC1.save()); var_WRK_RESULT = CbNumeric.add(tmp_A, tmp_B);
				break;
			case "SUB":
				tmp_A.load(var_WRK_NUMERIC1.save()); tmp_B.load(var_WRK_NUMERIC2.save()); var_WRK_RESULT = CbNumeric.subtract(tmp_A, tmp_B);
				break;
			case "MUL":
				tmp_A.load(var_WRK_NUMERIC1.save()); tmp_B.load(var_WRK_NUMERIC2.save()); var_WRK_RESULT = CbNumeric.multiply(tmp_A, tmp_B);
				break;
			case "DIV":
				tmp_A.load(var_WRK_NUMERIC1.save()); tmp_B.load(var_WRK_NUMERIC2.save()); tmp_divResult = CbNumeric.divide(tmp_A, tmp_B); var_WRK_RESULT = tmp_divResult.quotient; var_WRK_REMAINDER = tmp_divResult.remainder;
				System.out.println("REMAINDER: " + var_WRK_REMAINDER.save());
			}
			System.out.println("RESULT: " + var_WRK_RESULT.save());
		}
	}
}
