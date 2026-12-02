package p300i5;

import java.util.ArrayList;

/* renamed from: i5.U */
/* loaded from: classes3.dex */
public final class C7986U {

    /* renamed from: a */
    public final int f33416a;

    /* renamed from: b */
    public final ArrayList f33417b;

    public C7986U(int i8, ArrayList arrayList) {
        this.f33416a = i8;
        this.f33417b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7986U)) {
            return false;
        }
        C7986U c7986u = (C7986U) obj;
        return this.f33416a == c7986u.f33416a && this.f33417b.equals(c7986u.f33417b);
    }

    public final int hashCode() {
        return this.f33417b.hashCode() + (this.f33416a * 31);
    }

    public final String toString() {
        return "EmbedCaptionList(current=" + this.f33416a + ", labels=" + this.f33417b + ")";
    }
}
