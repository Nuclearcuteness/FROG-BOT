package p029D2;

import p172U1.C4708q0;
import p199X1.AbstractC5622e;

/* renamed from: D2.v */
/* loaded from: classes3.dex */
public final class C0581v {

    /* renamed from: a */
    public final C4708q0 f2092a;

    /* renamed from: b */
    public final int[] f2093b;

    public C0581v(C4708q0 c4708q0, int[] iArr) {
        if (iArr.length == 0) {
            AbstractC5622e.m9358e("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f2092a = c4708q0;
        this.f2093b = iArr;
    }
}
