package p211Y4;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;

/* renamed from: Y4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5761d implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f22798m;

    /* renamed from: n */
    public final /* synthetic */ long f22799n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f22800o;

    /* renamed from: p */
    public final /* synthetic */ int f22801p;

    public /* synthetic */ C5761d(long j8, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f22798m = 0;
        this.f22799n = j8;
        this.f22800o = interfaceC7738q;
        this.f22801p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f22798m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                InterfaceC7738q interfaceC7738q = this.f22800o;
                int i8 = this.f22801p;
                AbstractC5773p.m9555c(this.f22799n, interfaceC7738q, (C5155q) obj, m8587h0, i8);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f22801p | 1);
                AbstractC9778V1.m15946h(this.f22799n, this.f22800o, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f22801p | 1);
                AbstractC9778V1.m15940b(this.f22799n, this.f22800o, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5761d(long j8, InterfaceC7738q interfaceC7738q, int i8, int i9, byte b8) {
        this.f22798m = i9;
        this.f22799n = j8;
        this.f22800o = interfaceC7738q;
        this.f22801p = i8;
    }
}
