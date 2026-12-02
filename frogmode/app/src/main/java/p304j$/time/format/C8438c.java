package p304j$.time.format;

/* renamed from: j$.time.format.c */
/* loaded from: classes2.dex */
public final class C8438c implements InterfaceC8440e {

    /* renamed from: a */
    public final char f36203a;

    public C8438c(char c6) {
        this.f36203a = c6;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        sb.append(this.f36203a);
        return true;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        if (i8 == charSequence.length()) {
            return ~i8;
        }
        char charAt = charSequence.charAt(i8);
        char c6 = this.f36203a;
        return (charAt == c6 || (!c8458w.f36264b && (Character.toUpperCase(charAt) == Character.toUpperCase(c6) || Character.toLowerCase(charAt) == Character.toLowerCase(c6)))) ? i8 + 1 : ~i8;
    }

    public final String toString() {
        char c6 = this.f36203a;
        if (c6 == '\'') {
            return "''";
        }
        return "'" + c6 + "'";
    }
}
