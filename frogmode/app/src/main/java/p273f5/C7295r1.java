package p273f5;

import java.util.List;
import org.chromium.net.UrlRequest;
import p150R4.C3906j3;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p300i5.C8098f7;
import p329l5.C9705N;
import p329l5.C9759T0;
import p329l5.C9803Y;
import p329l5.C9964p3;
import p442z0.AbstractC12295c;

/* renamed from: f5.r1 */
/* loaded from: classes3.dex */
public final class C7295r1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f29936n;

    /* renamed from: o */
    public final /* synthetic */ List f29937o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7295r1(int i8, List list) {
        super(1);
        this.f29936n = i8;
        switch (i8) {
            case 5:
                C9705N c9705n = C9705N.f41005t;
                this.f29937o = list;
                super(1);
                break;
            case 7:
                C9803Y c9803y = C9803Y.f41590t;
                this.f29937o = list;
                super(1);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C9759T0 c9759t0 = C9759T0.f41283t;
                this.f29937o = list;
                super(1);
                break;
            case 18:
                C9964p3 c9964p3 = C9964p3.f42621t;
                this.f29937o = list;
                super(1);
                break;
            default:
                C8098f7 c8098f7 = C8098f7.f34289t;
                this.f29937o = list;
                break;
        }
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f29936n) {
            case 0:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 1:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 2:
                break;
            case 3:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 4:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 5:
                break;
            case 6:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 7:
                break;
            case 8:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 9:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 10:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 11:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case AbstractC12295c.f51960e /* 15 */:
                Integer num = (Integer) this.f29937o.get(((Number) obj).intValue());
                num.intValue();
                break;
            case 16:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 17:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 18:
                break;
            case 19:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 20:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 21:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 22:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 23:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 24:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 25:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 26:
                this.f29937o.get(((Number) obj).intValue());
                break;
            case 27:
                Integer num2 = (Integer) this.f29937o.get(((Number) obj).intValue());
                num2.intValue();
                break;
            case 28:
                this.f29937o.get(((Number) obj).intValue());
                break;
            default:
                this.f29937o.get(((Number) obj).intValue());
                break;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7295r1(int i8, List list, boolean z8) {
        super(1);
        this.f29936n = i8;
        this.f29937o = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7295r1(C3906j3 c3906j3, List list, int i8) {
        super(1);
        this.f29936n = i8;
        this.f29937o = list;
    }
}
