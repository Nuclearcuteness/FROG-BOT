package p189W0;

import p064H2.C1426f;
import p129P.AbstractC3487a;
import p137Q0.C3625f;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: W0.z */
/* loaded from: classes3.dex */
public final class C5212z implements InterfaceC5196j {

    /* renamed from: a */
    public final C3625f f20961a;

    /* renamed from: b */
    public final int f20962b;

    public C5212z(String str, int i8) {
        this.f20961a = new C3625f(str, null, 6);
        this.f20962b = i8;
    }

    @Override // p189W0.InterfaceC5196j
    /* renamed from: a */
    public final void mo5030a(C5197k c5197k) {
        int i8 = c5197k.f20936d;
        boolean z8 = i8 != -1;
        C3625f c3625f = this.f20961a;
        if (z8) {
            c5197k.m8682j(i8, c5197k.f20937e, c3625f.f13147m);
            String str = c3625f.f13147m;
            if (str.length() > 0) {
                c5197k.m8683k(i8, str.length() + i8);
            }
        } else {
            int i9 = c5197k.f20934b;
            c5197k.m8682j(i9, c5197k.f20935c, c3625f.f13147m);
            String str2 = c3625f.f13147m;
            if (str2.length() > 0) {
                c5197k.m8683k(i9, str2.length() + i9);
            }
        }
        int i10 = c5197k.f20934b;
        int i11 = c5197k.f20935c;
        int i12 = i10 == i11 ? i11 : -1;
        int i13 = this.f20962b;
        int m6301E = AbstractC3487a.m6301E(i13 > 0 ? (i12 + i13) - 1 : (i12 + i13) - c3625f.f13147m.length(), 0, ((C1426f) c5197k.f20938f).m3116i());
        c5197k.m8684l(m6301E, m6301E);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5212z)) {
            return false;
        }
        C5212z c5212z = (C5212z) obj;
        return AbstractC5444k.m9023c(this.f20961a.f13147m, c5212z.f20961a.f13147m) && this.f20962b == c5212z.f20962b;
    }

    public final int hashCode() {
        return (this.f20961a.f13147m.hashCode() * 31) + this.f20962b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetComposingTextCommand(text='");
        sb.append(this.f20961a.f13147m);
        sb.append("', newCursorPosition=");
        return AbstractC5147m.m8446q(sb, this.f20962b, ')');
    }
}
