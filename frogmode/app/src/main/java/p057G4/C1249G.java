package p057G4;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.C3172c;
import p129P.AbstractC3488b;
import p150R4.C3859a1;
import p174U3.AbstractC4759u;
import p176U5.AbstractC4802a;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5044e;
import p193W4.C5271I;
import p195W6.AbstractC5444k;
import p219Z4.C5837u;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: G4.G */
/* loaded from: classes3.dex */
public final class C1249G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Socket f4324q;

    /* renamed from: r */
    public int f4325r;

    /* renamed from: s */
    public final /* synthetic */ String f4326s;

    /* renamed from: t */
    public final /* synthetic */ int f4327t;

    /* renamed from: u */
    public final /* synthetic */ String f4328u;

    /* renamed from: v */
    public final /* synthetic */ C3859a1 f4329v;

    /* renamed from: w */
    public final /* synthetic */ C5271I f4330w;

    /* renamed from: x */
    public final /* synthetic */ C5837u f4331x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1249G(String str, int i8, String str2, C3859a1 c3859a1, C5271I c5271i, C5837u c5837u, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f4326s = str;
        this.f4327t = i8;
        this.f4328u = str2;
        this.f4329v = c3859a1;
        this.f4330w = c5271i;
        this.f4331x = c5837u;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1249G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5271I c5271i = this.f4330w;
        C5837u c5837u = this.f4331x;
        return new C1249G(this.f4326s, this.f4327t, this.f4328u, this.f4329v, c5271i, c5837u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Socket socket;
        Socket socket2;
        Throwable th;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f4325r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C9528m0 c9528m0 = AbstractC1258P.f4355a;
            StringBuilder sb = new StringBuilder("Connecting to ");
            String str = this.f4326s;
            sb.append(str);
            sb.append(":");
            int i9 = this.f4327t;
            sb.append(i9);
            AbstractC1258P.m2672a(sb.toString());
            socket = new Socket();
            String str2 = this.f4328u;
            C3859a1 c3859a1 = this.f4329v;
            C5271I c5271i = this.f4330w;
            C5837u c5837u = this.f4331x;
            try {
                try {
                    socket.connect(new InetSocketAddress(str, i9), 8000);
                    AbstractC1258P.m2672a("Connected, local port " + socket.getLocalPort());
                    socket.setSoTimeout(120000);
                    socket.setTcpNoDelay(true);
                    C1253K c1253k = C1253K.f4351a;
                    InputStream inputStream = socket.getInputStream();
                    AbstractC5444k.m9027g(inputStream, "getInputStream(...)");
                    OutputStream outputStream = socket.getOutputStream();
                    AbstractC5444k.m9027g(outputStream, "getOutputStream(...)");
                    C1262U m2667b = C1256N.m2667b();
                    byte[] bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    this.f4324q = socket;
                    this.f4325r = 1;
                    if (c1253k.m2664a(inputStream, outputStream, str2, m2667b, bArr, c3859a1, c5271i, c5837u, this) == enumC2975a) {
                        return enumC2975a;
                    }
                    socket2 = socket;
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    throw th;
                }
            } catch (Exception e3) {
                Integer num = new Integer(i9);
                List m7953x = AbstractC4802a.m7953x();
                ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m7953x, 10));
                Iterator it = m7953x.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((C0911j) it.next()).f3269n);
                }
                C3172c c3172c = AbstractC4881d.m8109o(e3, str, num, arrayList).f4357a;
                C9528m0 c9528m02 = AbstractC1258P.f4355a;
                AbstractC1258P.m2672a("COULD NOT CONNECT: " + c3172c.m5556e(null));
                String str3 = c3172c.f11451c;
                if (str3 == null) {
                    str3 = "";
                }
                AbstractC1258P.m2672a(str3);
                throw e3;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            socket2 = this.f4324q;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (Throwable th3) {
                th = th3;
                socket = socket2;
                th = th;
                try {
                    throw th;
                } catch (Throwable th4) {
                    AbstractC3488b.m6408s(socket, th);
                    throw th4;
                }
            }
        }
        AbstractC3488b.m6408s(socket2, null);
        return C0900B.f3255a;
    }
}
