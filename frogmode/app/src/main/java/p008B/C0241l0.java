package p008B;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p442z0.AbstractC12295c;

/* renamed from: B.l0 */
/* loaded from: classes.dex */
public final class C0241l0 implements InterfaceC0192F0 {

    /* renamed from: a */
    public final InterfaceC0192F0 f813a;

    /* renamed from: b */
    public final int f814b;

    public C0241l0(InterfaceC0192F0 interfaceC0192F0, int i8) {
        this.f813a = interfaceC0192F0;
        this.f814b = i8;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: a */
    public final int mo478a(InterfaceC6447b interfaceC6447b) {
        if ((this.f814b & 16) != 0) {
            return this.f813a.mo478a(interfaceC6447b);
        }
        return 0;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: b */
    public final int mo479b(InterfaceC6447b interfaceC6447b) {
        if ((this.f814b & 32) != 0) {
            return this.f813a.mo479b(interfaceC6447b);
        }
        return 0;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: c */
    public final int mo480c(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        if (((enumC6458m == EnumC6458m.f25999m ? 8 : 2) & this.f814b) != 0) {
            return this.f813a.mo480c(interfaceC6447b, enumC6458m);
        }
        return 0;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: d */
    public final int mo481d(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        if (((enumC6458m == EnumC6458m.f25999m ? 4 : 1) & this.f814b) != 0) {
            return this.f813a.mo481d(interfaceC6447b, enumC6458m);
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0241l0)) {
            return false;
        }
        C0241l0 c0241l0 = (C0241l0) obj;
        if (AbstractC5444k.m9023c(this.f813a, c0241l0.f813a)) {
            if (this.f814b == c0241l0.f814b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f813a.hashCode() * 31) + this.f814b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f813a);
        sb.append(" only ");
        StringBuilder sb2 = new StringBuilder("WindowInsetsSides(");
        StringBuilder sb3 = new StringBuilder();
        int i8 = this.f814b;
        int i9 = AbstractC12295c.f51956a;
        if ((i8 & i9) == i9) {
            AbstractC12295c.m19522Q(sb3, "Start");
        }
        int i10 = AbstractC12295c.f51958c;
        if ((i8 & i10) == i10) {
            AbstractC12295c.m19522Q(sb3, "Left");
        }
        if ((i8 & 16) == 16) {
            AbstractC12295c.m19522Q(sb3, "Top");
        }
        int i11 = AbstractC12295c.f51957b;
        if ((i8 & i11) == i11) {
            AbstractC12295c.m19522Q(sb3, "End");
        }
        int i12 = AbstractC12295c.f51959d;
        if ((i8 & i12) == i12) {
            AbstractC12295c.m19522Q(sb3, "Right");
        }
        if ((i8 & 32) == 32) {
            AbstractC12295c.m19522Q(sb3, "Bottom");
        }
        String sb4 = sb3.toString();
        AbstractC5444k.m9027g(sb4, "StringBuilder().apply(builderAction).toString()");
        sb2.append(sb4);
        sb2.append(')');
        sb.append((Object) sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
