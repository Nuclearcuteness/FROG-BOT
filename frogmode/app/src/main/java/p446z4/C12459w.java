package p446z4;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p091K4.C2254S9;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: z4.w */
/* loaded from: classes3.dex */
public final class C12459w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Exception f52490q;

    /* renamed from: r */
    public int f52491r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f52492s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12459w(InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52492s = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12459w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12459w(this.f52492s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Exception exc;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52491r;
        InterfaceC5040a interfaceC5040a = this.f52492s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            try {
                return interfaceC5040a.mo15a();
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                C2254S9 c2254s9 = C12460x.f52497e;
                if (c2254s9 == null) {
                    AbstractC5444k.m9032l("client");
                    throw null;
                }
                if (c2254s9.m4408b()) {
                    throw e3;
                }
                C12460x c12460x = C12460x.f52493a;
                this.f52490q = e3;
                this.f52491r = 1;
                Object m19696a = c12460x.m19696a(this);
                if (m19696a == enumC2975a) {
                    return enumC2975a;
                }
                exc = e3;
                obj = m19696a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            exc = this.f52490q;
            AbstractC4759u.m7881Y(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return interfaceC5040a.mo15a();
        }
        throw exc;
    }
}
