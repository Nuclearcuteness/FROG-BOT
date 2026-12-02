package p257d5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;

/* renamed from: d5.y */
/* loaded from: classes3.dex */
public final class C6887y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f27663q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f27664r;

    /* renamed from: s */
    public final /* synthetic */ LocalDate f27665s;

    /* renamed from: t */
    public final /* synthetic */ LocalDate f27666t;

    /* renamed from: u */
    public final /* synthetic */ LocalDate f27667u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6887y(boolean z8, InterfaceC5042c interfaceC5042c, LocalDate localDate, LocalDate localDate2, LocalDate localDate3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27663q = z8;
        this.f27664r = interfaceC5042c;
        this.f27665s = localDate;
        this.f27666t = localDate2;
        this.f27667u = localDate3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C6887y c6887y = (C6887y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c6887y.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6887y(this.f27663q, this.f27664r, this.f27665s, this.f27666t, this.f27667u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (!this.f27663q) {
            this.f27664r.mo350c(AbstractC3487a.m6305I(this.f27665s, this.f27666t, this.f27667u));
        }
        return C0900B.f3255a;
    }
}
