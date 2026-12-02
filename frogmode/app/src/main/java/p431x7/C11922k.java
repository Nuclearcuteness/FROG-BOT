package p431x7;

import p042E7.C0943p;
import p195W6.AbstractC5444k;

/* renamed from: x7.k */
/* loaded from: classes.dex */
public class C11922k {

    /* renamed from: a */
    public final C0943p f50382a;

    /* renamed from: b */
    public boolean f50383b = true;

    public C11922k(C0943p c0943p) {
        this.f50382a = c0943p;
    }

    /* renamed from: a */
    public void mo19136a() {
        this.f50383b = true;
    }

    /* renamed from: b */
    public void mo19137b() {
        this.f50383b = false;
    }

    /* renamed from: c */
    public void mo19138c() {
        this.f50383b = false;
    }

    /* renamed from: d */
    public void mo19139d(byte b8) {
        this.f50382a.m2040j(String.valueOf(b8));
    }

    /* renamed from: e */
    public final void m19140e(char c6) {
        C0943p c0943p = this.f50382a;
        c0943p.m2034d(c0943p.f3375n, 1);
        char[] cArr = (char[]) c0943p.f3376o;
        int i8 = c0943p.f3375n;
        c0943p.f3375n = i8 + 1;
        cArr[i8] = c6;
    }

    /* renamed from: f */
    public void mo19141f(int i8) {
        this.f50382a.m2040j(String.valueOf(i8));
    }

    /* renamed from: g */
    public void mo19142g(long j8) {
        this.f50382a.m2040j(String.valueOf(j8));
    }

    /* renamed from: h */
    public final void m19143h(String str) {
        AbstractC5444k.m9028h(str, "v");
        this.f50382a.m2040j(str);
    }

    /* renamed from: i */
    public void mo19144i(short s7) {
        this.f50382a.m2040j(String.valueOf(s7));
    }

    /* renamed from: j */
    public void mo19145j(String str) {
        int i8;
        AbstractC5444k.m9028h(str, "value");
        C0943p c0943p = this.f50382a;
        c0943p.m2034d(c0943p.f3375n, str.length() + 2);
        char[] cArr = (char[]) c0943p.f3376o;
        int i9 = c0943p.f3375n;
        int i10 = i9 + 1;
        cArr[i9] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i10);
        int i11 = length + i10;
        int i12 = i10;
        while (i12 < i11) {
            char c6 = cArr[i12];
            byte[] bArr = AbstractC11910J.f50346b;
            if (c6 < bArr.length && bArr[c6] != 0) {
                int length2 = str.length();
                for (int i13 = i12 - i10; i13 < length2; i13++) {
                    c0943p.m2034d(i12, 2);
                    char charAt = str.charAt(i13);
                    byte[] bArr2 = AbstractC11910J.f50346b;
                    if (charAt < bArr2.length) {
                        byte b8 = bArr2[charAt];
                        if (b8 == 0) {
                            i8 = i12 + 1;
                            ((char[]) c0943p.f3376o)[i12] = charAt;
                        } else {
                            if (b8 == 1) {
                                String str2 = AbstractC11910J.f50345a[charAt];
                                AbstractC5444k.m9025e(str2);
                                c0943p.m2034d(i12, str2.length());
                                str2.getChars(0, str2.length(), (char[]) c0943p.f3376o, i12);
                                int length3 = str2.length() + i12;
                                c0943p.f3375n = length3;
                                i12 = length3;
                            } else {
                                char[] cArr2 = (char[]) c0943p.f3376o;
                                cArr2[i12] = '\\';
                                cArr2[i12 + 1] = (char) b8;
                                i12 += 2;
                                c0943p.f3375n = i12;
                            }
                        }
                    } else {
                        i8 = i12 + 1;
                        ((char[]) c0943p.f3376o)[i12] = charAt;
                    }
                    i12 = i8;
                }
                c0943p.m2034d(i12, 1);
                ((char[]) c0943p.f3376o)[i12] = '\"';
                c0943p.f3375n = i12 + 1;
                return;
            }
            i12++;
        }
        cArr[i11] = '\"';
        c0943p.f3375n = i11 + 1;
    }

    /* renamed from: k */
    public void mo19146k() {
    }

    /* renamed from: l */
    public void mo19147l() {
    }
}
