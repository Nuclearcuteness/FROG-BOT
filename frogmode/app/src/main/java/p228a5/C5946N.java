package p228a5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: a5.N */
/* loaded from: classes3.dex */
public final class C5946N {

    /* renamed from: a */
    public final EnumC5948O f23525a;

    /* renamed from: b */
    public final int f23526b;

    /* renamed from: c */
    public final int f23527c;

    public C5946N(EnumC5948O enumC5948O, int i8, int i9) {
        AbstractC5444k.m9028h(enumC5948O, "stage");
        this.f23525a = enumC5948O;
        this.f23526b = i8;
        this.f23527c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5946N)) {
            return false;
        }
        C5946N c5946n = (C5946N) obj;
        return this.f23525a == c5946n.f23525a && this.f23526b == c5946n.f23526b && this.f23527c == c5946n.f23527c;
    }

    public final int hashCode() {
        return (((this.f23525a.hashCode() * 31) + this.f23526b) * 31) + this.f23527c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalImportProgress(stage=");
        sb.append(this.f23525a);
        sb.append(", completed=");
        sb.append(this.f23526b);
        sb.append(", total=");
        return AbstractC0203L.m514o(sb, this.f23527c, ")");
    }
}
