package p091K4;

import p293h7.C7703r;
import p293h7.InterfaceC7701q;

/* renamed from: K4.j */
/* loaded from: classes3.dex */
public final class C2475j {

    /* renamed from: a */
    public final C2461i f8952a;

    /* renamed from: b */
    public final C7703r f8953b;

    public C2475j(C2461i c2461i, C7703r c7703r) {
        this.f8952a = c2461i;
        this.f8953b = c7703r;
    }

    /* renamed from: a */
    public final C2461i m4691a() {
        return this.f8952a;
    }

    /* renamed from: b */
    public final InterfaceC7701q m4692b() {
        return this.f8953b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2475j)) {
            return false;
        }
        C2475j c2475j = (C2475j) obj;
        return this.f8952a.equals(c2475j.f8952a) && this.f8953b.equals(c2475j.f8953b);
    }

    public final int hashCode() {
        return this.f8953b.hashCode() + (this.f8952a.hashCode() * 31);
    }

    public final String toString() {
        return "Pending(challenge=" + this.f8952a + ", result=" + this.f8953b + ")";
    }
}
