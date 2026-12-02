package p003A2;

import android.graphics.Bitmap;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import android.view.Surface;
import com.anilili.playback.PlaybackService;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.List;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p005A4.C0158f;
import p019C1.C0431a;
import p072I2.AbstractC1730b;
import p072I2.C1749u;
import p072I2.InterfaceC1736h;
import p091K4.C2294V9;
import p125O4.C3300M1;
import p125O4.C3382f3;
import p125O4.C3460w1;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p172U1.C4657H0;
import p172U1.C4667S;
import p172U1.C4676a0;
import p172U1.C4726z0;
import p172U1.InterfaceC4680c0;
import p187V7.AbstractC5065q;
import p187V7.C5052d;
import p187V7.C5053e;
import p187V7.C5054f;
import p190W1.C5215c;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5642y;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p205X7.InterfaceC5698u;
import p208Y1.InterfaceC5739t;
import p225a2.InterfaceC5883g;
import p225a2.InterfaceC5884h;
import p236b2.InterfaceC6326l;
import p248c5.AbstractC6537b;
import p270f2.C7111X;
import p270f2.C7113Z;
import p270f2.InterfaceC7143o0;
import p271f3.C7157a;
import p271f3.C7163g;
import p271f3.C7164h;
import p279g2.C7436g;
import p279g2.SurfaceHolderCallbackC7397A;
import p288h2.C7540a;
import p288h2.InterfaceC7542c;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8315N;
import p301i6.C8354n0;
import p335m2.C10127h;
import p349o.AbstractC10303E;
import p355o5.C10351b;
import p356o6.C10353b;
import p362p3.C10582C;
import p364p5.C10631i;
import p364p5.C10635m;
import p374q6.C10721d;
import p374q6.C10722e;
import p395t2.C10988k;
import p395t2.C11000w;
import p396t3.AbstractC11085j1;
import p396t3.C11046V;
import p396t3.C11059b;
import p396t3.C11083j;
import p396t3.C11100o1;
import p396t3.C11112s1;
import p396t3.C11115t1;
import p396t3.C11121v1;
import p396t3.C11122w;
import p396t3.C11130y1;
import p396t3.InterfaceC11005A0;
import p396t3.InterfaceC11072f0;
import p396t3.InterfaceC11095n;
import p396t3.InterfaceC11111s0;
import p396t3.InterfaceC11116u;
import p403u3.C11272S;
import p419w3.InterfaceC11727B;
import p442z0.AbstractC12295c;

