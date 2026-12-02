package p264e5;

import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.WatchedFilter;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p304j$.time.LocalDate;

/* renamed from: e5.y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7028y implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28339m;

    /* renamed from: n */
    public final /* synthetic */ C6961I0 f28340n;

    public /* synthetic */ C7028y(C6961I0 c6961i0, int i8) {
        this.f28339m = i8;
        this.f28340n = c6961i0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        if (r3.intValue() != r4) goto L20;
     */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        switch (this.f28339m) {
            case 0:
                this.f28340n.m12247B(null);
                break;
            case 1:
                this.f28340n.m12272w(null, null);
                break;
            case 2:
                this.f28340n.m12275z(null);
                break;
            case 3:
                this.f28340n.m12271v(false);
                break;
            case 4:
                this.f28340n.m12274y(WatchedFilter.OFF);
                break;
            case 5:
                this.f28340n.m12257h();
                break;
            case 6:
                this.f28340n.m12256g();
                break;
            case 7:
                this.f28340n.m12251F(null, null);
                break;
            case 8:
                this.f28340n.m12248C(null);
                break;
            case 9:
                this.f28340n.m12273x(null);
                break;
            case 10:
                this.f28340n.m12270u(null);
                break;
            case 11:
                this.f28340n.m12252G(-1);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f28340n.m12252G(1);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                this.f28340n.m12262m("");
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C6961I0 c6961i0 = this.f28340n;
                if (c6961i0.m12260k().getSeason() != null) {
                    c6961i0.m12256g();
                } else {
                    LocalDate now = LocalDate.now();
                    C6965K0 m12277b = AbstractC6963J0.m12277b(now.getMonthValue(), now.getYear());
                    if (AbstractC5444k.m9023c(c6961i0.m12260k().getSeason(), m12277b.m12282b())) {
                        Integer year = c6961i0.m12260k().getYear();
                        int m12283c = m12277b.m12283c();
                        if (year != null) {
                            break;
                        }
                    }
                    c6961i0.m12254I(DiscoverFilters.copy$default(c6961i0.m12260k(), null, null, null, null, null, null, null, Integer.valueOf(m12277b.m12283c()), m12277b.m12282b(), null, null, null, null, null, null, null, null, null, false, null, null, 2095231, null), 0L);
                }
                break;
            default:
                C6961I0 c6961i02 = this.f28340n;
                c6961i02.m12273x(AbstractC5444k.m9023c(c6961i02.m12260k().getFormat(), "MOVIE") ? null : "MOVIE");
                break;
        }
        return C0900B.f3255a;
    }
}
