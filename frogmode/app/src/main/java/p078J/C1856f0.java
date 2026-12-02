package p078J;

import p186V6.InterfaceC5042c;

/* renamed from: J.f0 */
/* loaded from: classes3.dex */
public final class C1856f0 {

    /* renamed from: c */
    public static final C1856f0 f6623c = new C1856f0(null, null, 63);

    /* renamed from: a */
    public final InterfaceC5042c f6624a;

    /* renamed from: b */
    public final InterfaceC5042c f6625b;

    public C1856f0(InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, int i8) {
        interfaceC5042c = (i8 & 1) != 0 ? null : interfaceC5042c;
        interfaceC5042c2 = (i8 & 16) != 0 ? null : interfaceC5042c2;
        this.f6624a = interfaceC5042c;
        this.f6625b = interfaceC5042c2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1856f0)) {
            return false;
        }
        C1856f0 c1856f0 = (C1856f0) obj;
        return this.f6624a == c1856f0.f6624a && this.f6625b == c1856f0.f6625b;
    }

    public final int hashCode() {
        InterfaceC5042c interfaceC5042c = this.f6624a;
        int hashCode = (interfaceC5042c != null ? interfaceC5042c.hashCode() : 0) * 923521;
        InterfaceC5042c interfaceC5042c2 = this.f6625b;
        return (hashCode + (interfaceC5042c2 != null ? interfaceC5042c2.hashCode() : 0)) * 31;
    }
}
