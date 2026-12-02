package p407v;

import p195W6.AbstractC5444k;

/* renamed from: v.q0 */
/* loaded from: classes.dex */
public final class C11392q0 implements InterfaceC11390p0 {

    /* renamed from: a */
    public final Object f48330a;

    /* renamed from: b */
    public final Object f48331b;

    public C11392q0(Object obj, Object obj2) {
        this.f48330a = obj;
        this.f48331b = obj2;
    }

    @Override // p407v.InterfaceC11390p0
    /* renamed from: a */
    public final Object mo18412a() {
        return this.f48330a;
    }

    @Override // p407v.InterfaceC11390p0
    /* renamed from: b */
    public final boolean mo18413b(Object obj, Object obj2) {
        return obj.equals(mo18412a()) && obj2.equals(mo18414c());
    }

    @Override // p407v.InterfaceC11390p0
    /* renamed from: c */
    public final Object mo18414c() {
        return this.f48331b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof InterfaceC11390p0)) {
            return false;
        }
        InterfaceC11390p0 interfaceC11390p0 = (InterfaceC11390p0) obj;
        if (AbstractC5444k.m9023c(this.f48330a, interfaceC11390p0.mo18412a())) {
            return AbstractC5444k.m9023c(this.f48331b, interfaceC11390p0.mo18414c());
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f48330a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f48331b;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }
}
