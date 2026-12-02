package p068H7;

import p016B7.AbstractC0387c;
import p100L4.C2792A;
import p136P7.C3591m;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* renamed from: H7.f */
/* loaded from: classes.dex */
public abstract class AbstractC1496f {

    /* renamed from: a */
    public static final C3591m f5249a;

    /* renamed from: b */
    public static final String[] f5250b;

    /* renamed from: c */
    public static final String[] f5251c;

    /* renamed from: d */
    public static final String[] f5252d;

    static {
        C3591m c3591m = C3591m.f12992p;
        f5249a = C2792A.m5107l("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f5250b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f5251c = new String[64];
        String[] strArr = new String[256];
        for (int i8 = 0; i8 < 256; i8++) {
            String binaryString = Integer.toBinaryString(i8);
            AbstractC5444k.m9027g(binaryString, "toBinaryString(it)");
            strArr[i8] = AbstractC7056w.m12389G0(AbstractC0387c.m940j("%8s", binaryString), ' ', '0');
        }
        f5252d = strArr;
        String[] strArr2 = f5251c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i9 = iArr[0];
        strArr2[i9 | 8] = AbstractC5147m.m8448s(new StringBuilder(), strArr2[i9], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = iArr2[i10];
            int i12 = iArr[0];
            String[] strArr3 = f5251c;
            int i13 = i12 | i11;
            strArr3[i13] = strArr3[i12] + '|' + strArr3[i11];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i12]);
            sb.append('|');
            strArr3[i13 | 8] = AbstractC5147m.m8448s(sb, strArr3[i11], "|PADDED");
        }
        int length = f5251c.length;
        for (int i14 = 0; i14 < length; i14++) {
            String[] strArr4 = f5251c;
            if (strArr4[i14] == null) {
                strArr4[i14] = f5252d[i14];
            }
        }
    }

    /* renamed from: a */
    public static String m3214a(int i8, int i9, int i10, boolean z8, int i11) {
        String str;
        String str2;
        String[] strArr = f5250b;
        String m940j = i10 < strArr.length ? strArr[i10] : AbstractC0387c.m940j("0x%02x", Integer.valueOf(i10));
        if (i11 == 0) {
            str = "";
        } else {
            String[] strArr2 = f5252d;
            if (i10 != 2 && i10 != 3) {
                if (i10 == 4 || i10 == 6) {
                    str = i11 == 1 ? "ACK" : strArr2[i11];
                } else if (i10 != 7 && i10 != 8) {
                    String[] strArr3 = f5251c;
                    if (i11 < strArr3.length) {
                        str2 = strArr3[i11];
                        AbstractC5444k.m9025e(str2);
                    } else {
                        str2 = strArr2[i11];
                    }
                    str = (i10 != 5 || (i11 & 4) == 0) ? (i10 != 0 || (i11 & 32) == 0) ? str2 : AbstractC7056w.m12388F0(str2, "PRIORITY", "COMPRESSED", false) : AbstractC7056w.m12388F0(str2, "HEADERS", "PUSH_PROMISE", false);
                }
            }
            str = strArr2[i11];
        }
        return AbstractC0387c.m940j("%s 0x%08x %5d %-13s %s", z8 ? "<<" : ">>", Integer.valueOf(i8), Integer.valueOf(i9), m940j, str);
    }
}
