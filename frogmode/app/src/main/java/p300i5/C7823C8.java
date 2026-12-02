package p300i5;

import com.anilili.data.model.EpisodesResult;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p322k7.InterfaceC9519i;

/* renamed from: i5.C8 */
/* loaded from: classes3.dex */
public final class C7823C8 implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ Set f32057m;

    /* renamed from: n */
    public final /* synthetic */ C7893J8 f32058n;

    /* renamed from: o */
    public final /* synthetic */ int f32059o;

    public C7823C8(Set set, C7893J8 c7893j8, int i8) {
        this.f32057m = set;
        this.f32058n = c7893j8;
        this.f32059o = i8;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        int i8 = this.f32059o;
        C7843E8.m13455s(this.f32057m, this.f32058n, i8, (EpisodesResult) obj, "fast-native-partial");
        return C0900B.f3255a;
    }
}
