package p415w;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3219g;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p241b7.C6429a;

/* renamed from: w.y0 */
/* loaded from: classes3.dex */
public final class C11705y0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ float f49538n;

    /* renamed from: o */
    public final /* synthetic */ C6429a f49539o;

    /* renamed from: p */
    public final /* synthetic */ int f49540p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11705y0(float f8, C6429a c6429a, int i8) {
        super(1);
        this.f49538n = f8;
        this.f49539o = c6429a;
        this.f49540p = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Float valueOf = Float.valueOf(this.f49538n);
        C6429a c6429a = this.f49539o;
        AbstractC3234v.m5638i((C3223k) obj, new C3219g(((Number) AbstractC3487a.m6304H(valueOf, c6429a)).floatValue(), c6429a, this.f49540p));
        return C0900B.f3255a;
    }
}
