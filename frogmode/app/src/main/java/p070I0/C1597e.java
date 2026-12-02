package p070I0;

/* renamed from: I0.e */
/* loaded from: classes3.dex */
public final class C1597e extends AbstractC1588b {

    /* renamed from: c */
    public static C1597e f5631c;

    @Override // p070I0.AbstractC1588b
    /* renamed from: f */
    public final int[] mo3514f(int i8) {
        int length = m3519k().length();
        if (length <= 0 || i8 >= length) {
            return null;
        }
        if (i8 < 0) {
            i8 = 0;
        }
        while (i8 < length && m3519k().charAt(i8) == '\n' && (m3519k().charAt(i8) == '\n' || (i8 != 0 && m3519k().charAt(i8 - 1) != '\n'))) {
            i8++;
        }
        if (i8 >= length) {
            return null;
        }
        int i9 = i8 + 1;
        while (i9 < length && !m3535p(i9)) {
            i9++;
        }
        return m3518j(i8, i9);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        return null;
     */
    @Override // p070I0.AbstractC1588b
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int[] mo3522n(int i8) {
        int length = m3519k().length();
        if (length <= 0 || i8 <= 0) {
            return null;
        }
        if (i8 > length) {
            i8 = length;
        }
        while (i8 > 0 && m3519k().charAt(i8 - 1) == '\n' && !m3535p(i8)) {
            i8--;
        }
        int i9 = i8 - 1;
        while (i9 > 0 && (m3519k().charAt(i9) == '\n' || (i9 != 0 && m3519k().charAt(i9 - 1) != '\n'))) {
            i9--;
        }
        return m3518j(i9, i8);
    }

    /* renamed from: p */
    public final boolean m3535p(int i8) {
        if (i8 <= 0 || m3519k().charAt(i8 - 1) == '\n') {
            return false;
        }
        return i8 == m3519k().length() || m3519k().charAt(i8) == '\n';
    }
}
