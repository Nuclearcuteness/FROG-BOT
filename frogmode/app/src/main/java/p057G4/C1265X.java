package p057G4;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.security.SecureRandom;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p150R4.C3797K2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p193W4.C5271I;
import p195W6.AbstractC5444k;
import p219Z4.C5811O;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: G4.X */
/* loaded from: classes3.dex */
public final class C1265X extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Socket f4364q;

    /* renamed from: r */
    public int f4365r;

    /* renamed from: s */
    public int f4366s;

    /* renamed from: t */
    public /* synthetic */ Object f4367t;

    /* renamed from: u */
    public final /* synthetic */ C1266Y f4368u;

    /* renamed from: v */
    public final /* synthetic */ C3797K2 f4369v;

    /* renamed from: w */
    public final /* synthetic */ C5271I f4370w;

    /* renamed from: x */
    public final /* synthetic */ C5811O f4371x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1265X(C1266Y c1266y, C3797K2 c3797k2, C5271I c5271i, C5811O c5811o, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f4368u = c1266y;
        this.f4369v = c3797k2;
        this.f4370w = c5271i;
        this.f4371x = c5811o;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1265X) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5271I c5271i = this.f4370w;
        C5811O c5811o = this.f4371x;
        C1265X c1265x = new C1265X(this.f4368u, this.f4369v, c5271i, c5811o, interfaceC2717d);
        c1265x.f4367t = obj;
        return c1265x;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(32:(1:40)|41|(1:43)|44|45|(2:112|113)|47|48|49|(1:50)|51|52|(1:53)|54|(1:55)|56|57|58|(1:59)|60|61|62|63|64|65|66|(1:67)|68|69|70|71|72) */
    /* JADX WARN: Can't wrap try/catch for region: R(32:40|41|(1:43)|44|45|(2:112|113)|47|48|49|(1:50)|51|52|(1:53)|54|(1:55)|56|57|58|(1:59)|60|61|62|63|64|65|66|(1:67)|68|69|70|71|72) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0092, code lost:
    
        if (r0 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x015e, code lost:
    
        r19 = r4;
        r13 = r8;
        r11 = r9;
        r17 = 1;
        r21 = r5;
        r20 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x016b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x016c, code lost:
    
        r11 = r9;
        r13 = r8;
        r17 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c5, code lost:
    
        r20 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0176, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0177, code lost:
    
        r20 = r6;
        r13 = r8;
        r11 = r9;
        r17 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0250 A[Catch: all -> 0x01ed, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x01ed, blocks: (B:21:0x01c5, B:24:0x01f0, B:27:0x0219, B:74:0x0121, B:29:0x0250), top: B:20:0x01c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x023f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004b  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x009f -> B:20:0x01c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x013b -> B:20:0x01c5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0177 -> B:20:0x01c5). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Throwable th;
        Socket socket;
        InterfaceC7631D interfaceC7631D;
        int i8;
        Socket socket2;
        Throwable th2;
        Object m7903z;
        String str;
        String str2;
        char c6;
        char c8;
        InterfaceC7631D interfaceC7631D2;
        int i9;
        String hostAddress;
        C1253K c1253k;
        InputStream inputStream;
        OutputStream outputStream;
        String str3;
        C1262U m2667b;
        byte[] bArr;
        String str4;
        C3797K2 c3797k2;
        C5271I c5271i;
        C5811O c5811o;
        Socket socket3;
        String message;
        String message2;
        C1265X c1265x = this;
        ?? r13 = 1;
        C1266Y c1266y = c1265x.f4368u;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = c1265x.f4366s;
        C0900B c0900b = C0900B.f3255a;
        int i11 = 8;
        String str5 = "pairing";
        String str6 = "attempt";
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = c1265x.f4365r;
                socket3 = c1265x.f4364q;
                InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) c1265x.f4367t;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (CancellationException e3) {
                    throw e3;
                } catch (Exception e8) {
                    e = e8;
                    str = "pairing";
                    str2 = "attempt";
                    socket2 = socket3;
                    c6 = 1;
                    c8 = 0;
                    i8 = i12;
                    interfaceC7631D = interfaceC7631D3;
                    try {
                        C3057n0 c3057n0 = C3057n0.f11008a;
                        C0911j c0911j = new C0911j(str2, new Integer(i8));
                        C0911j c0911j2 = new C0911j("errorType", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        C0911j c0911j3 = new C0911j("message", message);
                        C0911j[] c0911jArr = new C0911j[3];
                        c0911jArr[c8] = c0911j;
                        c0911jArr[c6] = c0911j2;
                        c0911jArr[2] = c0911j3;
                        C3057n0.m5402f(c3057n0, str, "pairing.attempt_failed", AbstractC1125G.m2226e0(c0911jArr), 8);
                        C9528m0 c9528m0 = AbstractC1258P.f4355a;
                        String simpleName = e.getClass().getSimpleName();
                        message2 = e.getMessage();
                        if (message2 == null) {
                        }
                        AbstractC1258P.m2672a("Attempt " + i8 + " failed: " + simpleName + ": " + message2);
                        if (i8 < 3) {
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        th = th2;
                        socket = socket2;
                        try {
                            socket.close();
                            throw th;
                        } catch (Throwable th4) {
                            AbstractC4759u.m7903z(th4);
                            throw th;
                        }
                    }
                }
                try {
                    socket3.close();
                } catch (Throwable th5) {
                    AbstractC4759u.m7903z(th5);
                }
                return c0900b;
            }
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) c1265x.f4367t;
            i8 = 0;
            if (i8 < 3) {
                AbstractC7635F.m13232m(interfaceC7631D.mo3532l());
                try {
                    m7903z = c1266y.f4374o.accept();
                } catch (Throwable th6) {
                    m7903z = AbstractC4759u.m7903z(th6);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    AbstractC7635F.m13232m(interfaceC7631D.mo3532l());
                    throw m1988a;
                }
                Socket socket4 = (Socket) m7903z;
                i8 += r13;
                try {
                    try {
                    } catch (Exception e9) {
                        e = e9;
                        str = str5;
                        str2 = str6;
                    }
                    socket4.setSoTimeout(120000);
                    socket4.setTcpNoDelay(r13);
                    try {
                    } catch (Exception e10) {
                        e = e10;
                        str = str5;
                        str2 = str6;
                        interfaceC7631D2 = interfaceC7631D;
                        i9 = i8;
                        socket2 = socket4;
                    }
                    C3057n0.m5402f(C3057n0.f11008a, str5, "pairing.accepted", AbstractC1125G.m2225d0(new C0911j(str6, new Integer(i8))), i11);
                    C9528m0 c9528m02 = AbstractC1258P.f4355a;
                    InetAddress inetAddress = socket4.getInetAddress();
                    if (inetAddress != null) {
                        try {
                        } catch (CancellationException e11) {
                            throw e11;
                        } catch (Exception e12) {
                            e = e12;
                            str = str5;
                            str2 = str6;
                            socket2 = socket4;
                            c6 = 1;
                            c8 = 0;
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            C0911j c0911j4 = new C0911j(str2, new Integer(i8));
                            C0911j c0911j22 = new C0911j("errorType", e.getClass().getSimpleName());
                            message = e.getMessage();
                            if (message == null) {
                            }
                            C0911j c0911j32 = new C0911j("message", message);
                            C0911j[] c0911jArr2 = new C0911j[3];
                            c0911jArr2[c8] = c0911j4;
                            c0911jArr2[c6] = c0911j22;
                            c0911jArr2[2] = c0911j32;
                            C3057n0.m5402f(c3057n02, str, "pairing.attempt_failed", AbstractC1125G.m2226e0(c0911jArr2), 8);
                            C9528m0 c9528m03 = AbstractC1258P.f4355a;
                            String simpleName2 = e.getClass().getSimpleName();
                            message2 = e.getMessage();
                            if (message2 == null) {
                            }
                            AbstractC1258P.m2672a("Attempt " + i8 + " failed: " + simpleName2 + ": " + message2);
                            if (i8 < 3) {
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            socket = socket4;
                            socket.close();
                            throw th;
                        }
                        hostAddress = inetAddress.getHostAddress();
                    }
                    hostAddress = "?";
                    AbstractC1258P.m2672a("Connection " + i8 + "/3 from " + hostAddress);
                    c1253k = C1253K.f4351a;
                    inputStream = socket4.getInputStream();
                    AbstractC5444k.m9027g(inputStream, "getInputStream(...)");
                    String str7 = str5;
                    try {
                    } catch (Exception e13) {
                        e = e13;
                        str2 = str6;
                        socket2 = socket4;
                        str = str7;
                    }
                    outputStream = socket4.getOutputStream();
                    AbstractC5444k.m9027g(outputStream, "getOutputStream(...)");
                    String str8 = str6;
                    try {
                    } catch (Exception e14) {
                        e = e14;
                        interfaceC7631D2 = interfaceC7631D;
                        i9 = i8;
                        socket2 = socket4;
                        str = str7;
                        str2 = str8;
                        c6 = 1;
                        c8 = 0;
                        interfaceC7631D = interfaceC7631D2;
                        i8 = i9;
                        C3057n0 c3057n022 = C3057n0.f11008a;
                        C0911j c0911j42 = new C0911j(str2, new Integer(i8));
                        C0911j c0911j222 = new C0911j("errorType", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        C0911j c0911j322 = new C0911j("message", message);
                        C0911j[] c0911jArr22 = new C0911j[3];
                        c0911jArr22[c8] = c0911j42;
                        c0911jArr22[c6] = c0911j222;
                        c0911jArr22[2] = c0911j322;
                        C3057n0.m5402f(c3057n022, str, "pairing.attempt_failed", AbstractC1125G.m2226e0(c0911jArr22), 8);
                        C9528m0 c9528m032 = AbstractC1258P.f4355a;
                        String simpleName22 = e.getClass().getSimpleName();
                        message2 = e.getMessage();
                        if (message2 == null) {
                        }
                        AbstractC1258P.m2672a("Attempt " + i8 + " failed: " + simpleName22 + ": " + message2);
                        if (i8 < 3) {
                        }
                    }
                    str3 = c1266y.f4372m;
                    try {
                    } catch (Exception e15) {
                        e = e15;
                        socket2 = socket4;
                        str = str7;
                        str2 = str8;
                        c6 = 1;
                        c8 = 0;
                        C3057n0 c3057n0222 = C3057n0.f11008a;
                        C0911j c0911j422 = new C0911j(str2, new Integer(i8));
                        C0911j c0911j2222 = new C0911j("errorType", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                            message = "none";
                        }
                        C0911j c0911j3222 = new C0911j("message", message);
                        C0911j[] c0911jArr222 = new C0911j[3];
                        c0911jArr222[c8] = c0911j422;
                        c0911jArr222[c6] = c0911j2222;
                        c0911jArr222[2] = c0911j3222;
                        C3057n0.m5402f(c3057n0222, str, "pairing.attempt_failed", AbstractC1125G.m2226e0(c0911jArr222), 8);
                        C9528m0 c9528m0322 = AbstractC1258P.f4355a;
                        String simpleName222 = e.getClass().getSimpleName();
                        message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = "no detail";
                        }
                        AbstractC1258P.m2672a("Attempt " + i8 + " failed: " + simpleName222 + ": " + message2);
                        if (i8 < 3) {
                            throw e;
                        }
                        try {
                            socket2.close();
                        } catch (Throwable th8) {
                            AbstractC4759u.m7903z(th8);
                        }
                        c1265x = this;
                        str6 = str2;
                        str5 = str;
                        i11 = 8;
                        r13 = 1;
                        if (i8 < 3) {
                        }
                        return c0900b;
                    }
                    m2667b = C1256N.m2667b();
                    c8 = 0;
                    try {
                    } catch (Exception e16) {
                        e = e16;
                        interfaceC7631D2 = interfaceC7631D;
                        i9 = i8;
                        socket2 = socket4;
                        str = str7;
                        str2 = str8;
                        c6 = 1;
                    }
                    bArr = new byte[16];
                    new SecureRandom().nextBytes(bArr);
                    str4 = (String) c1266y.f4373n.mo15a();
                    c3797k2 = c1265x.f4369v;
                    c5271i = c1265x.f4370w;
                    try {
                    } catch (Exception e17) {
                        e = e17;
                        str = str7;
                        str2 = str8;
                        c6 = 1;
                        socket2 = socket4;
                        C3057n0 c3057n02222 = C3057n0.f11008a;
                        C0911j c0911j4222 = new C0911j(str2, new Integer(i8));
                        C0911j c0911j22222 = new C0911j("errorType", e.getClass().getSimpleName());
                        message = e.getMessage();
                        if (message == null) {
                        }
                        C0911j c0911j32222 = new C0911j("message", message);
                        C0911j[] c0911jArr2222 = new C0911j[3];
                        c0911jArr2222[c8] = c0911j4222;
                        c0911jArr2222[c6] = c0911j22222;
                        c0911jArr2222[2] = c0911j32222;
                        C3057n0.m5402f(c3057n02222, str, "pairing.attempt_failed", AbstractC1125G.m2226e0(c0911jArr2222), 8);
                        C9528m0 c9528m03222 = AbstractC1258P.f4355a;
                        String simpleName2222 = e.getClass().getSimpleName();
                        message2 = e.getMessage();
                        if (message2 == null) {
                        }
                        AbstractC1258P.m2672a("Attempt " + i8 + " failed: " + simpleName2222 + ": " + message2);
                        if (i8 < 3) {
                        }
                    }
                    c5811o = c1265x.f4371x;
                    c1265x.f4367t = interfaceC7631D;
                    c1265x.f4364q = socket4;
                    c1265x.f4365r = i8;
                    c1265x.f4366s = r13;
                    i9 = i8;
                    str2 = str8;
                    str = str7;
                    socket2 = socket4;
                    interfaceC7631D2 = interfaceC7631D;
                    c6 = 1;
                } catch (CancellationException e18) {
                    e = e18;
                    socket2 = socket4;
                } catch (Throwable th9) {
                    th2 = th9;
                    socket2 = socket4;
                    th = th2;
                    socket = socket2;
                    socket.close();
                    throw th;
                }
                try {
                } catch (CancellationException e19) {
                    e = e19;
                    throw e;
                } catch (Exception e20) {
                    e = e20;
                    interfaceC7631D = interfaceC7631D2;
                    i8 = i9;
                    C3057n0 c3057n022222 = C3057n0.f11008a;
                    C0911j c0911j42222 = new C0911j(str2, new Integer(i8));
                    C0911j c0911j222222 = new C0911j("errorType", e.getClass().getSimpleName());
                    message = e.getMessage();
                    if (message == null) {
                    }
                    C0911j c0911j322222 = new C0911j("message", message);
                    C0911j[] c0911jArr22222 = new C0911j[3];
                    c0911jArr22222[c8] = c0911j42222;
                    c0911jArr22222[c6] = c0911j222222;
                    c0911jArr22222[2] = c0911j322222;
                    C3057n0.m5402f(c3057n022222, str, "pairing.attempt_failed", AbstractC1125G.m2226e0(c0911jArr22222), 8);
                    C9528m0 c9528m032222 = AbstractC1258P.f4355a;
                    String simpleName22222 = e.getClass().getSimpleName();
                    message2 = e.getMessage();
                    if (message2 == null) {
                    }
                    AbstractC1258P.m2672a("Attempt " + i8 + " failed: " + simpleName22222 + ": " + message2);
                    if (i8 < 3) {
                    }
                }
                if (c1253k.m2665b(inputStream, outputStream, str3, m2667b, bArr, str4, c3797k2, c5271i, c5811o, c1265x) == enumC2975a) {
                    return enumC2975a;
                }
                socket3 = socket2;
                socket3.close();
            }
            return c0900b;
        } catch (Throwable th10) {
            th = th10;
        }
    }
}
