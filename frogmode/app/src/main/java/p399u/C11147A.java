package p399u;

import p186V6.InterfaceC5042c;
import p295i0.C7730i;
import p407v.C11368e0;

/* renamed from: u.A */
/* loaded from: classes.dex */
public final class C11147A {

    /* renamed from: a */
    public final C7730i f47449a;

    /* renamed from: b */
    public final InterfaceC5042c f47450b;

    /* renamed from: c */
    public final C11368e0 f47451c;

    public C11147A(C7730i c7730i, InterfaceC5042c interfaceC5042c, C11368e0 c11368e0) {
        this.f47449a = c7730i;
        this.f47450b = interfaceC5042c;
        this.f47451c = c11368e0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11147A)) {
            return false;
        }
        C11147A c11147a = (C11147A) obj;
        return this.f47449a.equals(c11147a.f47449a) && this.f47450b.equals(c11147a.f47450b) && this.f47451c.equals(c11147a.f47451c);
    }

    public final int hashCode() {
        return ((this.f47451c.hashCode() + ((this.f47450b.hashCode() + (this.f47449a.hashCode() * 31)) * 31)) * 31) + 1231;
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f47449a + ", size=" + this.f47450b + ", animationSpec=" + this.f47451c + ", clip=true)";
    }
}
