package p266e7;

import p195W6.AbstractC5444k;
import p241b7.C6434f;

/* renamed from: e7.j */
/* loaded from: classes3.dex */
public final class C7043j {

    /* renamed from: a */
    public final String f28380a;

    /* renamed from: b */
    public final C6434f f28381b;

    public C7043j(String str, C6434f c6434f) {
        this.f28380a = str;
        this.f28381b = c6434f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7043j)) {
            return false;
        }
        C7043j c7043j = (C7043j) obj;
        return AbstractC5444k.m9023c(this.f28380a, c7043j.f28380a) && AbstractC5444k.m9023c(this.f28381b, c7043j.f28381b);
    }

    public final int hashCode() {
        return this.f28381b.hashCode() + (this.f28380a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f28380a + ", range=" + this.f28381b + ')';
    }
}
