package p011B2;

import p072I2.C1739k;
import p072I2.C1740l;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;
import p403u3.C11272S;

/* renamed from: B2.k */
/* loaded from: classes3.dex */
public final class C0327k extends AbstractC0322f {

    /* renamed from: v */
    public final C0321e f1079v;

    /* renamed from: w */
    public C11272S f1080w;

    /* renamed from: x */
    public long f1081x;

    /* renamed from: y */
    public volatile boolean f1082y;

    public C0327k(InterfaceC5884h interfaceC5884h, C5889m c5889m, C4711s c4711s, int i8, Object obj, C0321e c0321e) {
        super(interfaceC5884h, c5889m, 2, c4711s, i8, obj, -9223372036854775807L, -9223372036854775807L);
        this.f1079v = c0321e;
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        if (this.f1081x == 0) {
            this.f1079v.m818a(this.f1080w, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            C5889m m9751c = this.f1035n.m9751c(this.f1081x);
            C5872G c5872g = this.f1042u;
            C1740l c1740l = new C1740l(c5872g, m9751c.f23184f, c5872g.mo346w(m9751c));
            while (!this.f1082y) {
                try {
                    int mo333m = this.f1079v.f1025m.mo333m(c1740l, C0321e.f1024v);
                    boolean z8 = false;
                    AbstractC3489c.m6426F(mo333m != 1);
                    if (mo333m == 0) {
                        z8 = true;
                    }
                    if (!z8) {
                        break;
                    }
                } finally {
                    this.f1081x = c1740l.f6224p - this.f1035n.f23184f;
                    boolean z9 = this.f1079v.f1032t instanceof C1739k;
                }
            }
        } finally {
            AbstractC4881d.m8105i(this.f1042u);
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f1082y = true;
    }
}
