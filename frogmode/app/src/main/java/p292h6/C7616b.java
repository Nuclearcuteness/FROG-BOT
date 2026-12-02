package p292h6;

/* renamed from: h6.b */
/* loaded from: classes3.dex */
public final class C7616b extends AbstractC7615a {

    /* renamed from: m */
    public final char f31420m;

    public C7616b(char c6) {
        this.f31420m = c6;
    }

    @Override // p292h6.AbstractC7615a
    /* renamed from: a */
    public final boolean mo13196a(char c6) {
        return c6 == this.f31420m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CharMatcher.is('");
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        char c6 = this.f31420m;
        for (int i8 = 0; i8 < 4; i8++) {
            cArr[5 - i8] = "0123456789ABCDEF".charAt(c6 & 15);
            c6 = (char) (c6 >> 4);
        }
        sb.append(String.copyValueOf(cArr));
        sb.append("')");
        return sb.toString();
    }
}
