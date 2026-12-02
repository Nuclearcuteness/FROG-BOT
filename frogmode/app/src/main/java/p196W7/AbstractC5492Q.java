package p196W7;

import p169T7.C4588e;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p187V7.C5051c;
import p403u3.C11272S;

/* renamed from: W7.Q */
/* loaded from: classes3.dex */
public abstract class AbstractC5492Q extends AbstractC5497T {

    /* renamed from: d */
    public final C11272S f22208d;

    /* renamed from: e */
    public String f22209e;

    /* renamed from: f */
    public boolean f22210f;

    /* renamed from: g */
    public C5051c f22211g;

    /* renamed from: h */
    public final C11272S f22212h;

    /* renamed from: i */
    public final C11272S f22213i;

    /* renamed from: j */
    public boolean f22214j;

    public AbstractC5492Q(int i8, C5514b c5514b) {
        super(i8);
        this.f22208d = new C11272S(20, false);
        this.f22210f = false;
        this.f22212h = new C11272S(20, false);
        this.f22213i = new C11272S(20, false);
        this.f22214j = false;
        c5514b.getClass();
    }

    /* renamed from: g */
    public final void m9080g(char c6, int i8, int i9) {
        this.f22213i.m18520w(c6);
    }

    /* renamed from: h */
    public final void m9081h(int i8, int i9, int[] iArr) {
        for (int i10 : iArr) {
            C11272S c11272s = this.f22213i;
            StringBuilder sb = (StringBuilder) c11272s.f47927o;
            if (sb != null) {
                sb.appendCodePoint(i10);
            } else if (((String) c11272s.f47926n) != null) {
                StringBuilder m7970c = AbstractC4814i.m7970c();
                c11272s.f47927o = m7970c;
                m7970c.append((String) c11272s.f47926n);
                c11272s.f47926n = null;
                ((StringBuilder) c11272s.f47927o).appendCodePoint(i10);
            } else {
                c11272s.f47926n = String.valueOf(Character.toChars(i10));
            }
        }
    }

    /* renamed from: i */
    public final void m9082i(String str) {
        String replace = str.replace((char) 0, (char) 65533);
        C11272S c11272s = this.f22208d;
        c11272s.m18521y(replace);
        this.f22209e = C4806a.m7961d(c11272s.m18515V());
    }

    /* renamed from: j */
    public final void m9083j(String str) {
        C11272S c11272s = this.f22208d;
        c11272s.m18511R();
        c11272s.f47926n = str;
        this.f22209e = C4806a.m7961d(c11272s.m18515V());
    }

    /* renamed from: k */
    public final void m9084k() {
        if (this.f22211g == null) {
            this.f22211g = new C5051c();
        }
        C11272S c11272s = this.f22212h;
        boolean m18503J = c11272s.m18503J();
        C11272S c11272s2 = this.f22213i;
        if (m18503J && this.f22211g.size() < 512) {
            String trim = c11272s.m18515V().trim();
            if (!trim.isEmpty()) {
                this.f22211g.m8225a(trim, c11272s2.m18503J() ? c11272s2.m18515V() : this.f22214j ? "" : null);
            }
        }
        c11272s.m18511R();
        c11272s2.m18511R();
        this.f22214j = false;
    }

    /* renamed from: l */
    public final String m9085l() {
        String str = this.f22209e;
        if (str == null || str.isEmpty()) {
            throw new C4588e("Must be false");
        }
        return this.f22209e;
    }

    @Override // p196W7.AbstractC5497T
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public AbstractC5492Q mo9077f() {
        this.f22217b = -1;
        this.f22218c = -1;
        this.f22208d.m18511R();
        this.f22209e = null;
        this.f22210f = false;
        this.f22211g = null;
        this.f22212h.m18511R();
        this.f22213i.m18511R();
        this.f22214j = false;
        return this;
    }

    /* renamed from: n */
    public final String m9086n() {
        String m18515V = this.f22208d.m18515V();
        return m18515V.isEmpty() ? "[unset]" : m18515V;
    }
}
