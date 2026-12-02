package p300i5;

import p008B.AbstractC0203L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: i5.P3 */
/* loaded from: classes3.dex */
public final class C7946P3 {

    /* renamed from: a */
    public final boolean f33175a;

    /* renamed from: b */
    public final String f33176b;

    /* renamed from: c */
    public final String f33177c;

    /* renamed from: d */
    public final boolean f33178d;

    /* renamed from: e */
    public final InterfaceC5042c f33179e;

    public C7946P3(boolean z8, String str, String str2, boolean z9, InterfaceC5042c interfaceC5042c) {
        AbstractC5444k.m9028h(str, "signsLabel");
        AbstractC5444k.m9028h(str2, "dialogueLabel");
        AbstractC5444k.m9028h(interfaceC5042c, "onCheckedChange");
        this.f33175a = z8;
        this.f33176b = str;
        this.f33177c = str2;
        this.f33178d = z9;
        this.f33179e = interfaceC5042c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7946P3)) {
            return false;
        }
        C7946P3 c7946p3 = (C7946P3) obj;
        return this.f33175a == c7946p3.f33175a && AbstractC5444k.m9023c(this.f33176b, c7946p3.f33176b) && AbstractC5444k.m9023c(this.f33177c, c7946p3.f33177c) && this.f33178d == c7946p3.f33178d && AbstractC5444k.m9023c(this.f33179e, c7946p3.f33179e);
    }

    public final int hashCode() {
        return this.f33179e.hashCode() + ((AbstractC0203L.m503d(AbstractC0203L.m503d((this.f33175a ? 1231 : 1237) * 31, 31, this.f33176b), 31, this.f33177c) + (this.f33178d ? 1231 : 1237)) * 31);
    }

    public final String toString() {
        return "PlayerSignsToggle(checked=" + this.f33175a + ", signsLabel=" + this.f33176b + ", dialogueLabel=" + this.f33177c + ", busy=" + this.f33178d + ", onCheckedChange=" + this.f33179e + ")";
    }
}
