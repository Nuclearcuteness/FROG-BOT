package p320k5;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.H7 */
/* loaded from: classes3.dex */
public final class C9065H7 implements InterfaceC9110M7 {

    /* renamed from: a */
    public final String f37967a;

    public C9065H7(String str) {
        AbstractC5444k.m9028h(str, "downloadId");
        this.f37967a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9065H7) && AbstractC5444k.m9023c(this.f37967a, ((C9065H7) obj).f37967a);
    }

    public final int hashCode() {
        return this.f37967a.hashCode();
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("SavedEpisode(downloadId="), this.f37967a, ")");
    }
}
