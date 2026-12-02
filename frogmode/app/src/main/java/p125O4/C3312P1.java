package p125O4;

import p050F6.AbstractC1145n;
import p117N4.C3173d;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: O4.P1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3312P1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f11917m;

    /* renamed from: n */
    public final /* synthetic */ C3319R1 f11918n;

    public /* synthetic */ C3312P1(C3319R1 c3319r1, int i8) {
        this.f11917m = i8;
        this.f11918n = c3319r1;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11917m) {
            case 0:
                C3319R1 c3319r1 = this.f11918n;
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                C3323S1 c3323s1 = C3323S1.f11947a;
                return C3323S1.m5890d(str, c3319r1.f11935b, C3323S1.f11953g);
            default:
                AbstractC5444k.m9028h((C3319R1) obj, "it");
                byte[] bArr = new byte[16];
                C3323S1.f11950d.nextBytes(bArr);
                String m2280n0 = AbstractC1145n.m2280n0(bArr, "", new C3173d(18), 30);
                C3323S1.f11948b.put(m2280n0, this.f11918n);
                return m2280n0;
        }
    }
}
