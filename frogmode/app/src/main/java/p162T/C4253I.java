package p162T;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;

/* renamed from: T.I */
/* loaded from: classes.dex */
public final class C4253I extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C4253I f16008o = new C4253I(1, 0);

    /* renamed from: p */
    public static final C4253I f16009p = new C4253I(1, 1);

    /* renamed from: n */
    public final /* synthetic */ int f16010n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4253I(int i8, int i9) {
        super(i8);
        this.f16010n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f16010n) {
            case 0:
                AbstractC3234v.m5639j((C3223k) obj, 0);
                break;
            default:
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                C3235w c3235w = C3231s.f11667l;
                InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[5];
                c3235w.m5642a((C3223k) obj, Boolean.TRUE);
                break;
        }
        return c0900b;
    }
}
