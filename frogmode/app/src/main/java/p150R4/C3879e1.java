package p150R4;

import com.anilili.data.model.EpisodeItem;
import java.util.Set;
import p041E6.C0900B;
import p078J.C1854e0;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: R4.e1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3879e1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14126m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f14127n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f14128o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f14129p;

    public /* synthetic */ C3879e1(InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f14126m = i8;
        this.f14127n = interfaceC5042c;
        this.f14128o = interfaceC5122Z;
        this.f14129p = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f14126m) {
            case 0:
                AbstractC5444k.m9028h((C1854e0) obj, "$this$KeyboardActions");
                AbstractC3780G1.m7010Z(this.f14127n, this.f14128o, this.f14129p);
                return C0900B.f3255a;
            case 1:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                String str = (String) this.f14127n.mo350c(episodeItem);
                return Boolean.valueOf(((Set) this.f14128o.getValue()).contains(str) || ((Set) this.f14129p.getValue()).contains(str));
            default:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "pin");
                InterfaceC5122Z interfaceC5122Z = this.f14128o;
                String str3 = (String) interfaceC5122Z.getValue();
                InterfaceC5122Z interfaceC5122Z2 = this.f14129p;
                if (str3 == null) {
                    interfaceC5122Z.setValue(str2);
                    interfaceC5122Z2.setValue(null);
                } else if (str3.equals(str2)) {
                    this.f14127n.mo350c(str2);
                } else {
                    interfaceC5122Z.setValue(null);
                    interfaceC5122Z2.setValue("Those didn't match. Choose the PIN again.");
                }
                return C0900B.f3255a;
        }
    }
}
