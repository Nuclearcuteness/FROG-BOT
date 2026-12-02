package p159S4;

import com.anilili.data.model.EpisodeItem;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;

/* renamed from: S4.Y0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4127Y0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15247m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f15248n;

    public /* synthetic */ C4127Y0(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f15247m = i8;
        this.f15248n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15247m) {
            case 0:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                AbstractC5444k.m9028h(episodeItem, "episode");
                InterfaceC5122Z interfaceC5122Z = this.f15248n;
                interfaceC5122Z.setValue(booleanValue ? AbstractC1130L.m2243V((Set) interfaceC5122Z.getValue(), episodeItem.getPipeId()) : AbstractC1130L.m2240S((Set) interfaceC5122Z.getValue(), episodeItem.getPipeId()));
                break;
            case 1:
                ((Long) obj2).getClass();
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                this.f15248n.setValue("The video stopped loading. Try again.");
                break;
            default:
                this.f15248n.setValue(Boolean.valueOf(!AbstractC6463r.m11194n(r2)));
                break;
        }
        return C0900B.f3255a;
    }
}
