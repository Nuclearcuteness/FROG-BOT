package p026D;

import java.util.ArrayList;
import p008B.AbstractC0203L;
import p181V1.AbstractC4881d;
import p244c1.InterfaceC6447b;

/* renamed from: D.c */
/* loaded from: classes3.dex */
public final class C0495c implements InterfaceC0497e {

    /* renamed from: a */
    public final int f1760a;

    public C0495c(int i8) {
        this.f1760a = i8;
        if (i8 <= 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Provided count ", i8, " should be larger than zero").toString());
        }
    }

    @Override // p026D.InterfaceC0497e
    /* renamed from: a */
    public final ArrayList mo1267a(InterfaceC6447b interfaceC6447b, int i8, int i9) {
        return AbstractC4881d.m8099d(i8, this.f1760a, i9);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0495c) {
            return this.f1760a == ((C0495c) obj).f1760a;
        }
        return false;
    }

    public final int hashCode() {
        return -this.f1760a;
    }
}
