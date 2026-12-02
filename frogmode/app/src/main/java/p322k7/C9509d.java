package p322k7;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p041E6.C0900B;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;
import p313j7.EnumC8943a;
import p313j7.InterfaceC8960r;
import p313j7.InterfaceC8962t;
import p331l7.AbstractC10075g;
import p331l7.C10065D;

/* renamed from: k7.d */
/* loaded from: classes.dex */
public final class C9509d extends AbstractC10075g {

    /* renamed from: r */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f40104r = AtomicIntegerFieldUpdater.newUpdater(C9509d.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* renamed from: p */
    public final C8947e f40105p;

    /* renamed from: q */
    public final boolean f40106q;

    public /* synthetic */ C9509d(C8947e c8947e, boolean z8) {
        this(c8947e, z8, C2724k.f9706m, -3, EnumC8943a.f37468m);
    }

    @Override // p331l7.AbstractC10075g, p322k7.InterfaceC9517h
    /* renamed from: b */
    public final Object mo5838b(InterfaceC9519i interfaceC9519i, InterfaceC2717d interfaceC2717d) {
        C0900B c0900b = C0900B.f3255a;
        if (this.f43206n == -3) {
            boolean z8 = this.f40106q;
            if (z8 && f40104r.getAndSet(this, 1) != 0) {
                throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
            }
            Object m15755i = AbstractC9502Z.m15755i(interfaceC9519i, this.f40105p, z8, interfaceC2717d);
            if (m15755i == EnumC2975a.f10724m) {
                return m15755i;
            }
        } else {
            Object mo5838b = super.mo5838b(interfaceC9519i, interfaceC2717d);
            if (mo5838b == EnumC2975a.f10724m) {
                return mo5838b;
            }
        }
        return c0900b;
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: c */
    public final String mo15767c() {
        return "channel=" + this.f40105p;
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: d */
    public final Object mo15765d(InterfaceC8960r interfaceC8960r, InterfaceC2717d interfaceC2717d) {
        Object m15755i = AbstractC9502Z.m15755i(new C10065D(interfaceC8960r), this.f40105p, this.f40106q, interfaceC2717d);
        return m15755i == EnumC2975a.f10724m ? m15755i : C0900B.f3255a;
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: e */
    public final AbstractC10075g mo15766e(InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        return new C9509d(this.f40105p, this.f40106q, interfaceC2723j, i8, enumC8943a);
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: f */
    public final InterfaceC9517h mo15768f() {
        return new C9509d(this.f40105p, this.f40106q);
    }

    @Override // p331l7.AbstractC10075g
    /* renamed from: g */
    public final InterfaceC8962t mo15769g(InterfaceC7631D interfaceC7631D) {
        if (!this.f40106q || f40104r.getAndSet(this, 1) == 0) {
            return this.f43206n == -3 ? this.f40105p : super.mo15769g(interfaceC7631D);
        }
        throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
    }

    public C9509d(C8947e c8947e, boolean z8, InterfaceC2723j interfaceC2723j, int i8, EnumC8943a enumC8943a) {
        super(interfaceC2723j, i8, enumC8943a);
        this.f40105p = c8947e;
        this.f40106q = z8;
        this.consumed$volatile = 0;
    }
}
