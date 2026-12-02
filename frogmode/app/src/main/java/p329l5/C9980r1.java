package p329l5;

import com.frogmode.skeleton.ListeningService;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p320k5.C9301h3;

/* renamed from: l5.r1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9980r1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42692m;

    /* renamed from: n */
    public final /* synthetic */ int f42693n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42694o;

    public /* synthetic */ C9980r1(int i8, InterfaceC5122Z interfaceC5122Z, int i9) {
        this.f42692m = i9;
        this.f42693n = i8;
        this.f42694o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        int i8 = this.f42693n;
        InterfaceC5122Z interfaceC5122Z = this.f42694o;
        switch (this.f42692m) {
            case 0:
                C9301h3 c9301h3 = ListeningService.f26594y;
                C9301h3.m15455d(i8);
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            default:
                ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(Integer.valueOf(i8));
                break;
        }
        return c0900b;
    }
}
