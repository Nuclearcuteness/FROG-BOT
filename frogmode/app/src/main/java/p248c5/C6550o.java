package p248c5;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p359p0.C10516Y;

/* renamed from: c5.o */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6550o implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f26466m;

    /* renamed from: n */
    public final /* synthetic */ float f26467n;

    /* renamed from: o */
    public final /* synthetic */ Object f26468o;

    public /* synthetic */ C6550o(float f8, int i8, Object obj) {
        this.f26466m = i8;
        this.f26468o = obj;
        this.f26467n = f8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f26466m) {
            case 0:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                float floatValue = ((Number) ((InterfaceC5040a) this.f26468o).mo15a()).floatValue();
                c10516y.m16921a(floatValue);
                c10516y.m16929k(this.f26467n);
                float f8 = 1.25f - (floatValue * 0.25f);
                c10516y.m16930l(f8);
                c10516y.m16931m(f8);
                break;
            default:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                EpisodeItem episodeItem = (EpisodeItem) this.f26468o;
                AbstractC3234v.m5635f(c3223k, "Episode " + episodeItem.getDisplayNumber() + (episodeItem.getFiller() ? ", filler" : ""));
                float f9 = this.f26467n;
                if (f9 >= 0.999f) {
                    AbstractC3234v.m5640k(c3223k, "Watched");
                } else if (f9 > 0.01f) {
                    AbstractC3234v.m5640k(c3223k, ((int) (f9 * 100)) + " percent watched");
                }
                break;
        }
        return C0900B.f3255a;
    }
}
