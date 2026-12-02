package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.K7 */
/* loaded from: classes3.dex */
public final class C9092K7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final String f38148a;

    public C9092K7(String str) {
        this.f38148a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9092K7) && AbstractC5444k.m9023c(this.f38148a, ((C9092K7) obj).f38148a);
    }

    public final int hashCode() {
        return this.f38148a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("SettingsPage(name="), this.f38148a, ")");
    }
}
