package p437y4;

import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;

/* renamed from: y4.L1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C12150L1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ boolean f51254m;

    /* renamed from: n */
    public final /* synthetic */ long f51255n;

    public /* synthetic */ C12150L1(long j8, boolean z8) {
        this.f51254m = z8;
        this.f51255n = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12159O1 c12159o1 = (C12159O1) obj2;
        AbstractC5444k.m9028h((String) obj, "<unused var>");
        boolean z8 = this.f51254m;
        long j8 = this.f51255n;
        if (z8) {
            return new C12159O1(2, j8, j8 + 600000);
        }
        if (c12159o1 == null || j8 - c12159o1.f51289b > 120000) {
            c12159o1 = null;
        }
        int i8 = (c12159o1 != null ? c12159o1.f51288a : 0) + 1;
        return new C12159O1(i8, c12159o1 != null ? c12159o1.f51289b : j8, i8 >= 2 ? j8 + 120000 : 0L);
    }
}
