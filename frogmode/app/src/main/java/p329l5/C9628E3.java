package p329l5;

import com.anilili.data.model.EpisodeItem;
import java.util.List;
import p039E4.C0812O;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.E3 */
/* loaded from: classes3.dex */
public final class C9628E3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ C9181U7 f40601m;

    /* renamed from: n */
    public final /* synthetic */ int f40602n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f40603o;

    /* renamed from: p */
    public final /* synthetic */ EpisodeItem f40604p;

    /* renamed from: q */
    public final /* synthetic */ boolean f40605q;

    /* renamed from: r */
    public final /* synthetic */ List f40606r;

    public C9628E3(C9181U7 c9181u7, int i8, C9132P2 c9132p2, EpisodeItem episodeItem, boolean z8, List list) {
        this.f40601m = c9181u7;
        this.f40602n = i8;
        this.f40603o = c9132p2;
        this.f40604p = episodeItem;
        this.f40605q = z8;
        this.f40606r = list;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C9132P2 m15345m = this.f40601m.f38640b.m15345m(this.f40602n);
        if (m15345m == null) {
            m15345m = this.f40603o;
        }
        C0812O c0812o = C0812O.f2913a;
        C0812O.m1862s(this.f40602n, this.f40604p.getNumber(), !this.f40605q, m15345m.f38352c, m15345m.f38361l, this.f40606r);
        return C0900B.f3255a;
    }
}
