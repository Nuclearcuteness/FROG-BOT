package p302i7;

import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p150R4.C3797K2;
import p167T4.C4564h;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p228a5.C5965X;
import p264e5.C6976W;
import p329l5.C9615D;
import p329l5.C9894h5;
import p329l5.C9895h6;
import p329l5.C9906j;
import p329l5.C9912j5;
import p339m6.RunnableC10201z;
import p442z0.AbstractC12295c;

/* renamed from: i7.d */
/* loaded from: classes3.dex */
public final class C8382d extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f36043n;

    /* renamed from: o */
    public final /* synthetic */ Object f36044o;

    /* renamed from: p */
    public final /* synthetic */ Object f36045p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8382d(Object obj, int i8, Object obj2) {
        super(1);
        this.f36043n = i8;
        this.f36044o = obj;
        this.f36045p = obj2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f36043n) {
            case 0:
                ((C8383e) this.f36044o).f36046o.removeCallbacks((RunnableC10201z) this.f36045p);
                return C0900B.f3255a;
            case 1:
                ((C9906j) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
                return "creator-post";
            case 2:
                return ((C9906j) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 3:
                return ((C9906j) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 4:
                return ((C9906j) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 5:
                int intValue = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue), this.f36045p.get(intValue));
            case 6:
                return ((C9906j) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 7:
                return ((C9906j) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            case 8:
                int intValue2 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue2), ((List) this.f36045p).get(intValue2));
            case 9:
                int intValue3 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue3), ((List) this.f36045p).get(intValue3));
            case 10:
                int intValue4 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue4), ((List) this.f36045p).get(intValue4));
            case 11:
                int intValue5 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue5), ((List) this.f36045p).get(intValue5));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int intValue6 = ((Number) obj).intValue();
                return ((C5965X) this.f36044o).mo3i(Integer.valueOf(intValue6), ((List) this.f36045p).get(intValue6));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return ((C9906j) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return ((C9906j) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            case AbstractC12295c.f51960e /* 15 */:
                return ((C9906j) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            case 16:
                return ((C9906j) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            case 17:
                return ((C9906j) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            case 18:
                int intValue7 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue7), ((List) this.f36045p).get(intValue7));
            case 19:
                int intValue8 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue8), ((List) this.f36045p).get(intValue8));
            case 20:
                int intValue9 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue9), ((List) this.f36045p).get(intValue9));
            case 21:
                int intValue10 = ((Number) obj).intValue();
                return ((C3797K2) this.f36044o).mo3i(Integer.valueOf(intValue10), ((List) this.f36045p).get(intValue10));
            case 22:
                return ((C9906j) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 23:
                int intValue11 = ((Number) obj).intValue();
                return ((C9912j5) this.f36044o).mo3i(Integer.valueOf(intValue11), ((List) this.f36045p).get(intValue11));
            case 24:
                int intValue12 = ((Number) obj).intValue();
                return ((C6976W) this.f36044o).mo3i(Integer.valueOf(intValue12), ((List) this.f36045p).get(intValue12));
            case 25:
                return ((C9894h5) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 26:
                return ((C4564h) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 27:
                return ((C9894h5) this.f36044o).mo350c(((List) this.f36045p).get(((Number) obj).intValue()));
            case 28:
                return ((C9615D) this.f36044o).mo350c(((ArrayList) this.f36045p).get(((Number) obj).intValue()));
            default:
                int intValue13 = ((Number) obj).intValue();
                return ((C9895h6) this.f36044o).mo3i(Integer.valueOf(intValue13), ((List) this.f36045p).get(intValue13));
        }
    }
}
