package p196W7;

import p403u3.C11272S;

/* renamed from: W7.K */
/* loaded from: classes3.dex */
public class C5480K extends AbstractC5497T {

    /* renamed from: e */
    public static final String f22200e = String.valueOf((char) 0);

    /* renamed from: d */
    public final C11272S f22201d;

    public C5480K() {
        super(5);
        this.f22201d = new C11272S(20, false);
    }

    @Override // p196W7.AbstractC5497T
    /* renamed from: f */
    public final void mo9077f() {
        this.f22217b = -1;
        this.f22218c = -1;
        this.f22201d.m18511R();
    }

    public String toString() {
        return this.f22201d.m18515V();
    }

    public C5480K(C5480K c5480k) {
        super(5);
        C11272S c11272s = new C11272S(20, false);
        this.f22201d = c11272s;
        this.f22217b = c5480k.f22217b;
        this.f22218c = c5480k.f22218c;
        String m18515V = c5480k.f22201d.m18515V();
        c11272s.m18511R();
        c11272s.f47926n = m18515V;
    }
}
