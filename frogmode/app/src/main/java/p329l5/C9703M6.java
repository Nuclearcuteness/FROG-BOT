package p329l5;

import java.util.LinkedHashSet;
import java.util.Set;
import p050F6.C1120B;
import p195W6.AbstractC5444k;

/* renamed from: l5.M6 */
/* loaded from: classes3.dex */
public final class C9703M6 {

    /* renamed from: a */
    public final Set f40999a;

    /* renamed from: b */
    public final Set f41000b;

    /* renamed from: c */
    public final boolean f41001c;

    /* renamed from: d */
    public final boolean f41002d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [F6.B] */
    public C9703M6(LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2, boolean z8, int i8) {
        int i9 = i8 & 1;
        ?? r12 = C1120B.f3914m;
        linkedHashSet = i9 != 0 ? r12 : linkedHashSet;
        linkedHashSet2 = (i8 & 2) != 0 ? r12 : linkedHashSet2;
        z8 = (i8 & 4) != 0 ? false : z8;
        boolean z9 = (i8 & 8) == 0;
        this.f40999a = linkedHashSet;
        this.f41000b = linkedHashSet2;
        this.f41001c = z8;
        this.f41002d = z9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9703M6)) {
            return false;
        }
        C9703M6 c9703m6 = (C9703M6) obj;
        return AbstractC5444k.m9023c(this.f40999a, c9703m6.f40999a) && AbstractC5444k.m9023c(this.f41000b, c9703m6.f41000b) && this.f41001c == c9703m6.f41001c && this.f41002d == c9703m6.f41002d;
    }

    public final int hashCode() {
        return ((((this.f41000b.hashCode() + (this.f40999a.hashCode() * 31)) * 31) + (this.f41001c ? 1231 : 1237)) * 31) + (this.f41002d ? 1231 : 1237);
    }

    public final String toString() {
        return "ProviderAudioAvailability(subNumbers=" + this.f40999a + ", dubNumbers=" + this.f41000b + ", complete=" + this.f41001c + ", failed=" + this.f41002d + ")";
    }
}
