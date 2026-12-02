package p279g2;

import android.content.Context;
import android.os.Looper;
import p003A2.C0091r;
import p003A2.C0097u;
import p003A2.InterfaceC0038G;
import p029D2.AbstractC0558D;
import p055G2.C1240y;
import p072I2.C1741m;
import p125O4.C3340W2;
import p129P.AbstractC3489c;
import p172U1.C4681d;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p292h6.InterfaceC7622h;
import p396t3.AbstractServiceC11034O0;

/* renamed from: g2.q */
/* loaded from: classes3.dex */
public final class C7456q {

    /* renamed from: a */
    public final Context f30712a;

    /* renamed from: b */
    public C5612B f30713b;

    /* renamed from: c */
    public InterfaceC7622h f30714c;

    /* renamed from: d */
    public InterfaceC7622h f30715d;

    /* renamed from: e */
    public InterfaceC7622h f30716e;

    /* renamed from: f */
    public InterfaceC7622h f30717f;

    /* renamed from: g */
    public final C7430d f30718g;

    /* renamed from: h */
    public final C7446l f30719h;

    /* renamed from: i */
    public Looper f30720i;

    /* renamed from: j */
    public final int f30721j;

    /* renamed from: k */
    public C4681d f30722k;

    /* renamed from: l */
    public boolean f30723l;

    /* renamed from: m */
    public boolean f30724m;

    /* renamed from: n */
    public final int f30725n;

    /* renamed from: o */
    public final boolean f30726o;

    /* renamed from: p */
    public final C7398A0 f30727p;

    /* renamed from: q */
    public final C7475z0 f30728q;

    /* renamed from: r */
    public long f30729r;

    /* renamed from: s */
    public long f30730s;

    /* renamed from: t */
    public final long f30731t;

    /* renamed from: u */
    public final C7440i f30732u;

    /* renamed from: v */
    public final long f30733v;

    /* renamed from: w */
    public final long f30734w;

    /* renamed from: x */
    public boolean f30735x;

    /* renamed from: y */
    public boolean f30736y;

    /* renamed from: z */
    public final String f30737z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7456q(final AbstractServiceC11034O0 abstractServiceC11034O0) {
        this(abstractServiceC11034O0, new InterfaceC7622h() { // from class: g2.p
            @Override // p292h6.InterfaceC7622h
            public final Object get() {
                switch (r2) {
                    case 0:
                        return new C7448m(abstractServiceC11034O0);
                    default:
                        return new C0097u(abstractServiceC11034O0, new C1741m());
                }
            }
        }, new InterfaceC7622h() { // from class: g2.p
            @Override // p292h6.InterfaceC7622h
            public final Object get() {
                switch (r2) {
                    case 0:
                        return new C7448m(abstractServiceC11034O0);
                    default:
                        return new C0097u(abstractServiceC11034O0, new C1741m());
                }
            }
        });
        final int i8 = 0;
        final int i9 = 1;
    }

    /* renamed from: a */
    public final C7402D m12963a() {
        AbstractC3489c.m6426F(!this.f30736y);
        this.f30736y = true;
        return new C7402D(this);
    }

    /* renamed from: b */
    public final void m12964b(InterfaceC7413O interfaceC7413O) {
        AbstractC3489c.m6426F(!this.f30736y);
        this.f30717f = new C0091r(2, interfaceC7413O);
    }

    /* renamed from: c */
    public final void m12965c(InterfaceC0038G interfaceC0038G) {
        AbstractC3489c.m6426F(!this.f30736y);
        this.f30715d = new C0091r(4, interfaceC0038G);
    }

    /* renamed from: d */
    public final void m12966d(C3340W2 c3340w2) {
        AbstractC3489c.m6426F(!this.f30736y);
        this.f30714c = new C0091r(5, c3340w2);
    }

    /* renamed from: e */
    public final void m12967e() {
        AbstractC3489c.m6426F(!this.f30736y);
        this.f30729r = 10000L;
    }

    /* renamed from: f */
    public final void m12968f() {
        AbstractC3489c.m6426F(!this.f30736y);
        this.f30730s = 10000L;
    }

    /* renamed from: g */
    public final void m12969g(AbstractC0558D abstractC0558D) {
        AbstractC3489c.m6426F(!this.f30736y);
        abstractC0558D.getClass();
        this.f30716e = new C0091r(3, abstractC0558D);
    }

    public C7456q(Context context, InterfaceC7622h interfaceC7622h, InterfaceC7622h interfaceC7622h2) {
        C7430d c7430d = new C7430d(context, 3);
        C1240y c1240y = new C1240y(2);
        C7430d c7430d2 = new C7430d(context, 1);
        C7446l c7446l = new C7446l(1);
        context.getClass();
        this.f30712a = context;
        this.f30714c = interfaceC7622h;
        this.f30715d = interfaceC7622h2;
        this.f30716e = c7430d;
        this.f30717f = c1240y;
        this.f30718g = c7430d2;
        this.f30719h = c7446l;
        this.f30720i = AbstractC5617G.m9256A();
        this.f30722k = C4681d.f18301h;
        this.f30725n = 1;
        this.f30726o = true;
        this.f30727p = C7398A0.f30315c;
        this.f30729r = 5000L;
        this.f30730s = 15000L;
        this.f30731t = 3000L;
        this.f30728q = C7475z0.f30786b;
        this.f30732u = new C7440i(AbstractC5617G.m9277V(20L), AbstractC5617G.m9277V(500L));
        this.f30713b = C5612B.f22435a;
        this.f30733v = 500L;
        this.f30734w = 2000L;
        this.f30735x = true;
        this.f30737z = "";
        this.f30721j = -1000;
        new C5429g();
    }
}
