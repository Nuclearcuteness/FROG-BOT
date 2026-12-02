package p189W0;

import p064H2.C1426f;
import p129P.AbstractC3487a;
import p137Q0.C3625f;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: W0.a */
/* loaded from: classes3.dex */
public final class C5187a implements InterfaceC5196j {

    /* renamed from: a */
    public final C3625f f20901a;

    /* renamed from: b */
    public final int f20902b;

    public C5187a(C3625f c3625f, int i8) {
        this.f20901a = c3625f;
        this.f20902b = i8;
    }

    @Override // p189W0.InterfaceC5196j
    /* renamed from: a */
    public final void mo5030a(C5197k c5197k) {
        int i8 = c5197k.f20936d;
        boolean z8 = i8 != -1;
        C3625f c3625f = this.f20901a;
        if (z8) {
            c5197k.m8682j(i8, c5197k.f20937e, c3625f.f13147m);
        } else {
            c5197k.m8682j(c5197k.f20934b, c5197k.f20935c, c3625f.f13147m);
        }
        int i9 = c5197k.f20934b;
        int i10 = c5197k.f20935c;
        int i11 = i9 == i10 ? i10 : -1;
        int i12 = this.f20902b;
        int m6301E = AbstractC3487a.m6301E(i12 > 0 ? (i11 + i12) - 1 : (i11 + i12) - c3625f.f13147m.length(), 0, ((C1426f) c5197k.f20938f).m3116i());
        c5197k.m8684l(m6301E, m6301E);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5187a)) {
            return false;
        }
        C5187a c5187a = (C5187a) obj;
        return AbstractC5444k.m9023c(this.f20901a.f13147m, c5187a.f20901a.f13147m) && this.f20902b == c5187a.f20902b;
    }

    public final int hashCode() {
        return (this.f20901a.f13147m.hashCode() * 31) + this.f20902b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommitTextCommand(text='");
        sb.append(this.f20901a.f13147m);
        sb.append("', newCursorPosition=");
        return AbstractC5147m.m8446q(sb, this.f20902b, ')');
    }

    public C5187a(String str, int i8) {
        this(new C3625f(str, null, 6), i8);
    }
}
