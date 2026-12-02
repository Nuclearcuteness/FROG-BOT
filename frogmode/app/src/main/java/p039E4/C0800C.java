package p039E4;

import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import p041E6.C0900B;
import p041E6.C0917p;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: E4.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0800C implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f2874m;

    /* renamed from: n */
    public final /* synthetic */ int f2875n;

    public /* synthetic */ C0800C(int i8, int i9) {
        this.f2874m = i9;
        this.f2875n = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f2874m) {
            case 0:
                return Boolean.valueOf(((Double) obj).doubleValue() <= ((double) this.f2875n));
            case 1:
                ((Integer) obj).intValue();
                throw new IndexOutOfBoundsException("Collection doesn't contain element at index " + this.f2875n + '.');
            case 2:
                C0917p c0917p = (C0917p) obj;
                AbstractC5444k.m9028h(c0917p, "<destruct>");
                return Integer.valueOf(((Number) c0917p.f3278m).intValue() - this.f2875n);
            case 3:
                return Integer.valueOf(((Integer) obj).intValue() * this.f2875n);
            case 4:
                return Integer.valueOf((-((Integer) obj).intValue()) * this.f2875n);
            case 5:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "it");
                return Boolean.valueOf(media.getId() != this.f2875n);
            case 6:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Hue " + this.f2875n + " degrees");
                return C0900B.f3255a;
            case 7:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5640k(c3223k2, this.f2875n + " unread");
                return C0900B.f3255a;
            default:
                EpisodesResult episodesResult = (EpisodesResult) obj;
                AbstractC5444k.m9028h(episodesResult, "it");
                return Boolean.valueOf(episodesResult.getProviders().size() >= ((int) (((double) this.f2875n) * 0.5d)));
        }
    }
}
