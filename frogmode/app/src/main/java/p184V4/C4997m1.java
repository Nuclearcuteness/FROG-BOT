package p184V4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p195W6.AbstractC5444k;
import p290h4.C7575f;
import p290h4.C7577h;

/* renamed from: V4.m1 */
/* loaded from: classes3.dex */
public final class C4997m1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f20196m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f20197n;

    public /* synthetic */ C4997m1(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f20196m = i8;
        this.f20197n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f20197n;
        switch (this.f20196m) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                float f8 = AbstractC4925I1.f19757a;
                interfaceC5122Z.setValue(bool);
                break;
            case 1:
                AbstractC5444k.m9028h((C7577h) obj, "it");
                int i8 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            default:
                AbstractC5444k.m9028h((C7575f) obj, "it");
                int i9 = AbstractC5343e2.f21676c;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
        }
        return c0900b;
    }
}
