package p112N;

import p129P.AbstractC3489c;
import p137Q0.C3613I;
import p172U1.C4695k;
import p188W.AbstractC5147m;
import p194W5.AbstractC5427e;
import p391s6.C10892c;

/* renamed from: N.m */
/* loaded from: classes3.dex */
public final class C3139m {

    /* renamed from: a */
    public final /* synthetic */ int f11240a;

    /* renamed from: b */
    public int f11241b;

    /* renamed from: c */
    public int f11242c;

    /* renamed from: d */
    public int f11243d;

    /* renamed from: e */
    public Object f11244e;

    public /* synthetic */ C3139m(int i8, byte b8) {
        this.f11240a = i8;
    }

    /* renamed from: a */
    public C3140n m5529a(int i8) {
        return new C3140n(AbstractC5427e.m8942z((C3613I) this.f11244e, i8), i8, 1L);
    }

    /* renamed from: b */
    public int m5530b(int i8, int i9) {
        C10892c c10892c;
        int i10;
        if (i8 == 0) {
            return i9;
        }
        if (i9 == 0) {
            return i8;
        }
        int i11 = i8;
        while (true) {
            c10892c = ((C10892c[]) this.f11244e)[i11 >> 1];
            i10 = i11 & 1;
            int i12 = i10 == 0 ? c10892c.f46303b : c10892c.f46304c;
            if (i12 == 0) {
                break;
            }
            i11 = i12;
        }
        if (i10 == 0) {
            c10892c.f46303b = i9;
            return i8;
        }
        c10892c.f46304c = i9;
        return i8;
    }

    /* renamed from: c */
    public C4695k m5531c() {
        AbstractC3489c.m6489z(this.f11242c <= this.f11243d);
        return new C4695k(this);
    }

    /* renamed from: d */
    public int m5532d() {
        return this.f11243d - this.f11242c;
    }

    /* renamed from: e */
    public void m5533e(int i8, int i9) {
        while (i8 != 0) {
            C10892c c10892c = ((C10892c[]) this.f11244e)[i8 >> 1];
            if ((i8 & 1) == 0) {
                i8 = c10892c.f46303b;
                c10892c.f46303b = i9;
            } else {
                i8 = c10892c.f46304c;
                c10892c.f46304c = i9;
            }
        }
    }

    public String toString() {
        switch (this.f11240a) {
            case 0:
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                int i8 = this.f11241b;
                sb.append(i8);
                sb.append('-');
                C3613I c3613i = (C3613I) this.f11244e;
                sb.append(AbstractC5427e.m8942z(c3613i, i8));
                sb.append(',');
                int i9 = this.f11242c;
                sb.append(i9);
                sb.append('-');
                sb.append(AbstractC5427e.m8942z(c3613i, i9));
                sb.append("), prevOffset=");
                return AbstractC5147m.m8446q(sb, this.f11243d, ')');
            case 1:
            default:
                return super.toString();
            case 2:
                return "";
            case 3:
                StringBuilder sb2 = new StringBuilder();
                for (int i10 = 0; i10 < this.f11241b; i10++) {
                    int length = sb2.length();
                    sb2.append(i10);
                    if (i10 == this.f11242c) {
                        sb2.append('*');
                    }
                    sb2.append("        ".substring(sb2.length() - length));
                    sb2.append(((C10892c[]) this.f11244e)[i10]);
                    sb2.append('\n');
                }
                return sb2.toString();
        }
    }

    public C3139m(int i8) {
        this.f11240a = 1;
        this.f11241b = i8;
    }

    public C3139m(int i8, int i9, int i10, C3613I c3613i) {
        this.f11240a = 0;
        this.f11241b = i8;
        this.f11242c = i9;
        this.f11243d = i10;
        this.f11244e = c3613i;
    }
}
