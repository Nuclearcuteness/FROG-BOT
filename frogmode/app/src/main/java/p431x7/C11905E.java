package p431x7;

import p050F6.AbstractC1145n;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p419w3.C11728C;

/* renamed from: x7.E */
/* loaded from: classes3.dex */
public class C11905E extends AbstractC11912a {

    /* renamed from: e */
    public final C11728C f50323e;

    /* renamed from: f */
    public int f50324f = 128;

    /* renamed from: g */
    public final C11916e f50325g;

    public C11905E(C11728C c11728c, char[] cArr) {
        this.f50323e = c11728c;
        this.f50325g = new C11916e(cArr);
        m19080F(0);
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: A */
    public int mo19078A() {
        int mo19089z;
        char c6;
        int i8 = this.f50355a;
        while (true) {
            mo19089z = mo19089z(i8);
            if (mo19089z == -1 || !((c6 = this.f50325g.f50370m[mo19089z]) == ' ' || c6 == '\n' || c6 == '\r' || c6 == '\t')) {
                break;
            }
            i8 = mo19089z + 1;
        }
        this.f50355a = mo19089z;
        return mo19089z;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: B */
    public final String mo19079B(int i8, int i9) {
        C11916e c11916e = this.f50325g;
        return AbstractC7056w.m12396y0(c11916e.f50370m, i8, Math.min(i9, c11916e.f50371n));
    }

    /* renamed from: F */
    public final void m19080F(int i8) {
        C11916e c11916e = this.f50325g;
        char[] cArr = c11916e.f50370m;
        if (i8 != 0) {
            int i9 = this.f50355a;
            AbstractC1145n.m2267a0(cArr, cArr, 0, i9, i9 + i8);
        }
        int i10 = c11916e.f50371n;
        while (true) {
            if (i8 == i10) {
                break;
            }
            C11728C c11728c = this.f50323e;
            c11728c.getClass();
            int m19135a = ((C11921j) c11728c.f49597n).m19135a(cArr, i8, i10 - i8);
            if (m19135a == -1) {
                c11916e.f50371n = Math.min(c11916e.f50370m.length, i8);
                this.f50324f = -1;
                break;
            }
            i8 += m19135a;
        }
        this.f50355a = 0;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: b */
    public final void mo19081b(int i8, int i9) {
        this.f50358d.append(this.f50325g.f50370m, i8, i9 - i8);
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: c */
    public boolean mo19082c() {
        mo19086o();
        int i8 = this.f50355a;
        while (true) {
            int mo19089z = mo19089z(i8);
            if (mo19089z == -1) {
                this.f50355a = mo19089z;
                return false;
            }
            char c6 = this.f50325g.f50370m[mo19089z];
            if (c6 != ' ' && c6 != '\n' && c6 != '\r' && c6 != '\t') {
                this.f50355a = mo19089z;
                return AbstractC11912a.m19095v(c6);
            }
            i8 = mo19089z + 1;
        }
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: e */
    public final String mo19083e() {
        char[] cArr;
        mo19085h('\"');
        int i8 = this.f50355a;
        C11916e c11916e = this.f50325g;
        int i9 = c11916e.f50371n;
        int i10 = i8;
        while (true) {
            cArr = c11916e.f50370m;
            if (i10 >= i9) {
                i10 = -1;
                break;
            }
            if (cArr[i10] == '\"') {
                break;
            }
            i10++;
        }
        if (i10 == -1) {
            int mo19089z = mo19089z(i8);
            if (mo19089z != -1) {
                return m19104k(c11916e, this.f50355a, mo19089z);
            }
            m19110s((byte) 1, true);
            throw null;
        }
        for (int i11 = i8; i11 < i10; i11++) {
            if (cArr[i11] == '\\') {
                return m19104k(c11916e, this.f50355a, i11);
            }
        }
        this.f50355a = i10 + 1;
        return AbstractC7056w.m12396y0(cArr, i8, Math.min(i10, c11916e.f50371n));
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: f */
    public byte mo19084f() {
        mo19086o();
        int i8 = this.f50355a;
        while (true) {
            int mo19089z = mo19089z(i8);
            if (mo19089z == -1) {
                this.f50355a = mo19089z;
                return (byte) 10;
            }
            int i9 = mo19089z + 1;
            byte m19154g = AbstractC11931t.m19154g(this.f50325g.f50370m[mo19089z]);
            if (m19154g != 3) {
                this.f50355a = i9;
                return m19154g;
            }
            i8 = i9;
        }
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: h */
    public void mo19085h(char c6) {
        mo19086o();
        int i8 = this.f50355a;
        while (true) {
            int mo19089z = mo19089z(i8);
            if (mo19089z == -1) {
                this.f50355a = mo19089z;
                m19098E(c6);
                throw null;
            }
            int i9 = mo19089z + 1;
            char c8 = this.f50325g.f50370m[mo19089z];
            if (c8 != ' ' && c8 != '\n' && c8 != '\r' && c8 != '\t') {
                this.f50355a = i9;
                if (c8 == c6) {
                    return;
                }
                m19098E(c6);
                throw null;
            }
            i8 = i9;
        }
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: o */
    public final void mo19086o() {
        int i8 = this.f50325g.f50371n - this.f50355a;
        if (i8 > this.f50324f) {
            return;
        }
        m19080F(i8);
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: u */
    public final CharSequence mo19087u() {
        return this.f50325g;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: w */
    public final String mo19088w(String str, boolean z8) {
        AbstractC5444k.m9028h(str, "keyToMatch");
        return null;
    }

    @Override // p431x7.AbstractC11912a
    /* renamed from: z */
    public final int mo19089z(int i8) {
        C11916e c11916e = this.f50325g;
        if (i8 < c11916e.f50371n) {
            return i8;
        }
        this.f50355a = i8;
        mo19086o();
        return (this.f50355a != 0 || c11916e.length() == 0) ? -1 : 0;
    }
}
