package p057G4;

import android.net.nsd.NsdServiceInfo;
import android.os.Build;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;

/* renamed from: G4.D */
/* loaded from: classes3.dex */
public final class C1246D extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f4307q;

    /* renamed from: r */
    public C1248F f4308r;

    /* renamed from: s */
    public NsdServiceInfo f4309s;

    /* renamed from: t */
    public String f4310t;

    /* renamed from: u */
    public int f4311u;

    /* renamed from: v */
    public final /* synthetic */ C1248F f4312v;

    /* renamed from: w */
    public final /* synthetic */ String f4313w;

    /* renamed from: x */
    public final /* synthetic */ NsdServiceInfo f4314x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1246D(C1248F c1248f, String str, NsdServiceInfo nsdServiceInfo, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f4312v = c1248f;
        this.f4313w = str;
        this.f4314x = nsdServiceInfo;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1246D) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1246D(this.f4312v, this.f4313w, this.f4314x, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Type inference failed for: r8v1, types: [q7.a] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        NsdServiceInfo nsdServiceInfo;
        C1248F c1248f;
        String str;
        InterfaceC10723a interfaceC10723a;
        Throwable th;
        NsdServiceInfo nsdServiceInfo2;
        String hostAddress;
        List hostAddresses;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f4311u;
        C1248F c1248f2 = this.f4312v;
        String str2 = this.f4313w;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c10725c = c1248f2.f4321f;
                this.f4307q = c10725c;
                this.f4308r = c1248f2;
                NsdServiceInfo nsdServiceInfo3 = this.f4314x;
                this.f4309s = nsdServiceInfo3;
                this.f4310t = str2;
                this.f4311u = 1;
                if (c10725c.m17199d(this) != enumC2975a) {
                    nsdServiceInfo = nsdServiceInfo3;
                    c1248f = c1248f2;
                    str = str2;
                }
                return enumC2975a;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC10723a = this.f4307q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    nsdServiceInfo2 = (NsdServiceInfo) obj;
                    ((C10725c) interfaceC10723a).m17201f(null);
                    C0900B c0900b = C0900B.f3255a;
                    if (nsdServiceInfo2 != null) {
                        return c0900b;
                    }
                    if (Build.VERSION.SDK_INT >= 34) {
                        hostAddresses = nsdServiceInfo2.getHostAddresses();
                        AbstractC5444k.m9027g(hostAddresses, "getHostAddresses(...)");
                        InetAddress inetAddress = (InetAddress) AbstractC1147p.m2301M0(hostAddresses);
                        if (inetAddress != null) {
                            hostAddress = inetAddress.getHostAddress();
                        }
                        hostAddress = null;
                    } else {
                        InetAddress host = nsdServiceInfo2.getHost();
                        if (host != null) {
                            hostAddress = host.getHostAddress();
                        }
                        hostAddress = null;
                    }
                    if (hostAddress == null || AbstractC7049p.m12354c1(hostAddress)) {
                        C9528m0 c9528m0 = AbstractC1258P.f4355a;
                        AbstractC1258P.m2672a("\"" + str2 + "\" resolved but carried no address");
                        return c0900b;
                    }
                    C9528m0 c9528m02 = AbstractC1258P.f4355a;
                    int port = nsdServiceInfo2.getPort();
                    StringBuilder m519t = AbstractC0203L.m519t("\"", str2, "\" resolved to ", hostAddress, ":");
                    m519t.append(port);
                    AbstractC1258P.m2672a(m519t.toString());
                    if (AbstractC7049p.m12354c1(str2)) {
                        str2 = hostAddress;
                    }
                    C1285n c1285n = new C1285n(str2, nsdServiceInfo2.getPort(), hostAddress);
                    C9528m0 c9528m03 = c1248f2.f4319d;
                    Iterable iterable = (Iterable) c9528m03.getValue();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : iterable) {
                        if (!AbstractC5444k.m9023c(((C1285n) obj2).f4404a, c1285n.f4404a)) {
                            arrayList.add(obj2);
                        }
                    }
                    List m2324j1 = AbstractC1147p.m2324j1(AbstractC1147p.m2318d1(arrayList, c1285n), new C1245C());
                    c9528m03.getClass();
                    c9528m03.m15773k(null, m2324j1);
                    return c0900b;
                } catch (Throwable th2) {
                    th = th2;
                    ((C10725c) interfaceC10723a).m17201f(null);
                    throw th;
                }
            }
            str = this.f4310t;
            nsdServiceInfo = this.f4309s;
            c1248f = this.f4308r;
            ?? r8 = this.f4307q;
            AbstractC4759u.m7881Y(obj);
            c10725c = r8;
            this.f4307q = c10725c;
            this.f4308r = null;
            this.f4309s = null;
            this.f4310t = null;
            this.f4311u = 2;
            Object m2659a = C1248F.m2659a(c1248f, nsdServiceInfo, str, this);
            if (m2659a != enumC2975a) {
                interfaceC10723a = c10725c;
                obj = m2659a;
                nsdServiceInfo2 = (NsdServiceInfo) obj;
                ((C10725c) interfaceC10723a).m17201f(null);
                C0900B c0900b2 = C0900B.f3255a;
                if (nsdServiceInfo2 != null) {
                }
            }
            return enumC2975a;
        } catch (Throwable th3) {
            interfaceC10723a = c10725c;
            th = th3;
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
