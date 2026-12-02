package p329l5;

import java.util.LinkedHashMap;
import p041E6.C0900B;
import p078J.C1883t;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p195W6.AbstractC5444k;
import p320k5.C9402s0;
import p333m0.AbstractC10102f;
import p359p0.C10529f0;
import p399u.AbstractC11155I;
import p399u.C11147A;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11179d0;
import p399u.C11183f0;
import p399u.C11191n;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;

/* renamed from: l5.d0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9852d0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f41939m;

    /* renamed from: n */
    public final /* synthetic */ C9402s0 f41940n;

    public /* synthetic */ C9852d0(C9402s0 c9402s0, int i8) {
        this.f41939m = i8;
        this.f41940n = c9402s0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f41939m) {
            case 0:
                this.f41940n.m15646p(((Boolean) obj).booleanValue());
                return C0900B.f3255a;
            case 1:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                C9402s0 c9402s0 = this.f41940n;
                c9402s0.f39692k.setValue(bool);
                c9402s0.f39682a.edit().putBoolean("reduceMotion", booleanValue).apply();
                return C0900B.f3255a;
            case 2:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                C9402s0 c9402s02 = this.f41940n;
                c9402s02.f39693l.setValue(bool2);
                c9402s02.f39682a.edit().putBoolean("compactGrid", booleanValue2).apply();
                return C0900B.f3255a;
            case 3:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue3 = bool3.booleanValue();
                C9402s0 c9402s03 = this.f41940n;
                c9402s03.f39695n.setValue(bool3);
                c9402s03.f39682a.edit().putBoolean("showGrid", booleanValue3).apply();
                return C0900B.f3255a;
            case 4:
                Boolean bool4 = (Boolean) obj;
                boolean booleanValue4 = bool4.booleanValue();
                C9402s0 c9402s04 = this.f41940n;
                c9402s04.f39698q.setValue(bool4);
                c9402s04.f39682a.edit().putBoolean("blur", booleanValue4).apply();
                return C0900B.f3255a;
            case 5:
                Boolean bool5 = (Boolean) obj;
                boolean booleanValue5 = bool5.booleanValue();
                C9402s0 c9402s05 = this.f41940n;
                c9402s05.f39694m.setValue(bool5);
                c9402s05.f39682a.edit().putBoolean("showFps", booleanValue5).apply();
                return C0900B.f3255a;
            case 6:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C1883t(15, this.f41940n);
            case 7:
                this.f41940n.m15646p(((Boolean) obj).booleanValue());
                return C0900B.f3255a;
            default:
                AbstractC5444k.m9028h((C11191n) obj, "$this$AnimatedContent");
                if (this.f41940n.m15637g()) {
                    return AbstractC10102f.m16039F0(AbstractC11155I.m18401b(AbstractC11365d.m18587r(120, 0, null, 6), 2), AbstractC11155I.m18402c(AbstractC11365d.m18587r(120, 0, null, 6), 2));
                }
                return AbstractC10102f.m16039F0(AbstractC11155I.m18401b(AbstractC11365d.m18587r(320, 80, null, 4), 2).m18405a(new C11160N(new C11183f0((C11162P) null, (C11179d0) null, (C11147A) null, new C11167V(0.94f, C10529f0.f44683b, AbstractC11365d.m18587r(380, 0, AbstractC11323A.f48058a, 2)), (LinkedHashMap) null, 55))), AbstractC11155I.m18402c(AbstractC11365d.m18587r(200, 0, null, 6), 2).m18406a(new C11161O(new C11183f0((C11162P) null, (C11179d0) null, (C11147A) null, new C11167V(1.04f, C10529f0.f44683b, AbstractC11365d.m18587r(260, 0, null, 6)), (LinkedHashMap) null, 55))));
        }
    }
}
