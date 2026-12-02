package p188W;

/* renamed from: W.J */
/* loaded from: classes.dex */
public final class C5091J implements InterfaceC5119X0 {

    /* renamed from: a */
    public final C5136g0 f20586a;

    public C5091J(C5136g0 c5136g0) {
        this.f20586a = c5136g0;
    }

    @Override // p188W.InterfaceC5119X0
    /* renamed from: a */
    public final Object mo8311a(InterfaceC5142j0 interfaceC5142j0) {
        return this.f20586a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5091J) && this.f20586a.equals(((C5091J) obj).f20586a);
    }

    public final int hashCode() {
        return this.f20586a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f20586a + ')';
    }
}
