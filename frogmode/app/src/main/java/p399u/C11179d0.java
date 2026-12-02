package p399u;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p407v.InterfaceC11325B;

/* renamed from: u.d0 */
/* loaded from: classes.dex */
public final class C11179d0 {

    /* renamed from: a */
    public final AbstractC5445l f47555a;

    /* renamed from: b */
    public final InterfaceC11325B f47556b;

    /* JADX WARN: Multi-variable type inference failed */
    public C11179d0(InterfaceC5042c interfaceC5042c, InterfaceC11325B interfaceC11325B) {
        this.f47555a = (AbstractC5445l) interfaceC5042c;
        this.f47556b = interfaceC11325B;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11179d0)) {
            return false;
        }
        C11179d0 c11179d0 = (C11179d0) obj;
        return this.f47555a.equals(c11179d0.f47555a) && this.f47556b.equals(c11179d0.f47556b);
    }

    public final int hashCode() {
        return this.f47556b.hashCode() + (this.f47555a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f47555a + ", animationSpec=" + this.f47556b + ')';
    }
}
