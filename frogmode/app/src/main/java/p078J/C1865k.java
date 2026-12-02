package p078J;

import p041E6.C0900B;
import p137Q0.C3617M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.InterfaceC7738q;

/* renamed from: J.k */
/* loaded from: classes3.dex */
public final class C1865k extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ String f6689n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f6690o;

    /* renamed from: p */
    public final /* synthetic */ C3617M f6691p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f6692q;

    /* renamed from: r */
    public final /* synthetic */ int f6693r;

    /* renamed from: s */
    public final /* synthetic */ boolean f6694s;

    /* renamed from: t */
    public final /* synthetic */ int f6695t;

    /* renamed from: u */
    public final /* synthetic */ int f6696u;

    /* renamed from: v */
    public final /* synthetic */ int f6697v;

    /* renamed from: w */
    public final /* synthetic */ int f6698w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1865k(String str, InterfaceC7738q interfaceC7738q, C3617M c3617m, InterfaceC5042c interfaceC5042c, int i8, boolean z8, int i9, int i10, int i11, int i12) {
        super(2);
        this.f6689n = str;
        this.f6690o = interfaceC7738q;
        this.f6691p = c3617m;
        this.f6692q = interfaceC5042c;
        this.f6693r = i8;
        this.f6694s = z8;
        this.f6695t = i9;
        this.f6696u = i10;
        this.f6697v = i11;
        this.f6698w = i12;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int m8587h0 = AbstractC5157r.m8587h0(this.f6697v | 1);
        int i8 = this.f6695t;
        AbstractC4759u.m7887e(this.f6689n, this.f6690o, this.f6691p, this.f6692q, this.f6693r, this.f6694s, i8, this.f6696u, (C5155q) obj, m8587h0, this.f6698w);
        return C0900B.f3255a;
    }
}
