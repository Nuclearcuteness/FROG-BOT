package p269f1;

import androidx.compose.p231ui.viewinterop.AbstractC6102a;
import androidx.lifecycle.InterfaceC6230w;
import p041E6.C0900B;
import p041E6.C0907f;
import p062H0.C1351G;
import p073I3.InterfaceC1761g;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p295i0.InterfaceC7738q;

/* renamed from: f1.j */
/* loaded from: classes3.dex */
public final class C7083j extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: o */
    public static final C7083j f28479o = new C7083j(2, 0);

    /* renamed from: p */
    public static final C7083j f28480p = new C7083j(2, 1);

    /* renamed from: q */
    public static final C7083j f28481q = new C7083j(2, 2);

    /* renamed from: r */
    public static final C7083j f28482r = new C7083j(2, 3);

    /* renamed from: s */
    public static final C7083j f28483s = new C7083j(2, 4);

    /* renamed from: t */
    public static final C7083j f28484t = new C7083j(2, 5);

    /* renamed from: u */
    public static final C7083j f28485u = new C7083j(2, 6);

    /* renamed from: n */
    public final /* synthetic */ int f28486n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7083j(int i8, int i9) {
        super(i8);
        this.f28486n = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8;
        switch (this.f28486n) {
            case 0:
                AbstractC6102a.m10282c((C1351G) obj).setUpdateBlock((InterfaceC5042c) obj2);
                return C0900B.f3255a;
            case 1:
                AbstractC6102a.m10282c((C1351G) obj).setReleaseBlock((InterfaceC5042c) obj2);
                return C0900B.f3255a;
            case 2:
                AbstractC6102a.m10282c((C1351G) obj).setModifier((InterfaceC7738q) obj2);
                return C0900B.f3255a;
            case 3:
                AbstractC6102a.m10282c((C1351G) obj).setDensity((InterfaceC6447b) obj2);
                return C0900B.f3255a;
            case 4:
                AbstractC6102a.m10282c((C1351G) obj).setLifecycleOwner((InterfaceC6230w) obj2);
                return C0900B.f3255a;
            case 5:
                AbstractC6102a.m10282c((C1351G) obj).setSavedStateRegistryOwner((InterfaceC1761g) obj2);
                return C0900B.f3255a;
            default:
                C7088o m10282c = AbstractC6102a.m10282c((C1351G) obj);
                int ordinal = ((EnumC6458m) obj2).ordinal();
                if (ordinal != 0) {
                    i8 = 1;
                    if (ordinal != 1) {
                        throw new C0907f();
                    }
                } else {
                    i8 = 0;
                }
                m10282c.setLayoutDirection(i8);
                return C0900B.f3255a;
        }
    }
}
