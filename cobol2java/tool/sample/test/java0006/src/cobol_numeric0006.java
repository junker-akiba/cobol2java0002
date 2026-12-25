import junker.akiba.cblib.CbNumber;
import junker.akiba.cblib.CbNumeric;
import junker.akiba.cblib.CbFormat;
import junker.akiba.cblib.CbString;
import java.util.stream.Stream;
public class cobol_numeric0006 {
	static int	tmp_argIndex = 0;
	static CbNumeric.DivideResult	tmp_divideResult;
	static CbString		var_ITEM_AxSRC_REC = new CbString(new CbFormat("X(5)"), "AAAA");
	static CbString		var_ITEM_BxSRC_REC = new CbString(new CbFormat("X(5)"), "BBBB");
	static CbString		var_SRC_ITEM_AxSRC_REC = new CbString(new CbFormat("X(5)"), "CCCC");
	static CbString		var_SRC_ITEM_BxSRC_REC = new CbString(new CbFormat("X(5)"), "DDDD");
	static CbString		var_ITEM_XxDST_REC = new CbString(new CbFormat("X(7)"), "xxxx");
	static CbString		var_ITEM_AxDST_REC = new CbString(new CbFormat("X(7)"), "aaaa");
	static CbString		var_ITEM_BxDST_REC = new CbString(new CbFormat("X(7)"), "bbbb");
	static CbString		var_DST_ITEM_AxDST_REC = new CbString(new CbFormat("X(5)"), "aaAA");
	static CbString		var_DST_ITEM_BxDST_REC = new CbString(new CbFormat("X(5)"), "bbBB");
	static CbString		var_ITEM_CxDST_REC = new CbString(new CbFormat("X(5)"), "cccc");
	static CbString		var_ITEM_DxDST_REC = new CbString(new CbFormat("X(5)"), "dddd");
	static CbString		var_ITEM_XxDST_INIT_REC = new CbString(new CbFormat("X(7)"), "xxxx");
	static CbString		var_ITEM_AxDST_INIT_REC = new CbString(new CbFormat("X(7)"), "aaaa");
	static CbString		var_ITEM_BxDST_INIT_REC = new CbString(new CbFormat("X(7)"), "bbbb");
	static CbString		var_DST_ITEM_AxDST_INIT_REC = new CbString(new CbFormat("X(5)"), "aaAA");
	static CbString		var_DST_ITEM_BxDST_INIT_REC = new CbString(new CbFormat("X(5)"), "bbBB");
	static CbString		var_ITEM_CxDST_INIT_REC = new CbString(new CbFormat("X(5)"), "cccc");
	static CbString		var_ITEM_DxDST_INIT_REC = new CbString(new CbFormat("X(5)"), "dddd");
	static CbString[]	var_ITEM_AxSRC_REC3 = Stream.generate(() -> new CbString(new CbFormat("X(5)"), "AAAA")).limit(3).toArray(CbString[]::new);
	static CbString[]	var_ITEM_BxSRC_REC3 = Stream.generate(() -> new CbString(new CbFormat("X(5)"), "BBBB")).limit(3).toArray(CbString[]::new);
	static CbString[]	var_ITEM_AxDST_REC3 = Stream.generate(() -> new CbString(new CbFormat("X(5)"), "aaaa")).limit(3).toArray(CbString[]::new);
	static CbString[]	var_ITEM_BxDST_REC3 = Stream.generate(() -> new CbString(new CbFormat("X(5)"), "bbbb")).limit(3).toArray(CbString[]::new);
	static CbString[]	var_ITEM_AxDST_INIT_REC3 = Stream.generate(() -> new CbString(new CbFormat("X(5)"), "aaaa")).limit(3).toArray(CbString[]::new);
	static CbString[]	var_ITEM_BxDST_INIT_REC3 = Stream.generate(() -> new CbString(new CbFormat("X(5)"), "bbbb")).limit(3).toArray(CbString[]::new);
	static CbString		var_STR_DATA_A = new CbString(new CbFormat("X(7)"));
	static CbString		var_STR_DATA_B = new CbString(new CbFormat("X(7)"), "AAAA");
	static CbString[]	var_STR_DATA_C = Stream.generate(() -> new CbString(new CbFormat("X(7)"), "")).limit(3).toArray(CbString[]::new);
	static CbString[]	var_STR_DATA_D = Stream.generate(() -> new CbString(new CbFormat("X(7)"), "AAAA")).limit(3).toArray(CbString[]::new);
	static CbNumber	var_WK_DATA_A = new CbNumber(new CbFormat("9(10)"));
	static CbNumber	var_WK_DATA_B = new CbNumber(new CbFormat("9(10)"));
	public static void main(String[] args) {
		var_WK_DATA_A.numeric.load("1");
		for (int loop1=0; loop1 < new CbNumeric("10").toInt(); loop1++){
			var_WK_DATA_B.numeric.load("1");
			for (int loop2=0; loop2 < new CbNumeric("10").toInt(); loop2++){
				System.out.println("PERFORM : " + "  A=" + var_WK_DATA_A.toString() + "  B=" + var_WK_DATA_B.toString());
				var_WK_DATA_B.numeric = var_WK_DATA_B.numeric.add(new CbNumeric("1"));
			}
			var_WK_DATA_A.numeric = var_WK_DATA_A.numeric.add(new CbNumeric("1"));
		}
	}
}
