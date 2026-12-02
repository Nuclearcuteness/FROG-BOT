package p273f5;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5136g0;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC8276x5;

/* renamed from: f5.W */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7234W implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f29398m;

    /* renamed from: n */
    public final /* synthetic */ C5136g0 f29399n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f29400o;

    public /* synthetic */ C7234W(C5136g0 c5136g0, C5136g0 c5136g02, int i8) {
        this.f29398m = i8;
        this.f29399n = c5136g0;
        this.f29400o = c5136g02;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f29400o;
        C5136g0 c5136g02 = this.f29399n;
        switch (this.f29398m) {
            case 0:
                List list = AbstractC7277l1.f29576a;
                c5136g02.setValue(Boolean.FALSE);
                c5136g0.setValue(null);
                break;
            case 1:
                List list2 = AbstractC7277l1.f29576a;
                c5136g02.setValue(null);
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 2:
                List list3 = AbstractC7277l1.f29576a;
                c5136g02.setValue(null);
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 3:
                List list4 = AbstractC7277l1.f29576a;
                c5136g02.setValue(null);
                c5136g0.setValue(Boolean.TRUE);
                break;
            case 4:
                Set set = AbstractC7979T1.f33363a;
                c5136g02.setValue(Boolean.FALSE);
                c5136g0.setValue(Boolean.TRUE);
                break;
            default:
                List list5 = AbstractC8276x5.f35673a;
                c5136g02.setValue(Boolean.FALSE);
                c5136g0.setValue(Boolean.TRUE);
                break;
        }
        return c0900b;
    }
}
