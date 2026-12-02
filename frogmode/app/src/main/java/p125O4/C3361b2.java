package p125O4;

import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: O4.b2 */
/* loaded from: classes3.dex */
public final class C3361b2 {

    /* renamed from: a */
    public final String f12112a;

    /* renamed from: b */
    public final List f12113b;

    public C3361b2(String str, List list) {
        AbstractC5444k.m9028h(str, "label");
        this.f12112a = str;
        this.f12113b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3361b2)) {
            return false;
        }
        C3361b2 c3361b2 = (C3361b2) obj;
        return AbstractC5444k.m9023c(this.f12112a, c3361b2.f12112a) && AbstractC5444k.m9023c(this.f12113b, c3361b2.f12113b);
    }

    public final int hashCode() {
        return this.f12113b.hashCode() + (this.f12112a.hashCode() * 31);
    }

    public final String toString() {
        return "OfflineEpisodeBlock(label=" + this.f12112a + ", episodes=" + this.f12113b + ")";
    }
}
