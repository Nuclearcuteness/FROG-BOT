package p136P7;

import java.util.RandomAccess;
import p050F6.AbstractC1137f;

/* renamed from: P7.z */
/* loaded from: classes.dex */
public final class C3604z extends AbstractC1137f implements RandomAccess {

    /* renamed from: m */
    public final C3591m[] f13025m;

    /* renamed from: n */
    public final int[] f13026n;

    public C3604z(C3591m[] c3591mArr, int[] iArr) {
        this.f13025m = c3591mArr;
        this.f13026n = iArr;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f13025m.length;
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof C3591m) {
            return super.contains((C3591m) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        return this.f13025m[i8];
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof C3591m) {
            return super.indexOf((C3591m) obj);
        }
        return -1;
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof C3591m) {
            return super.lastIndexOf((C3591m) obj);
        }
        return -1;
    }
}
