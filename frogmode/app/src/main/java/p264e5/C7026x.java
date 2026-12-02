package p264e5;

import com.anilili.data.model.DiscoverFilters;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: e5.x */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7026x implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28334m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f28335n;

    /* renamed from: o */
    public final /* synthetic */ String f28336o;

    public /* synthetic */ C7026x(C6961I0 c6961i0, String str, int i8) {
        this.f28334m = i8;
        this.f28335n = c6961i0;
        this.f28336o = str;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f28334m) {
            case 0:
                this.f28335n.m12266q(this.f28336o, false);
                break;
            case 1:
                this.f28335n.m12268s(this.f28336o, false);
                break;
            case 2:
                this.f28335n.m12266q(this.f28336o, true);
                break;
            case 3:
                this.f28335n.m12268s(this.f28336o, true);
                break;
            default:
                C6961I0 c6961i0 = this.f28335n;
                String str = this.f28336o;
                AbstractC5444k.m9028h(str, "value");
                c6961i0.m12254I(c6961i0.m12260k().getExcludedGenres().contains(str) ? DiscoverFilters.copy$default(c6961i0.m12260k(), null, null, null, AbstractC1130L.m2240S(c6961i0.m12260k().getExcludedGenres(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097143, null) : c6961i0.m12260k().getGenres().contains(str) ? DiscoverFilters.copy$default(c6961i0.m12260k(), null, AbstractC1130L.m2240S(c6961i0.m12260k().getGenres(), str), null, AbstractC1130L.m2243V(c6961i0.m12260k().getExcludedGenres(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097141, null) : DiscoverFilters.copy$default(c6961i0.m12260k(), null, AbstractC1130L.m2243V(c6961i0.m12260k().getGenres(), str), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 2097149, null), 120L);
                break;
        }
        return C0900B.f3255a;
    }
}
