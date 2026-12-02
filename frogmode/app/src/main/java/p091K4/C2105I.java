package p091K4;

import java.util.Arrays;
import p195W6.AbstractC5444k;

/* renamed from: K4.I */
/* loaded from: classes3.dex */
public final class C2105I {

    /* renamed from: a */
    public final C2419f f7627a;

    /* renamed from: b */
    public final byte[] f7628b;

    public C2105I(C2419f c2419f, byte[] bArr) {
        this.f7627a = c2419f;
        this.f7628b = bArr;
    }

    /* renamed from: a */
    public final C2419f m4252a() {
        return this.f7627a;
    }

    /* renamed from: b */
    public final byte[] m4253b() {
        return this.f7628b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2105I)) {
            return false;
        }
        C2105I c2105i = (C2105I) obj;
        return AbstractC5444k.m9023c(this.f7627a, c2105i.f7627a) && AbstractC5444k.m9023c(this.f7628b, c2105i.f7628b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7628b) + (this.f7627a.hashCode() * 31);
    }

    public final String toString() {
        return "BuildMaterial(build=" + this.f7627a + ", mask=" + Arrays.toString(this.f7628b) + ")";
    }
}
