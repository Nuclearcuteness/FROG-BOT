package p304j$.time.format;

import p304j$.time.C8388b;

/* renamed from: j$.time.format.l */
/* loaded from: classes2.dex */
public final class C8447l implements InterfaceC8440e {

    /* renamed from: a */
    public final InterfaceC8440e f36223a;

    /* renamed from: b */
    public final int f36224b;

    /* renamed from: c */
    public final char f36225c;

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: q */
    public final int mo14289q(C8458w c8458w, CharSequence charSequence, int i8) {
        boolean z8 = c8458w.f36265c;
        if (i8 > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i8 == charSequence.length()) {
            return ~i8;
        }
        int i9 = this.f36224b + i8;
        if (i9 > charSequence.length()) {
            if (z8) {
                return ~i8;
            }
            i9 = charSequence.length();
        }
        int i10 = i8;
        while (i10 < i9 && c8458w.m14330a(charSequence.charAt(i10), this.f36225c)) {
            i10++;
        }
        int mo14289q = this.f36223a.mo14289q(c8458w, charSequence.subSequence(0, i9), i10);
        return (mo14289q == i9 || !z8) ? mo14289q : ~(i8 + i10);
    }

    public C8447l(InterfaceC8440e interfaceC8440e, int i8, char c6) {
        this.f36223a = interfaceC8440e;
        this.f36224b = i8;
        this.f36225c = c6;
    }

    @Override // p304j$.time.format.InterfaceC8440e
    /* renamed from: o */
    public final boolean mo14288o(C8461z c8461z, StringBuilder sb) {
        int length = sb.length();
        if (!this.f36223a.mo14288o(c8461z, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i8 = this.f36224b;
        if (length2 <= i8) {
            for (int i9 = 0; i9 < i8 - length2; i9++) {
                sb.insert(length, this.f36225c);
            }
            return true;
        }
        throw new C8388b("Cannot print as output of " + length2 + " characters exceeds pad width of " + i8);
    }

    public final String toString() {
        String str;
        char c6 = this.f36225c;
        if (c6 == ' ') {
            str = ")";
        } else {
            str = ",'" + c6 + "')";
        }
        return "Pad(" + this.f36223a + "," + this.f36224b + str;
    }
}
