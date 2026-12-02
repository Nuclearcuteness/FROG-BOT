package p150R4;

import java.util.Map;
import p008B.C0183B;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5988i;
import p228a5.C5971a;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC7972S3;
import p300i5.AbstractC7998V2;
import p329l5.AbstractC9778V1;

/* renamed from: R4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3872d implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14105m;

    /* renamed from: n */
    public final /* synthetic */ int f14106n;

    /* renamed from: o */
    public final /* synthetic */ Object f14107o;

    public /* synthetic */ C3872d(int i8, int i9, int i10, InterfaceC7738q interfaceC7738q) {
        this.f14105m = i10;
        this.f14106n = i8;
        this.f14107o = interfaceC7738q;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.List] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        Integer num = (Integer) obj2;
        switch (this.f14105m) {
            case 0:
                num.getClass();
                AbstractC3902j.m7093e(this.f14106n, (C7735n) this.f14107o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 1:
                num.getClass();
                AbstractC5988i.m9870n((C5971a) this.f14107o, c5155q, AbstractC5157r.m8587h0(this.f14106n | 1));
                break;
            case 2:
                num.getClass();
                AbstractC5988i.m9874r((Map) this.f14107o, this.f14106n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 3:
                num.getClass();
                AbstractC7998V2.m13690l((C6928a) this.f14107o, c5155q, AbstractC5157r.m8587h0(this.f14106n | 1));
                break;
            case 4:
                num.getClass();
                AbstractC7937O3.m13563m(this.f14107o, c5155q, AbstractC5157r.m8587h0(this.f14106n | 1));
                break;
            case 5:
                num.intValue();
                AbstractC7972S3.m13589d((C0183B) this.f14107o, c5155q, AbstractC5157r.m8587h0(this.f14106n | 1));
                break;
            default:
                num.getClass();
                AbstractC9778V1.m15950l(this.f14106n, AbstractC5157r.m8587h0(7), c5155q, (InterfaceC7738q) this.f14107o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3872d(int i8, int i9, Map map) {
        this.f14105m = 2;
        this.f14107o = map;
        this.f14106n = i8;
    }

    public /* synthetic */ C3872d(Object obj, int i8, int i9) {
        this.f14105m = i9;
        this.f14107o = obj;
        this.f14106n = i8;
    }
}
