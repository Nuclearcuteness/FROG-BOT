package p219Z4;

import java.util.ArrayList;
import p008B.AbstractC0203L;

/* renamed from: Z4.I */
/* loaded from: classes3.dex */
public final class C5805I implements InterfaceC5806J {

    /* renamed from: a */
    public final ArrayList f22930a;

    /* renamed from: b */
    public final int f22931b;

    public C5805I(int i8, ArrayList arrayList) {
        this.f22930a = arrayList;
        this.f22931b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5805I)) {
            return false;
        }
        C5805I c5805i = (C5805I) obj;
        return this.f22930a.equals(c5805i.f22930a) && this.f22931b == c5805i.f22931b;
    }

    public final int hashCode() {
        return (this.f22930a.hashCode() * 31) + this.f22931b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Waiting(addresses=");
        sb.append(this.f22930a);
        sb.append(", port=");
        return AbstractC0203L.m514o(sb, this.f22931b, ")");
    }
}
