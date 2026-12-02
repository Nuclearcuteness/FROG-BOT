package p044F0;

import java.util.ArrayList;
import org.chromium.net.UrlRequest;
import p050F6.AbstractC1148q;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p329l5.C9786W0;
import p329l5.C9955o3;
import p442z0.AbstractC12295c;

/* renamed from: F0.Z */
/* loaded from: classes3.dex */
public final class C1012Z extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f3647n;

    /* renamed from: o */
    public final /* synthetic */ ArrayList f3648o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1012Z(int i8, ArrayList arrayList) {
        super(1);
        this.f3647n = i8;
        switch (i8) {
            case 21:
                C9955o3 c9955o3 = C9955o3.f42581t;
                this.f3648o = arrayList;
                super(1);
                break;
            default:
                C9786W0 c9786w0 = C9786W0.f41495t;
                this.f3648o = arrayList;
                break;
        }
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f3647n) {
            case 0:
                AbstractC1006T abstractC1006T = (AbstractC1006T) obj;
                ArrayList arrayList = this.f3648o;
                int size = arrayList.size();
                for (int i8 = 0; i8 < size; i8++) {
                    AbstractC1006T.m2111g(0, 0, abstractC1006T, (AbstractC1007U) arrayList.get(i8));
                }
                break;
            case 1:
                AbstractC1006T abstractC1006T2 = (AbstractC1006T) obj;
                ArrayList arrayList2 = this.f3648o;
                int size2 = arrayList2.size();
                for (int i9 = 0; i9 < size2; i9++) {
                    AbstractC1006T.m2110f(0, 0, abstractC1006T2, (AbstractC1007U) arrayList2.get(i9));
                }
                break;
            case 2:
                AbstractC1006T abstractC1006T3 = (AbstractC1006T) obj;
                ArrayList arrayList3 = this.f3648o;
                int size3 = arrayList3.size();
                for (int i10 = 0; i10 < size3; i10++) {
                    AbstractC1006T.m2108d(0, 0, abstractC1006T3, (AbstractC1007U) arrayList3.get(i10));
                }
                break;
            case 3:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 4:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 5:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 6:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 7:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 8:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 9:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 10:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 11:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC1006T abstractC1006T4 = (AbstractC1006T) obj;
                ArrayList arrayList4 = this.f3648o;
                int size4 = arrayList4.size();
                for (int i11 = 0; i11 < size4; i11++) {
                    AbstractC1006T.m2110f(0, 0, abstractC1006T4, (AbstractC1007U) arrayList4.get(i11));
                }
                break;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC1006T abstractC1006T5 = (AbstractC1006T) obj;
                ArrayList arrayList5 = this.f3648o;
                int m2344g0 = AbstractC1148q.m2344g0(arrayList5);
                if (m2344g0 >= 0) {
                    int i12 = 0;
                    while (true) {
                        AbstractC1006T.m2110f(0, 0, abstractC1006T5, (AbstractC1007U) arrayList5.get(i12));
                        if (i12 != m2344g0) {
                            i12++;
                        }
                    }
                }
                break;
            case 16:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 17:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 18:
                break;
            case 19:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 20:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 21:
                break;
            case 22:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 23:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 24:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 25:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 26:
                this.f3648o.get(((Number) obj).intValue());
                break;
            case 27:
                this.f3648o.get(((Number) obj).intValue());
                break;
            default:
                this.f3648o.get(((Number) obj).intValue());
                break;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1012Z(int i8, ArrayList arrayList, boolean z8) {
        super(1);
        this.f3647n = i8;
        this.f3648o = arrayList;
    }
}
