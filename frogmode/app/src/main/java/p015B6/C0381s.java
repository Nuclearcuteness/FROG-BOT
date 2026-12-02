package p015B6;

import java.util.List;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p350o0.C10336f;
import p359p0.C10505M;
import p395t2.AbstractC10980c;

/* renamed from: B6.s */
/* loaded from: classes3.dex */
public final class C0381s {

    /* renamed from: a */
    public final float f1301a;

    /* renamed from: b */
    public final float f1302b;

    /* renamed from: c */
    public final List f1303c;

    /* renamed from: d */
    public final long f1304d;

    /* renamed from: e */
    public final C10505M f1305e;

    public C0381s(float f8, float f9, List list, long j8, C10505M c10505m) {
        this.f1301a = f8;
        this.f1302b = f9;
        this.f1303c = list;
        this.f1304d = j8;
        this.f1305e = c10505m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0381s)) {
            return false;
        }
        C0381s c0381s = (C0381s) obj;
        return C6450e.m11067b(this.f1301a, c0381s.f1301a) && Float.compare(this.f1302b, c0381s.f1302b) == 0 && this.f1303c.equals(c0381s.f1303c) && Float.compare(1.0f, 1.0f) == 0 && C10336f.m16551a(this.f1304d, c0381s.f1304d) && AbstractC5444k.m9023c(this.f1305e, c0381s.f1305e);
    }

    public final int hashCode() {
        int m12518l = (AbstractC7166j.m12518l(this.f1304d) + AbstractC10980c.m17928j(1.0f, AbstractC10303E.m16462p(AbstractC10980c.m17928j(this.f1302b, Float.floatToIntBits(this.f1301a) * 31, 31), 31, this.f1303c), 31)) * 31;
        C10505M c10505m = this.f1305e;
        return (m12518l + (c10505m == null ? 0 : c10505m.hashCode())) * 31;
    }

    public final String toString() {
        String m11068c = C6450e.m11068c(this.f1301a);
        String m16558h = C10336f.m16558h(this.f1304d);
        StringBuilder m8452w = AbstractC5147m.m8452w("RenderEffectParams(blurRadius=", m11068c, ", noiseFactor=");
        m8452w.append(this.f1302b);
        m8452w.append(", tints=");
        m8452w.append(this.f1303c);
        m8452w.append(", tintAlphaModulate=1.0, contentSize=");
        m8452w.append(m16558h);
        m8452w.append(", mask=");
        m8452w.append(this.f1305e);
        m8452w.append(", progressive=null)");
        return m8452w.toString();
    }
}
