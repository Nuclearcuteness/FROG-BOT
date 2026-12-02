package p066H4;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;

/* renamed from: H4.m */
/* loaded from: classes3.dex */
public final class C1460m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Socket f5095q;

    /* renamed from: r */
    public int f5096r;

    /* renamed from: s */
    public final /* synthetic */ Socket f5097s;

    /* renamed from: t */
    public final /* synthetic */ C1466s f5098t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1460m(C1466s c1466s, InterfaceC2717d interfaceC2717d, Socket socket) {
        super(2, interfaceC2717d);
        this.f5097s = socket;
        this.f5098t = c1466s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1460m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1460m(this.f5098t, interfaceC2717d, this.f5097s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Socket socket;
        Socket socket2;
        C0911j c0911j;
        int i8 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f5096r;
        try {
            if (i9 == 0) {
                AbstractC4759u.m7881Y(obj);
                socket = this.f5097s;
                C1466s c1466s = this.f5098t;
                try {
                    socket.setSoTimeout(30000);
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(socket.getInputStream());
                    OutputStream outputStream = socket.getOutputStream();
                    String m3154c = C1466s.m3154c(c1466s, bufferedInputStream);
                    String str = c1466s.f5115p;
                    if (m3154c != null) {
                        int i10 = 6;
                        List m12369r1 = AbstractC7049p.m12369r1(AbstractC7049p.m12377z1(m3154c, "\r\n", m3154c), new char[]{' '}, 0, 6);
                        String str2 = (String) AbstractC1147p.m2302N0(0, m12369r1);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = (String) AbstractC1147p.m2302N0(1, m12369r1);
                        if (str3 == null) {
                            str3 = "";
                        }
                        String m12376y1 = AbstractC7049p.m12376y1('?', str3, str3);
                        List m2296H0 = AbstractC1147p.m2296H0(AbstractC7049p.m12370s1(m3154c, new String[]{"\r\n"}, 0, 6), 1);
                        ArrayList arrayList = new ArrayList();
                        Iterator it = m2296H0.iterator();
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            Iterator it2 = it;
                            int m12351Z0 = AbstractC7049p.m12351Z0(str4, ':', i8, i10);
                            if (m12351Z0 <= 0) {
                                c0911j = null;
                            } else {
                                String substring = str4.substring(i8, m12351Z0);
                                AbstractC5444k.m9027g(substring, "substring(...)");
                                String lowerCase = AbstractC7049p.m12333E1(substring).toString().toLowerCase(Locale.ROOT);
                                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                String substring2 = str4.substring(m12351Z0 + 1);
                                AbstractC5444k.m9027g(substring2, "substring(...)");
                                c0911j = new C0911j(lowerCase, AbstractC7049p.m12333E1(substring2).toString());
                            }
                            if (c0911j != null) {
                                arrayList.add(c0911j);
                            }
                            it = it2;
                            i8 = 0;
                            i10 = 6;
                        }
                        Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
                        if (!m12376y1.equals("/" + str)) {
                            if (!m12376y1.equals("/" + str + "/")) {
                                AbstractC5444k.m9025e(outputStream);
                                C1466s.m3158q(outputStream, 404, "This link has expired. Scan the code on your TV again.");
                            }
                        }
                        if (str2.equals("GET")) {
                            AbstractC5444k.m9025e(outputStream);
                            byte[] bytes = C1466s.m3153b(c1466s).getBytes(AbstractC7034a.f28352a);
                            AbstractC5444k.m9027g(bytes, "getBytes(...)");
                            C1466s.m3157m(outputStream, 200, "text/html; charset=utf-8", bytes);
                        } else if (str2.equals("POST")) {
                            AbstractC5444k.m9025e(outputStream);
                            String str5 = (String) m2232k0.get("content-length");
                            Long m12395M0 = str5 != null ? AbstractC7056w.m12395M0(str5) : null;
                            this.f5095q = socket;
                            this.f5096r = 1;
                            if (C1466s.m3155e(c1466s, bufferedInputStream, outputStream, m12395M0, this) == enumC2975a) {
                                return enumC2975a;
                            }
                            socket2 = socket;
                        } else {
                            AbstractC5444k.m9025e(outputStream);
                            C1466s.m3158q(outputStream, 405, "Not supported.");
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                    socket2 = socket;
                    C3057n0.f11008a.m5415e("Profile picture upload connection dropped: " + e.getMessage());
                    socket = socket2;
                    AbstractC3488b.m6408s(socket, null);
                    return C0900B.f3255a;
                } catch (CancellationException e8) {
                    throw e8;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC3488b.m6408s(socket, th2);
                        throw th3;
                    }
                }
                AbstractC3488b.m6408s(socket, null);
                return C0900B.f3255a;
            }
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            socket2 = this.f5095q;
            try {
                AbstractC4759u.m7881Y(obj);
            } catch (IOException e9) {
                e = e9;
                C3057n0.f11008a.m5415e("Profile picture upload connection dropped: " + e.getMessage());
                socket = socket2;
                AbstractC3488b.m6408s(socket, null);
                return C0900B.f3255a;
            } catch (CancellationException e10) {
                throw e10;
            }
            socket = socket2;
            AbstractC3488b.m6408s(socket, null);
            return C0900B.f3255a;
        } catch (Throwable th4) {
            th = th4;
            socket = 1;
        }
    }
}
