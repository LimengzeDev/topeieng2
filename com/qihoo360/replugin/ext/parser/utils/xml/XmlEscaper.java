package com.qihoo360.replugin.ext.parser.utils.xml;

public class XmlEscaper {
    public static final CharSequenceTranslator a;

    static {
        r2 = new CharSequenceTranslator[6];
        r6 = new String[31][];
        String str = "";
        r6[0] = new String[]{"\u0000", str};
        r6[1] = new String[]{"\u0001", str};
        r6[2] = new String[]{"\u0002", str};
        r6[3] = new String[]{"\u0003", str};
        r6[4] = new String[]{"\u0004", str};
        r6[5] = new String[]{"\u0005", str};
        r6[6] = new String[]{"\u0006", str};
        r6[7] = new String[]{"\u0007", str};
        r6[8] = new String[]{"\b", str};
        r6[9] = new String[]{"\u000b", str};
        r6[10] = new String[]{"\f", str};
        r6[11] = new String[]{"\u000e", str};
        r6[12] = new String[]{"\u000f", str};
        r6[13] = new String[]{"\u0010", str};
        r6[14] = new String[]{"\u0011", str};
        r6[15] = new String[]{"\u0012", str};
        r6[16] = new String[]{"\u0013", str};
        r6[17] = new String[]{"\u0014", str};
        r6[18] = new String[]{"\u0015", str};
        r6[19] = new String[]{"\u0016", str};
        r6[20] = new String[]{"\u0017", str};
        r6[21] = new String[]{"\u0018", str};
        r6[22] = new String[]{"\u0019", str};
        r6[23] = new String[]{"\u001a", str};
        r6[24] = new String[]{"\u001b", str};
        r6[25] = new String[]{"\u001c", str};
        r6[26] = new String[]{"\u001d", str};
        r6[27] = new String[]{"\u001e", str};
        r6[28] = new String[]{"\u001f", str};
        r6[29] = new String[]{"￾", str};
        r6[30] = new String[]{"￿", str};
        r2[2] = new LookupTranslator(r6);
        r2[3] = NumericEntityEscaper.e(127, 132);
        r2[4] = NumericEntityEscaper.e(134, 159);
        r2[5] = new UnicodeUnpairedSurrogateRemover();
        a = new AggregateTranslator(r2);
    }

    public static int a(String str) {
        return a.b(str);
    }
}