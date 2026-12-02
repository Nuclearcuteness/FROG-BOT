package p329l5;

import com.frogmode.skeleton.ListeningService;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p279g2.C7402D;
import p320k5.C9291g3;
import p320k5.C9301h3;

/* renamed from: l5.f6 */
/* loaded from: classes3.dex */
public final class C9877f6 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42070m;

    /* renamed from: n */
    public final /* synthetic */ C9291g3 f42071n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42072o;

    public /* synthetic */ C9877f6(C9291g3 c9291g3, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f42070m = i8;
        this.f42071n = c9291g3;
        this.f42072o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42072o;
        C9291g3 c9291g3 = this.f42071n;
        switch (this.f42070m) {
            case 0:
                C9301h3 c9301h3 = ListeningService.f26594y;
                C9301h3.m15453b(c9291g3, -1);
                interfaceC5122Z.setValue(C9301h3.m15454c());
                return c0900b;
            case 1:
                C9301h3 c9301h32 = ListeningService.f26594y;
                C9301h3.m15453b(c9291g3, 1);
                interfaceC5122Z.setValue(C9301h3.m15454c());
                return c0900b;
            default:
                C9301h3 c9301h33 = ListeningService.f26594y;
                ListeningService listeningService = ListeningService.f26595z;
                if (listeningService != null) {
                    C7402D c7402d = listeningService.f26596s;
                    if (c7402d == null) {
                        AbstractC5444k.m9032l("player");
                        throw null;
                    }
                    int mo5688U0 = c7402d.mo5688U0();
                    int i8 = c9291g3.f39167a;
                    if (i8 >= 0 && i8 < mo5688U0 && AbstractC5444k.m9023c(c7402d.mo5678P0(i8), c9291g3.f39168b)) {
                        c7402d.mo5739u0(i8);
                        if (c7402d.mo5688U0() == 0) {
                            c7402d.stop();
                        }
                    }
                }
                interfaceC5122Z.setValue(C9301h3.m15454c());
                return c0900b;
        }
    }
}
