package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.k */
/* loaded from: classes.dex */
public abstract class AbstractC6148k {

    /* renamed from: a */
    public int f24716a;

    /* renamed from: b */
    public Object f24717b;

    /* renamed from: a */
    public abstract void mo10435a(int i8);

    /* renamed from: b */
    public abstract int mo10436b();

    /* renamed from: c */
    public abstract boolean mo10437c();

    /* renamed from: d */
    public abstract void mo10438d(int i8);

    /* renamed from: e */
    public abstract int mo10439e(int i8);

    /* renamed from: f */
    public abstract boolean mo10440f();

    /* renamed from: g */
    public abstract C6140g mo10441g();

    /* renamed from: h */
    public abstract double mo10442h();

    /* renamed from: i */
    public abstract int mo10443i();

    /* renamed from: j */
    public abstract int mo10444j();

    /* renamed from: k */
    public abstract long mo10445k();

    /* renamed from: l */
    public abstract float mo10446l();

    /* renamed from: m */
    public abstract int mo10447m();

    /* renamed from: n */
    public abstract long mo10448n();

    /* renamed from: o */
    public abstract int mo10449o();

    /* renamed from: p */
    public abstract long mo10450p();

    /* renamed from: q */
    public abstract int mo10451q();

    /* renamed from: r */
    public abstract long mo10452r();

    /* renamed from: s */
    public abstract String mo10453s();

    /* renamed from: t */
    public abstract String mo10454t();

    /* renamed from: u */
    public abstract int mo10455u();

    /* renamed from: v */
    public abstract int mo10456v();

    /* renamed from: w */
    public abstract long mo10457w();

    /* renamed from: x */
    public abstract boolean mo10458x(int i8);

    /* renamed from: y */
    public void m10475y() {
        int mo10455u;
        do {
            mo10455u = mo10455u();
            if (mo10455u == 0) {
                return;
            }
            int i8 = this.f24716a;
            if (i8 >= 100) {
                throw new C6105C("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f24716a = i8 + 1;
            this.f24716a--;
        } while (mo10458x(mo10455u));
    }
}
