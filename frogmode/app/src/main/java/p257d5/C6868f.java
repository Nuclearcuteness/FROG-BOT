package p257d5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p304j$.time.LocalDate;

/* renamed from: d5.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6868f implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f27498m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f27499n;

    /* renamed from: o */
    public final /* synthetic */ LocalDate f27500o;

    public /* synthetic */ C6868f(InterfaceC5042c interfaceC5042c, LocalDate localDate, int i8) {
        this.f27498m = i8;
        this.f27499n = interfaceC5042c;
        this.f27500o = localDate;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27498m) {
            case 0:
                this.f27499n.mo350c(this.f27500o);
                break;
            case 1:
                LocalDate minusDays = this.f27500o.minusDays(1L);
                AbstractC5444k.m9027g(minusDays, "minusDays(...)");
                this.f27499n.mo350c(minusDays);
                break;
            case 2:
                this.f27499n.mo350c(this.f27500o);
                break;
            case 3:
                LocalDate plusDays = this.f27500o.plusDays(1L);
                AbstractC5444k.m9027g(plusDays, "plusDays(...)");
                this.f27499n.mo350c(plusDays);
                break;
            default:
                LocalDate localDate = this.f27500o;
                AbstractC5444k.m9025e(localDate);
                this.f27499n.mo350c(localDate);
                break;
        }
        return C0900B.f3255a;
    }
}
