package p329l5;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.G3 */
/* loaded from: classes3.dex */
public final class C9646G3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f40700m;

    /* renamed from: n */
    public final /* synthetic */ int f40701n;

    /* renamed from: o */
    public final /* synthetic */ Object f40702o;

    /* renamed from: p */
    public final /* synthetic */ Object f40703p;

    public /* synthetic */ C9646G3(Object obj, int i8, Object obj2, int i9) {
        this.f40700m = i9;
        this.f40701n = i8;
        this.f40702o = obj;
        this.f40703p = obj2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f40700m) {
            case 0:
                ((C9181U7) this.f40702o).m15318o(new C9101L7(this.f40701n, (int) ((EpisodeItem) this.f40703p).getNumber()));
                break;
            case 1:
                ((InterfaceC5122Z) this.f40702o).setValue(Boolean.TRUE);
                ((C5130d0) this.f40703p).m8390g(this.f40701n);
                break;
            default:
                ((C9181U7) this.f40702o).m15318o(new C9101L7(((C9132P2) this.f40703p).f38350a, this.f40701n));
                break;
        }
        return C0900B.f3255a;
    }

    public C9646G3(C9181U7 c9181u7, int i8, EpisodeItem episodeItem) {
        this.f40700m = 0;
        this.f40702o = c9181u7;
        this.f40701n = i8;
        this.f40703p = episodeItem;
    }
}
