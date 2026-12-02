package p008B;

import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.D0 */
/* loaded from: classes.dex */
public final class C0188D0 implements InterfaceC0192F0 {

    /* renamed from: a */
    public final String f656a;

    /* renamed from: b */
    public final C5136g0 f657b;

    public C0188D0(C0229f0 c0229f0, String str) {
        this.f656a = str;
        this.f657b = AbstractC5157r.m8564S(c0229f0, C5112U.f20651r);
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: a */
    public final int mo478a(InterfaceC6447b interfaceC6447b) {
        return m487e().f788b;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: b */
    public final int mo479b(InterfaceC6447b interfaceC6447b) {
        return m487e().f790d;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: c */
    public final int mo480c(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        return m487e().f787a;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: d */
    public final int mo481d(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        return m487e().f789c;
    }

    /* renamed from: e */
    public final C0229f0 m487e() {
        return (C0229f0) this.f657b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0188D0) {
            return AbstractC5444k.m9023c(m487e(), ((C0188D0) obj).m487e());
        }
        return false;
    }

    /* renamed from: f */
    public final void m488f(C0229f0 c0229f0) {
        this.f657b.setValue(c0229f0);
    }

    public final int hashCode() {
        return this.f656a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f656a);
        sb.append("(left=");
        sb.append(m487e().f787a);
        sb.append(", top=");
        sb.append(m487e().f788b);
        sb.append(", right=");
        sb.append(m487e().f789c);
        sb.append(", bottom=");
        return AbstractC5147m.m8446q(sb, m487e().f790d, ')');
    }
}
