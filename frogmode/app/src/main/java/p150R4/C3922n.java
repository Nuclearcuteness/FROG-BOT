package p150R4;

import com.anilili.data.model.Media;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p039E4.C0799B;
import p041E6.C0900B;
import p069I.C1522f;
import p117N4.C3172c;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p140Q3.AbstractC3656a;
import p159S4.AbstractC4167m0;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p193W4.AbstractC5343e2;
import p193W4.C5274J;
import p219Z4.C5816U;
import p228a5.AbstractC5988i;
import p247c4.AbstractC6513v;
import p248c5.AbstractC6526I;
import p261e0.C6928a;
import p273f5.C7272k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.C8025Y2;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9321j3;
import p320k5.EnumC9062H4;
import p329l5.AbstractC9802X7;
import p408v0.C11428g;
import p442z0.AbstractC12295c;

/* renamed from: R4.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3922n implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14347m;

    /* renamed from: n */
    public final /* synthetic */ Object f14348n;

    /* renamed from: o */
    public final /* synthetic */ int f14349o;

    /* renamed from: p */
    public final /* synthetic */ Object f14350p;

    /* renamed from: q */
    public final /* synthetic */ Object f14351q;

    public /* synthetic */ C3922n(int i8, String str, String str2, List list) {
        this.f14347m = 12;
        this.f14351q = str;
        this.f14348n = str2;
        this.f14350p = list;
        this.f14349o = i8;
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14347m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f14351q;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f14348n;
                AbstractC3780G1.m7038r((List) this.f14350p, this.f14349o, interfaceC5042c, interfaceC5040a, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f14351q;
                AbstractC3488b.m6394f((C3172c) this.f14350p, (InterfaceC5040a) this.f14348n, interfaceC7738q, (C5155q) obj, m8587h02, this.f14349o);
                break;
            case 2:
                ((Integer) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC3838V0.m7059a((C0799B) this.f14350p, (InterfaceC5040a) this.f14348n, (InterfaceC5040a) this.f14351q, (C5155q) obj, m8587h03);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f14349o | 1);
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f14351q;
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) this.f14348n;
                AbstractC3489c.m6457f((String) this.f14350p, interfaceC5042c2, interfaceC7738q2, (C5155q) obj, m8587h04);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(this.f14349o | 1);
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f14348n;
                C7735n c7735n = (C7735n) this.f14351q;
                AbstractC3780G1.m7045y((C3172c) this.f14350p, interfaceC5040a2, c7735n, (C5155q) obj, m8587h05);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int m8587h06 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC4167m0.m7351h((String) this.f14350p, (String) this.f14351q, (C6928a) this.f14348n, (C5155q) obj, m8587h06);
                break;
            case 6:
                ((Integer) obj2).intValue();
                int m8587h07 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC4167m0.m7361r((Media) this.f14350p, (InterfaceC5040a) this.f14348n, (InterfaceC5040a) this.f14351q, (C5155q) obj, m8587h07);
                break;
            case 7:
                ((Integer) obj2).getClass();
                AbstractC4167m0.m7363t((ArrayList) this.f14350p, this.f14348n, this.f14349o, (InterfaceC5042c) this.f14351q, (C5155q) obj, AbstractC5157r.m8587h0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                int m8587h08 = AbstractC5157r.m8587h0(this.f14349o | 1);
                InterfaceC7738q interfaceC7738q3 = (InterfaceC7738q) this.f14351q;
                InterfaceC7738q interfaceC7738q4 = (InterfaceC7738q) this.f14348n;
                AbstractC4912E0.m8176m((String) this.f14350p, interfaceC7738q3, interfaceC7738q4, (C5155q) obj, m8587h08);
                break;
            case 9:
                ((Integer) obj2).getClass();
                int m8587h09 = AbstractC5157r.m8587h0(3457);
                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) this.f14348n;
                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) this.f14351q;
                AbstractC5343e2.m8828m((C5274J) this.f14350p, this.f14349o, interfaceC5040a3, interfaceC5042c3, (C5155q) obj, m8587h09);
                break;
            case 10:
                ((Integer) obj2).getClass();
                int m8587h010 = AbstractC5157r.m8587h0(this.f14349o | 1);
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) this.f14350p;
                C5816U c5816u = (C5816U) this.f14351q;
                AbstractC3656a.m6799f((InterfaceC5040a) this.f14348n, interfaceC5040a4, c5816u, (C5155q) obj, m8587h010);
                break;
            case 11:
                ((Integer) obj2).intValue();
                int m8587h011 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC5988i.m9864h((C11428g) this.f14350p, (String) this.f14351q, (InterfaceC5040a) this.f14348n, (C5155q) obj, m8587h011);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((Integer) obj2).getClass();
                int m8587h012 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC5988i.m9871o((String) this.f14351q, (String) this.f14348n, (List) this.f14350p, (C5155q) obj, m8587h012);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((Integer) obj2).getClass();
                int m8587h013 = AbstractC5157r.m8587h0(this.f14349o | 1);
                InterfaceC7738q interfaceC7738q5 = (InterfaceC7738q) this.f14351q;
                C1522f c1522f = (C1522f) this.f14348n;
                AbstractC5988i.m9859c((String) this.f14350p, interfaceC7738q5, c1522f, (C5155q) obj, m8587h013);
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((Integer) obj2).getClass();
                int m8587h014 = AbstractC5157r.m8587h0(this.f14349o | 1);
                Integer num = (Integer) this.f14351q;
                InterfaceC7738q interfaceC7738q6 = (InterfaceC7738q) this.f14348n;
                AbstractC6526I.m11457b((Media) this.f14350p, num, interfaceC7738q6, (C5155q) obj, m8587h014);
                break;
            case AbstractC12295c.f51960e /* 15 */:
                ((Integer) obj2).intValue();
                int m8587h015 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC6513v.m11408c((C7272k) this.f14350p, (InterfaceC5040a) this.f14348n, (InterfaceC5040a) this.f14351q, (C5155q) obj, m8587h015);
                break;
            case 16:
                ((Integer) obj2).getClass();
                int m8587h016 = AbstractC5157r.m8587h0(this.f14349o | 1);
                InterfaceC7738q interfaceC7738q7 = (InterfaceC7738q) this.f14351q;
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) this.f14348n;
                AbstractC6577C.m11725m((C8025Y2) this.f14350p, interfaceC7738q7, interfaceC5040a5, (C5155q) obj, m8587h016);
                break;
            case 17:
                ((Integer) obj2).intValue();
                int m8587h017 = AbstractC5157r.m8587h0(this.f14349o | 1);
                AbstractC6577C.m11713a((C9181U7) this.f14350p, (C9132P2) this.f14351q, (InterfaceC5040a) this.f14348n, (C5155q) obj, m8587h017);
                break;
            case 18:
                ((Integer) obj2).getClass();
                int m8587h018 = AbstractC5157r.m8587h0(1);
                C9132P2 c9132p2 = (C9132P2) this.f14351q;
                C9321j3 c9321j3 = (C9321j3) this.f14348n;
                int i8 = this.f14349o;
                AbstractC6577C.m11720h((EnumC9062H4) this.f14350p, c9132p2, c9321j3, i8, (C5155q) obj, m8587h018);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h019 = AbstractC5157r.m8587h0(1);
                List list = (List) this.f14348n;
                int i9 = this.f14349o;
                AbstractC9802X7.m15988a((C9181U7) this.f14351q, (List) this.f14350p, list, i9, (C5155q) obj, m8587h019);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3922n(C3172c c3172c, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f14347m = 1;
        this.f14350p = c3172c;
        this.f14348n = interfaceC5040a;
        this.f14351q = interfaceC7738q;
        this.f14349o = i9;
    }

    public /* synthetic */ C3922n(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5816U c5816u, int i8) {
        this.f14347m = 10;
        this.f14348n = interfaceC5040a;
        this.f14350p = interfaceC5040a2;
        this.f14351q = c5816u;
        this.f14349o = i8;
    }

    public /* synthetic */ C3922n(C5274J c5274j, int i8, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, int i9) {
        this.f14347m = 9;
        this.f14350p = c5274j;
        this.f14349o = i8;
        this.f14348n = interfaceC5040a;
        this.f14351q = interfaceC5042c;
    }

    public /* synthetic */ C3922n(Object obj, InterfaceC5040a interfaceC5040a, Object obj2, int i8, int i9) {
        this.f14347m = i9;
        this.f14350p = obj;
        this.f14348n = interfaceC5040a;
        this.f14351q = obj2;
        this.f14349o = i8;
    }

    public /* synthetic */ C3922n(Object obj, Object obj2, Object obj3, int i8, int i9) {
        this.f14347m = i9;
        this.f14350p = obj;
        this.f14351q = obj2;
        this.f14348n = obj3;
        this.f14349o = i8;
    }

    public /* synthetic */ C3922n(ArrayList arrayList, Map map, int i8, InterfaceC5042c interfaceC5042c, int i9) {
        this.f14347m = 7;
        this.f14350p = arrayList;
        this.f14348n = map;
        this.f14349o = i8;
        this.f14351q = interfaceC5042c;
    }

    public /* synthetic */ C3922n(List list, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i9) {
        this.f14347m = 0;
        this.f14350p = list;
        this.f14349o = i8;
        this.f14351q = interfaceC5042c;
        this.f14348n = interfaceC5040a;
    }

    public /* synthetic */ C3922n(EnumC9062H4 enumC9062H4, C9132P2 c9132p2, C9321j3 c9321j3, int i8, int i9) {
        this.f14347m = 18;
        this.f14350p = enumC9062H4;
        this.f14351q = c9132p2;
        this.f14348n = c9321j3;
        this.f14349o = i8;
    }

    public /* synthetic */ C3922n(C9181U7 c9181u7, List list, List list2, int i8, int i9) {
        this.f14347m = 19;
        this.f14351q = c9181u7;
        this.f14350p = list;
        this.f14348n = list2;
        this.f14349o = i8;
    }
}
