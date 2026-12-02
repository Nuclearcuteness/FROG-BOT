package p008B;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.EnumC6458m;
import p295i0.InterfaceC7725d;

/* renamed from: B.t */
/* loaded from: classes.dex */
public final class C0256t extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ AbstractC1007U f852n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC0996I f853o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0999L f854p;

    /* renamed from: q */
    public final /* synthetic */ int f855q;

    /* renamed from: r */
    public final /* synthetic */ int f856r;

    /* renamed from: s */
    public final /* synthetic */ C0260v f857s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0256t(AbstractC1007U abstractC1007U, InterfaceC0996I interfaceC0996I, InterfaceC0999L interfaceC0999L, int i8, int i9, C0260v c0260v) {
        super(1);
        this.f852n = abstractC1007U;
        this.f853o = interfaceC0996I;
        this.f854p = interfaceC0999L;
        this.f855q = i8;
        this.f856r = i9;
        this.f857s = c0260v;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        EnumC6458m layoutDirection = this.f854p.getLayoutDirection();
        InterfaceC7725d interfaceC7725d = this.f857s.f867a;
        AbstractC0254s.m584b((AbstractC1006T) obj, this.f852n, this.f853o, layoutDirection, this.f855q, this.f856r, interfaceC7725d);
        return C0900B.f3255a;
    }
}
