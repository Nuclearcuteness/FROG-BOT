package p300i5;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: i5.o3 */
/* loaded from: classes3.dex */
public final class C8184o3 {

    /* renamed from: a */
    public final String f34925a;

    /* renamed from: b */
    public final boolean f34926b;

    /* renamed from: c */
    public final Integer f34927c;

    /* renamed from: d */
    public final InterfaceC5040a f34928d;

    public /* synthetic */ C8184o3(String str, boolean z8, InterfaceC5040a interfaceC5040a) {
        this(str, z8, null, interfaceC5040a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8184o3)) {
            return false;
        }
        C8184o3 c8184o3 = (C8184o3) obj;
        return AbstractC5444k.m9023c(this.f34925a, c8184o3.f34925a) && this.f34926b == c8184o3.f34926b && AbstractC5444k.m9023c(this.f34927c, c8184o3.f34927c) && AbstractC5444k.m9023c(this.f34928d, c8184o3.f34928d);
    }

    public final int hashCode() {
        int hashCode = ((this.f34925a.hashCode() * 31) + (this.f34926b ? 1231 : 1237)) * 31;
        Integer num = this.f34927c;
        return this.f34928d.hashCode() + ((hashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        return "PlayerQualityOption(label=" + this.f34925a + ", selected=" + this.f34926b + ", height=" + this.f34927c + ", onSelect=" + this.f34928d + ")";
    }

    public C8184o3(String str, boolean z8, Integer num, InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(interfaceC5040a, "onSelect");
        this.f34925a = str;
        this.f34926b = z8;
        this.f34927c = num;
        this.f34928d = interfaceC5040a;
    }
}