/* renamed from: A2.g0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0070g0 implements InterfaceC1736h, InterfaceC7618d, InterfaceC5883g, InterfaceC5634q, InterfaceC5698u, InterfaceC7143o0, InterfaceC5627j, InterfaceC11727B, InterfaceC5739t, InterfaceC6326l, InterfaceC11072f0, InterfaceC11005A0 {

    /* renamed from: m */
    public final /* synthetic */ int f231m;

    /* renamed from: n */
    public final /* synthetic */ Object f232n;

    public /* synthetic */ C0070g0(int i8, Object obj) {
        this.f231m = i8;
        this.f232n = obj;
    }

    @Override // p270f2.InterfaceC7143o0
    /* renamed from: a */
    public void mo252a(C4726z0 c4726z0) {
        C7113Z c7113z = ((C7111X) this.f232n).f28593n;
        c7113z.getClass();
        c7113z.f28601f.execute(new RunnableC0045N(c7113z, 29, c4726z0));
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        switch (this.f231m) {
            case 7:
                C7157a c7157a = (C7157a) obj;
                C7164h c7164h = (C7164h) this.f232n;
                c7164h.getClass();
                C7163g c7163g = new C7163g(c7157a.f28821b, C5429g.m8944f0(c7157a.f28822c, c7157a.f28820a));
                c7164h.f28835c.add(c7163g);
                long j8 = c7164h.f28842j;
                if (j8 == -9223372036854775807L || c7157a.f28823d >= j8) {
                    c7164h.m12499c(c7163g);
                    break;
                }
                break;
            case 8:
                ((C8315N) this.f232n).m13904a((C7157a) obj);
                break;
            default:
                ((C11100o1) obj).mo5730q((Surface) this.f232n);
                break;
        }
    }

    @Override // p292h6.InterfaceC7618d
    public Object apply(Object obj) {
        return (Bitmap) ((C0158f) this.f232n).mo350c(obj);
    }

    @Override // p236b2.InterfaceC6326l
    /* renamed from: b */
    public void mo253b(long j8, long j9, long j10) {
        C11000w c11000w = (C11000w) this.f232n;
        if (c11000w.f46751e == null) {
            return;
        }
        float m9281Z = (j8 == -1 || j8 == 0) ? -1.0f : AbstractC5617G.m9281Z(j9, j8);
        C10988k c10988k = c11000w.f46751e;
        c10988k.getClass();
        c10988k.m17962f(j8, j9, m9281Z);
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        switch (this.f231m) {
            case 4:
                ((InterfaceC4680c0) obj).mo6226z((AbstractC4706p0) this.f232n, 1);
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
            default:
                ((InterfaceC7542c) obj).getClass();
                break;
            case 9:
                ((InterfaceC4680c0) obj).mo6210c((C5215c) this.f232n);
                break;
            case 10:
                ((InterfaceC4680c0) obj).mo6219r(((SurfaceHolderCallbackC7397A) this.f232n).f30314m.f30360d0);
                break;
            case 11:
                ((InterfaceC4680c0) obj).mo6216o((C4667S) this.f232n);
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((InterfaceC4680c0) obj).mo6211d((List) this.f232n);
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((InterfaceC4680c0) obj).mo6209b((C4657H0) this.f232n);
                break;
            case 16:
                ((InterfaceC7542c) obj).mo6045e((C7436g) this.f232n);
                break;
            case 17:
                ((InterfaceC7542c) obj).mo6053q((Exception) this.f232n);
                break;
        }
    }

    @Override // p225a2.InterfaceC5883g
    /* renamed from: d */
    public InterfaceC5884h mo254d() {
        C0431a c0431a = PlaybackService.f26556M;
        return new C3300M1(new C3382f3(new C3460w1(((C11272S) this.f232n).mo254d(), new C2294V9(20)), new C2294V9(21)));
    }

    @Override // p396t3.InterfaceC11005A0
    /* renamed from: e */
    public void mo255e(InterfaceC11111s0 interfaceC11111s0, int i8) {
        interfaceC11111s0.mo15110e(i8, (AbstractC8318Q) this.f232n);
    }

    @Override // p208Y1.InterfaceC5739t
    /* renamed from: f */
    public void mo256f(long j8, C5642y c5642y) {
        switch (this.f231m) {
            case 22:
                AbstractC1730b.m3796f(j8, c5642y, ((C10582C) this.f232n).f44949c);
                break;
            default:
                AbstractC1730b.m3797g(j8, c5642y, ((C10582C) this.f232n).f44949c);
                break;
        }
    }

    @Override // p072I2.InterfaceC1736h
    /* renamed from: g */
    public long mo257g(long j8) {
        return AbstractC5617G.m9300j((j8 * r0.f6246e) / 1000000, 0L, ((C1749u) this.f232n).f6251j - 1);
    }

    /* renamed from: h */
    public C0080l0 m258h(C10127h c10127h) {
        C10351b c10351b = (C10351b) this.f232n;
        URL url = (URL) c10127h.f43374n;
        AbstractC6537b.m11520y("CctTransportBackend", "Making request to: %s", url);
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(c10351b.f44210g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/3.1.3 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = (String) c10127h.f43376p;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    C10375b c10375b = c10351b.f44204a;
                    C10631i c10631i = (C10631i) c10127h.f43375o;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    C10721d c10721d = (C10721d) c10375b.f44270n;
                    C10722e c10722e = new C10722e(bufferedWriter, c10721d.f45651a, c10721d.f45652b, c10721d.f45653c, c10721d.f45654d);
                    c10722e.m17196e(c10631i);
                    c10722e.m17198g();
                    c10722e.f45656b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), AbstractC10303E.m16467u(responseCode, "Status Code: "));
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Type: " + httpURLConnection.getHeaderField("Content-Type"));
                    Log.i("TransportRuntime.".concat("CctTransportBackend"), "Content-Encoding: " + httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new C0080l0(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new C0080l0(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            C0080l0 c0080l0 = new C0080l0(responseCode, null, C10635m.m17136a(new BufferedReader(new InputStreamReader(gZIPInputStream))).f45364a);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return c0080l0;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (ConnectException e3) {
            e = e3;
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't open connection, returning with 500", e);
            return new C0080l0(500, null, 0L);
        } catch (UnknownHostException e8) {
            e = e8;
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't open connection, returning with 500", e);
            return new C0080l0(500, null, 0L);
        } catch (IOException e9) {
            e = e9;
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't encode request, returning with 400", e);
            return new C0080l0(400, null, 0L);
        } catch (C10353b e10) {
            e = e10;
            Log.e("TransportRuntime.".concat("CctTransportBackend"), "Couldn't encode request, returning with 400", e);
            return new C0080l0(400, null, 0L);
        }
    }

    @Override // p396t3.InterfaceC11072f0
    /* renamed from: j */
    public void mo259j(C11046V c11046v) {
        switch (this.f231m) {
            case 25:
                if (c11046v.mo18156v() && c11046v.f46955k.isEmpty()) {
                    C11121v1 c11121v1 = c11046v.f46960p.f47207c;
                    long j8 = c11121v1.f47343c;
                    C11121v1 c11121v12 = (C11121v1) this.f232n;
                    if (j8 < c11121v12.f47343c && AbstractC11085j1.m18290e(c11121v12, c11121v1)) {
                        c11046v.f46960p = c11046v.f46960p.m18309j(c11121v12);
                        break;
                    }
                }
                break;
            case 26:
                if (c11046v.mo18156v()) {
                    C8354n0 c8354n0 = c11046v.f46964t;
                    C8354n0 c8354n02 = c11046v.f46965u;
                    Bundle bundle = (Bundle) this.f232n;
                    c11046v.f46944I = bundle;
                    C8354n0 m18050t1 = C11046V.m18050t1(c11046v.f46963s, c11046v.f46962r, c11046v.f46966v, c11046v.f46969y, bundle);
                    c11046v.f46964t = m18050t1;
                    c11046v.f46965u = C11046V.m18049s1(m18050t1, c11046v.f46962r, c11046v.f46944I, c11046v.f46966v, c11046v.f46969y);
                    C8354n0 c8354n03 = c11046v.f46964t;
                    c8354n03.getClass();
                    boolean m13983l = AbstractC8367u.m13983l(c8354n03, c8354n0);
                    C8354n0 c8354n04 = c11046v.f46965u;
                    c8354n04.getClass();
                    AbstractC8367u.m13983l(c8354n04, c8354n02);
                    C11122w c11122w = c11046v.f46945a;
                    c11122w.getClass();
                    AbstractC3489c.m6426F(Looper.myLooper() == c11122w.f47355q.getLooper());
                    InterfaceC11116u interfaceC11116u = c11122w.f47354p;
                    interfaceC11116u.getClass();
                    if (!m13983l) {
                        interfaceC11116u.mo16762E();
                        break;
                    }
                }
                break;
            default:
                C11083j c11083j = (C11083j) this.f232n;
                InterfaceC11095n interfaceC11095n = c11046v.f46939D;
                C11122w c11122w2 = c11046v.f46945a;
                if (interfaceC11095n != null) {
                    AbstractC5622e.m9357d("MCImplBase", "Cannot be notified about the connection result many times. Probably a bug or malicious app.");
                    c11122w2.m18387X0();
                    break;
                } else {
                    c11046v.f46939D = c11083j.f47130c;
                    c11046v.f46961q = c11083j.f47131d;
                    c11046v.f46966v = c11083j.f47132e;
                    C4676a0 c4676a0 = c11083j.f47133f;
                    c11046v.f46967w = c4676a0;
                    C4676a0 c4676a02 = c11083j.f47134g;
                    c11046v.f46968x = c4676a02;
                    C4676a0 m18041X0 = C11046V.m18041X0(c4676a0, c4676a02);
                    c11046v.f46969y = m18041X0;
                    AbstractC8318Q abstractC8318Q = c11083j.f47138k;
                    c11046v.f46962r = abstractC8318Q;
                    AbstractC8318Q abstractC8318Q2 = c11083j.f47139l;
                    c11046v.f46963s = abstractC8318Q2;
                    C11115t1 c11115t1 = c11046v.f46966v;
                    Bundle bundle2 = c11083j.f47136i;
                    C8354n0 m18050t12 = C11046V.m18050t1(abstractC8318Q2, abstractC8318Q, c11115t1, m18041X0, bundle2);
                    c11046v.f46964t = m18050t12;
                    c11046v.f46965u = C11046V.m18049s1(m18050t12, c11046v.f46962r, bundle2, c11046v.f46966v, c11046v.f46969y);
                    C0047P c0047p = new C0047P(4, 11);
                    int i8 = 0;
                    while (true) {
                        C8354n0 c8354n05 = c11083j.f47141n;
                        if (i8 < c8354n05.f35982p) {
                            C11059b c11059b = (C11059b) c8354n05.get(i8);
                            C11112s1 c11112s1 = c11059b.f47021a;
                            if (c11112s1 != null && c11112s1.f47302a == 0) {
                                c0047p.mo96C(c11112s1.f47303b, c11059b);
                            }
                            i8++;
                        } else {
                            c0047p.mo106c();
                            c11046v.f46960p = c11083j.f47137j;
                            C11130y1 c11130y1 = c11046v.f46949e;
                            MediaSession.Token token = c11083j.f47140m;
                            if (token == null) {
                                token = c11130y1.f47383a.mo17989h();
                            }
                            if (token != null) {
                                c11046v.f46940E = new MediaController(c11046v.f46948d, token);
                            }
                            try {
                                c11083j.f47130c.asBinder().linkToDeath(c11046v.f46951g, 0);
                                c11046v.f46957m = new C11130y1(c11130y1.f47383a.mo17982a(), c11083j.f47128a, c11083j.f47129b, c11130y1.f47383a.mo17991s(), c11083j.f47130c, c11083j.f47135h, token);
                                c11046v.f46944I = bundle2;
                                c11122w2.m18386W0();
                                break;
                            } catch (RemoteException unused) {
                                c11122w2.m18387X0();
                            }
                        }
                    }
                }
                break;
        }
    }

    @Override // p205X7.InterfaceC5698u
    /* renamed from: l */
    public /* synthetic */ void mo260l(int i8, AbstractC5065q abstractC5065q) {
    }

    @Override // p205X7.InterfaceC5698u
    /* renamed from: m */
    public void mo261m(int i8, AbstractC5065q abstractC5065q) {
        boolean z8 = abstractC5065q instanceof C5054f;
        StringBuilder sb = (StringBuilder) this.f232n;
        if (z8) {
            sb.append(((C5054f) abstractC5065q).m8279Q());
        } else if (abstractC5065q instanceof C5053e) {
            sb.append(((C5053e) abstractC5065q).m8279Q());
        } else if (abstractC5065q instanceof C5052d) {
            sb.append(((C5052d) abstractC5065q).m8279Q());
        }
    }

    public /* synthetic */ C0070g0(C7540a c7540a, Object obj, int i8) {
        this.f231m = i8;
        this.f232n = obj;
    }

    public /* synthetic */ C0070g0(C7540a c7540a, Object obj, long j8) {
        this.f231m = 18;
        this.f232n = obj;
    }
}
