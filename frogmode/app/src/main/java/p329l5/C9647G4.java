package p329l5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p442z0.AbstractC12295c;

/* renamed from: l5.G4 */
/* loaded from: classes3.dex */
public final class C9647G4 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f40704n;

    /* renamed from: o */
    public final /* synthetic */ List f40705o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9647G4(int i8, List list) {
        super(1);
        this.f40704n = i8;
        this.f40705o = list;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f40704n) {
            case 0:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 1:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 2:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 3:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 4:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 5:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 6:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 7:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 8:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 9:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 10:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 11:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return C9694L6.f40947t.get(this.f40705o.get(((Number) obj).intValue()));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case AbstractC12295c.f51960e /* 15 */:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 16:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 17:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 18:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 19:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 20:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 21:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 22:
                return "poster";
            case 23:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            case 24:
                this.f40705o.get(((Number) obj).intValue());
                return null;
            default:
                return "rank";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9647G4(List list) {
        super(1);
        this.f40704n = 13;
        C9694L6 c9694l6 = C9694L6.f40947t;
        this.f40705o = list;
    }
}
