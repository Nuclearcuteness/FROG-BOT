package p277g0;

import p186V6.InterfaceC5042c;
import p247c4.C6491A;

/* renamed from: g0.g */
/* loaded from: classes.dex */
public abstract class AbstractC7354g {

    /* renamed from: a */
    public C7358k f30163a;

    /* renamed from: b */
    public int f30164b;

    /* renamed from: c */
    public boolean f30165c;

    /* renamed from: d */
    public int f30166d;

    public AbstractC7354g(int i8, C7358k c7358k) {
        int i9;
        int numberOfTrailingZeros;
        this.f30163a = c7358k;
        this.f30164b = i8;
        if (i8 != 0) {
            C7358k mo12680e = mo12680e();
            C6491A c6491a = AbstractC7361n.f30184a;
            int[] iArr = mo12680e.f30178p;
            if (iArr != null) {
                i8 = iArr[0];
            } else {
                int i10 = mo12680e.f30177o;
                long j8 = mo12680e.f30176n;
                if (j8 != 0) {
                    numberOfTrailingZeros = Long.numberOfTrailingZeros(j8);
                } else {
                    long j9 = mo12680e.f30175m;
                    if (j9 != 0) {
                        i10 += 64;
                        numberOfTrailingZeros = Long.numberOfTrailingZeros(j9);
                    }
                }
                i8 = numberOfTrailingZeros + i10;
            }
            synchronized (AbstractC7361n.f30185b) {
                i9 = AbstractC7361n.f30188e.m1568a(i8);
            }
        } else {
            i9 = -1;
        }
        this.f30166d = i9;
    }

    /* renamed from: p */
    public static void m12703p(AbstractC7354g abstractC7354g) {
        AbstractC7361n.f30184a.m11283T(abstractC7354g);
    }

    /* renamed from: a */
    public final void m12704a() {
        synchronized (AbstractC7361n.f30185b) {
            mo12698b();
            mo12699o();
        }
    }

    /* renamed from: b */
    public void mo12698b() {
        AbstractC7361n.f30186c = AbstractC7361n.f30186c.m12707h(mo12679d());
    }

    /* renamed from: c */
    public abstract void mo12678c();

    /* renamed from: d */
    public int mo12679d() {
        return this.f30164b;
    }

    /* renamed from: e */
    public C7358k mo12680e() {
        return this.f30163a;
    }

    /* renamed from: f */
    public abstract InterfaceC5042c mo12681f();

    /* renamed from: g */
    public abstract boolean mo12682g();

    /* renamed from: h */
    public int mo12683h() {
        return 0;
    }

    /* renamed from: i */
    public abstract InterfaceC5042c mo12684i();

    /* renamed from: j */
    public final AbstractC7354g m12705j() {
        C6491A c6491a = AbstractC7361n.f30184a;
        AbstractC7354g abstractC7354g = (AbstractC7354g) c6491a.m11304u();
        c6491a.m11283T(this);
        return abstractC7354g;
    }

    /* renamed from: k */
    public abstract void mo12685k();

    /* renamed from: l */
    public abstract void mo12686l();

    /* renamed from: m */
    public abstract void mo12687m();

    /* renamed from: n */
    public abstract void mo12688n(InterfaceC7341A interfaceC7341A);

    /* renamed from: o */
    public void mo12699o() {
        int i8 = this.f30166d;
        if (i8 >= 0) {
            AbstractC7361n.m12732v(i8);
            this.f30166d = -1;
        }
    }

    /* renamed from: q */
    public void mo12689q(int i8) {
        this.f30164b = i8;
    }

    /* renamed from: r */
    public void mo12690r(C7358k c7358k) {
        this.f30163a = c7358k;
    }

    /* renamed from: s */
    public void mo12691s(int i8) {
        throw new IllegalStateException("Updating write count is not supported for this snapshot");
    }

    /* renamed from: t */
    public abstract AbstractC7354g mo12692t(InterfaceC5042c interfaceC5042c);
}
