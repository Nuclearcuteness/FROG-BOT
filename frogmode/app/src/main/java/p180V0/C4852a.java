package p180V0;

import p188W.AbstractC5147m;

/* renamed from: V0.a */
/* loaded from: classes.dex */
public final class C4852a {

    /* renamed from: a */
    public final int f19431a;

    public C4852a(int i8) {
        this.f19431a = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4852a) && this.f19431a == ((C4852a) obj).f19431a;
    }

    public final int hashCode() {
        return this.f19431a;
    }

    public final String toString() {
        return AbstractC5147m.m8446q(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.f19431a, ')');
    }
}
