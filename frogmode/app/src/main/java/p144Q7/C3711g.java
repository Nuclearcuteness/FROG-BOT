package p144Q7;

import java.io.IOException;
import p041E6.C0900B;
import p136P7.C3569E;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p195W6.C5457x;

/* renamed from: Q7.g */
/* loaded from: classes3.dex */
public final class C3711g extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f13462n = 1;

    /* renamed from: o */
    public final /* synthetic */ C3569E f13463o;

    /* renamed from: p */
    public final /* synthetic */ C5457x f13464p;

    /* renamed from: q */
    public final /* synthetic */ C5457x f13465q;

    /* renamed from: r */
    public final /* synthetic */ C5457x f13466r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3711g(C3569E c3569e, C5457x c5457x, C5457x c5457x2, C5457x c5457x3) {
        super(2);
        this.f13463o = c3569e;
        this.f13464p = c5457x;
        this.f13465q = c5457x2;
        this.f13466r = c5457x3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f13462n) {
            case 0:
                int intValue = ((Number) obj).intValue();
                long longValue = ((Number) obj2).longValue();
                if (intValue == 1) {
                    C5457x c5457x = this.f13464p;
                    if (c5457x.f22113m != null) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 repeated");
                    }
                    if (longValue != 24) {
                        throw new IOException("bad zip: NTFS extra attribute tag 0x0001 size != 24");
                    }
                    C3569E c3569e = this.f13463o;
                    c5457x.f22113m = Long.valueOf(c3569e.m6581t());
                    this.f13465q.f22113m = Long.valueOf(c3569e.m6581t());
                    this.f13466r.f22113m = Long.valueOf(c3569e.m6581t());
                }
                return C0900B.f3255a;
            default:
                int intValue2 = ((Number) obj).intValue();
                long longValue2 = ((Number) obj2).longValue();
                if (intValue2 == 21589) {
                    if (longValue2 < 1) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    C3569E c3569e2 = this.f13463o;
                    byte m6571e = c3569e2.m6571e();
                    boolean z8 = (m6571e & 1) == 1;
                    boolean z9 = (m6571e & 2) == 2;
                    boolean z10 = (m6571e & 4) == 4;
                    long j8 = z8 ? 5L : 1L;
                    if (z9) {
                        j8 += 4;
                    }
                    if (z10) {
                        j8 += 4;
                    }
                    if (longValue2 < j8) {
                        throw new IOException("bad zip: extended timestamp extra too short");
                    }
                    if (z8) {
                        this.f13464p.f22113m = Integer.valueOf(c3569e2.m6579q());
                    }
                    if (z9) {
                        this.f13465q.f22113m = Integer.valueOf(c3569e2.m6579q());
                    }
                    if (z10) {
                        this.f13466r.f22113m = Integer.valueOf(c3569e2.m6579q());
                    }
                }
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3711g(C5457x c5457x, C3569E c3569e, C5457x c5457x2, C5457x c5457x3) {
        super(2);
        this.f13464p = c5457x;
        this.f13463o = c3569e;
        this.f13465q = c5457x2;
        this.f13466r = c5457x3;
    }
}
