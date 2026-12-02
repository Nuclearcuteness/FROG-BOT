package p431x7;

/* renamed from: x7.i */
/* loaded from: classes.dex */
public final class C11920i {

    /* renamed from: a */
    public static final char[] f50375a = new char[117];

    /* renamed from: b */
    public static final byte[] f50376b = new byte[126];

    static {
        int i8 = 0;
        for (int i9 = 0; i9 < 32; i9++) {
        }
        m19134a('b', 8);
        m19134a('t', 9);
        m19134a('n', 10);
        m19134a('f', 12);
        m19134a('r', 13);
        m19134a('/', 47);
        m19134a('\"', 34);
        m19134a('\\', 92);
        while (true) {
            byte[] bArr = f50376b;
            if (i8 >= 33) {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
            bArr[i8] = Byte.MAX_VALUE;
            i8++;
        }
    }

    /* renamed from: a */
    public static void m19134a(char c6, int i8) {
        if (c6 != 'u') {
            f50375a[c6] = (char) i8;
        }
    }
}
