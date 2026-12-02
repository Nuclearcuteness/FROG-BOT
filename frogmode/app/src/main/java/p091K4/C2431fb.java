package p091K4;

import java.util.ArrayList;
import java.util.Map;
import p195W6.AbstractC5444k;

/* renamed from: K4.fb */
/* loaded from: classes3.dex */
public final class C2431fb {

    /* renamed from: a */
    public final String f8801a;

    /* renamed from: b */
    public final Map f8802b;

    /* renamed from: c */
    public final ArrayList f8803c;

    public C2431fb(String str, ArrayList arrayList, Map map) {
        this.f8801a = str;
        this.f8802b = map;
        this.f8803c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2431fb)) {
            return false;
        }
        C2431fb c2431fb = (C2431fb) obj;
        return AbstractC5444k.m9023c(this.f8801a, c2431fb.f8801a) && this.f8802b.equals(c2431fb.f8802b) && this.f8803c.equals(c2431fb.f8803c);
    }

    public final int hashCode() {
        String str = this.f8801a;
        return this.f8803c.hashCode() + ((this.f8802b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31);
    }

    public final String toString() {
        return "RiftLink(url=" + this.f8801a + ", headers=" + this.f8802b + ", tracks=" + this.f8803c + ")";
    }
}
