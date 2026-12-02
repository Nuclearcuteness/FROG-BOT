package p202X4;

import p008B.AbstractC0203L;
import p181V1.AbstractC4881d;

/* renamed from: X4.a */
/* loaded from: classes3.dex */
public final class C5655a implements InterfaceC5662h {

    /* renamed from: a */
    public final int f22567a;

    public C5655a(int i8) {
        this.f22567a = i8;
    }

    @Override // p202X4.InterfaceC5662h
    /* renamed from: a */
    public final String mo9451a() {
        return AbstractC4881d.m8100d0(this);
    }

    /* renamed from: b */
    public final int m9452b() {
        return this.f22567a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5655a) && this.f22567a == ((C5655a) obj).f22567a;
    }

    public final int hashCode() {
        return this.f22567a;
    }

    public final String toString() {
        return AbstractC0203L.m514o(new StringBuilder("Anime(id="), this.f22567a, ")");
    }
}
