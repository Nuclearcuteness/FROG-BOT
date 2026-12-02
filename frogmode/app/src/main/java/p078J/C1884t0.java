package p078J;

import java.util.List;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p137Q0.C3636q;
import p180V0.InterfaceC4859h;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: J.t0 */
/* loaded from: classes3.dex */
public final class C1884t0 {

    /* renamed from: a */
    public final C3625f f6786a;

    /* renamed from: b */
    public final C3617M f6787b;

    /* renamed from: c */
    public final int f6788c;

    /* renamed from: d */
    public final int f6789d;

    /* renamed from: e */
    public final boolean f6790e;

    /* renamed from: f */
    public final int f6791f;

    /* renamed from: g */
    public final InterfaceC6447b f6792g;

    /* renamed from: h */
    public final InterfaceC4859h f6793h;

    /* renamed from: i */
    public final List f6794i;

    /* renamed from: j */
    public C3636q f6795j;

    /* renamed from: k */
    public EnumC6458m f6796k;

    public C1884t0(C3625f c3625f, C3617M c3617m, boolean z8, InterfaceC6447b interfaceC6447b, InterfaceC4859h interfaceC4859h, int i8) {
        C1157z c1157z = C1157z.f3959m;
        this.f6786a = c3625f;
        this.f6787b = c3617m;
        this.f6788c = Integer.MAX_VALUE;
        this.f6789d = 1;
        this.f6790e = z8;
        this.f6791f = 1;
        this.f6792g = interfaceC6447b;
        this.f6793h = interfaceC4859h;
        this.f6794i = c1157z;
    }

    /* renamed from: a */
    public final void m3926a(EnumC6458m enumC6458m) {
        C3636q c3636q = this.f6795j;
        if (c3636q == null || enumC6458m != this.f6796k || c3636q.mo6764b()) {
            this.f6796k = enumC6458m;
            c3636q = new C3636q(this.f6786a, AbstractC3487a.m6323b0(this.f6787b, enumC6458m), this.f6794i, this.f6792g, this.f6793h);
        }
        this.f6795j = c3636q;
    }
}
