package p095L;

import java.util.List;
import p039E4.C0812O;
import p041E6.C0900B;
import p044F0.InterfaceC1041r;
import p100L4.C2880c2;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p228a5.C5945M0;
import p273f5.AbstractC7277l1;
import p359p0.C10506N;

/* renamed from: L.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2751d extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f9763u = 0;

    /* renamed from: v */
    public final /* synthetic */ Object f9764v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2751d(C2772y c2772y) {
        super(1, AbstractC5443j.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.f9764v = c2772y;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f9764v;
        switch (this.f9763u) {
            case 0:
                float[] fArr = ((C10506N) obj).f44621a;
                InterfaceC1041r interfaceC1041r = (InterfaceC1041r) ((C2772y) obj2).f9805C.getValue();
                if (interfaceC1041r != null) {
                    if (!interfaceC1041r.mo2095u()) {
                        interfaceC1041r = null;
                    }
                    if (interfaceC1041r != null) {
                        interfaceC1041r.mo2096x(fArr);
                        break;
                    }
                }
                break;
            default:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                List list = AbstractC7277l1.f29576a;
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5159d0(C2880c2.f10352z2, booleanValue, C2880c2.f10334w);
                if (booleanValue) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1863t();
                    ((C5945M0) obj2).m9850f(true);
                    break;
                }
                break;
        }
        return c0900b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2751d(C5945M0 c5945m0) {
        super(1, AbstractC5443j.class, "setWatchlistSync", "SettingsScreen$setWatchlistSync(Lcom/anilili/ui/profile/ProfileViewModel;Z)V", 0);
        this.f9764v = c5945m0;
    }
}
