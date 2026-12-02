package p396t3;

import android.app.job.JobParameters;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.IBinder;
import android.util.SparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.C10375b;
import org.chromium.net.UrlRequest;
import p003A2.C0047P;
import p003A2.C0052V;
import p003A2.C0064d0;
import p028D1.C0548t;
import p038E3.C0767b;
import p058G5.C1300c;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.C4644B;
import p172U1.C4646C;
import p172U1.C4662M;
import p172U1.C4670V;
import p196W7.C5464C;
import p199X1.AbstractC5617G;
import p199X1.C5637t;
import p246c3.C6483m;
import p288h2.C7541b;
import p301i6.AbstractC8303B0;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8319S;
import p301i6.C8354n0;
import p301i6.C8364s0;
import p317k2.C8991t;
import p335m2.C10127h;
import p362p3.C10592f;
import p402u2.AbstractC11226E;
import p402u2.AbstractC11253y;
import p402u2.C11222A;
import p402u2.C11223B;
import p402u2.C11240l;
import p402u2.C11241m;
import p402u2.C11246r;
import p402u2.C11251w;
import p402u2.C11254z;
import p402u2.RunnableC11239k;
import p411v3.C11465A;
import p411v3.C11487X;
import p411v3.C11499e0;
import p411v3.C11501f0;
import p411v3.C11507i0;
import p411v3.C11512l;
import p411v3.C11515m0;
import p411v3.C11526s;
import p411v3.C11533y;
import p411v3.C11534z;
import p419w3.C11729D;

/* renamed from: t3.R0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11039R0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f46920m;

    /* renamed from: n */
    public final /* synthetic */ Object f46921n;

    /* renamed from: o */
    public final /* synthetic */ Object f46922o;

    public /* synthetic */ RunnableC11039R0(Object obj, int i8, Object obj2) {
        this.f46920m = i8;
        this.f46921n = obj;
        this.f46922o = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x0403 A[Catch: IllegalArgumentException -> 0x0293, V -> 0x0296, TryCatch #0 {V -> 0x0296, blocks: (B:87:0x0273, B:89:0x0299, B:91:0x029e, B:92:0x02a1, B:94:0x02a9, B:96:0x02b2, B:98:0x02be, B:99:0x02c0, B:101:0x02dd, B:103:0x0300, B:105:0x0308, B:106:0x0313, B:108:0x030e, B:109:0x0318, B:111:0x031c, B:113:0x0320, B:116:0x0333, B:118:0x0339, B:120:0x034b, B:123:0x034e, B:126:0x0356, B:127:0x035d, B:128:0x035e, B:130:0x037e, B:131:0x0381, B:132:0x0386, B:133:0x0387, B:136:0x0395, B:139:0x03a3, B:142:0x03b8, B:143:0x03bf, B:144:0x03c0, B:146:0x03c8, B:151:0x03e7, B:157:0x03fa, B:159:0x0403, B:162:0x0414, B:163:0x041c, B:168:0x03e3, B:169:0x03cb, B:170:0x0430, B:172:0x0435, B:176:0x0449, B:178:0x044f, B:181:0x045c, B:183:0x0464, B:185:0x0483), top: B:78:0x0263 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        C8354n0 c8354n0;
        int i8;
        boolean z8;
        Throwable th;
        Throwable th2 = null;
        switch (this.f46920m) {
            case 0:
                BinderC11082i1 binderC11082i1 = (BinderC11082i1) this.f46921n;
                binderC11082i1.getClass();
                IBinder asBinder = ((InterfaceC11089l) this.f46922o).asBinder();
                C0064d0 c0064d0 = binderC11082i1.f47109f;
                C11114t0 m219o = c0064d0.m219o(asBinder);
                if (m219o != null) {
                    c0064d0.m201F(m219o);
                    return;
                }
                return;
            case 1:
                ((BinderC11082i1) this.f46921n).f47109f.m212h((C11114t0) this.f46922o);
                return;
            case 2:
                C8991t c8991t = (C8991t) this.f46921n;
                AbstractC8318Q abstractC8318Q = (AbstractC8318Q) this.f46922o;
                C11240l c11240l = (C11240l) c8991t.f37639o;
                c11240l.getClass();
                Pattern pattern = AbstractC11253y.f47865a;
                CharSequence charSequence = (CharSequence) abstractC8318Q.get(0);
                Pattern pattern2 = AbstractC11253y.f47866b;
                boolean matches = pattern2.matcher(charSequence).matches();
                C0047P c0047p = c11240l.f47794s;
                if (!matches) {
                    Matcher matcher = AbstractC11253y.f47865a.matcher((CharSequence) abstractC8318Q.get(0));
                    AbstractC3489c.m6489z(matcher.matches());
                    String group = matcher.group(1);
                    group.getClass();
                    AbstractC11253y.m18465a(group);
                    String group2 = matcher.group(2);
                    group2.getClass();
                    Uri.parse(group2);
                    int indexOf = abstractC8318Q.indexOf("");
                    AbstractC3489c.m6489z(indexOf > 0);
                    List subList = abstractC8318Q.subList(1, indexOf);
                    C10375b c10375b = new C10375b(14);
                    c10375b.m16613H(subList);
                    C11241m c11241m = new C11241m(c10375b);
                    new C0548t(AbstractC11253y.f47872h).m1361c(abstractC8318Q.subList(indexOf + 1, abstractC8318Q.size()));
                    String m18453b = c11241m.m18453b("CSeq");
                    m18453b.getClass();
                    int parseInt = Integer.parseInt(m18453b);
                    C11240l c11240l2 = (C11240l) c0047p.f107p;
                    C0047P c0047p2 = new C0047P(405, new C11241m(new C10375b(c11240l2.f47790o, parseInt, c11240l2.f47798w)), "");
                    C11241m c11241m2 = (C11241m) c0047p2.f106o;
                    AbstractC3489c.m6489z(c11241m2.m18453b("CSeq") != null);
                    C8315N c8315n = new C8315N(4);
                    int i9 = c0047p2.f105n;
                    if (i9 == 200) {
                        str = "OK";
                    } else if (i9 == 461) {
                        str = "Unsupported Transport";
                    } else if (i9 == 500) {
                        str = "Internal Server Error";
                    } else if (i9 == 505) {
                        str = "RTSP Version Not Supported";
                    } else if (i9 == 301) {
                        str = "Move Permanently";
                    } else if (i9 == 302) {
                        str = "Move Temporarily";
                    } else if (i9 == 400) {
                        str = "Bad Request";
                    } else if (i9 == 401) {
                        str = "Unauthorized";
                    } else if (i9 == 404) {
                        str = "Not Found";
                    } else if (i9 != 405) {
                        switch (i9) {
                            case 454:
                                str = "Session Not Found";
                                break;
                            case 455:
                                str = "Method Not Valid In This State";
                                break;
                            case 456:
                                str = "Header Field Not Valid";
                                break;
                            case 457:
                                str = "Invalid Range";
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    } else {
                        str = "Method Not Allowed";
                    }
                    String str2 = AbstractC5617G.f22445a;
                    Locale locale = Locale.US;
                    c8315n.m13904a("RTSP/1.0 " + i9 + " " + str);
                    C8319S c8319s = c11241m2.f47802a;
                    AbstractC8303B0 it = c8319s.f35905p.keySet().iterator();
                    while (it.hasNext()) {
                        String str3 = (String) it.next();
                        AbstractC8318Q m13930d = c8319s.m13930d(str3);
                        for (int i10 = 0; i10 < m13930d.size(); i10++) {
                            c8315n.m13904a(String.format(Locale.US, "%s: %s", str3, m13930d.get(i10)));
                        }
                    }
                    c8315n.m13904a("");
                    c8315n.m13904a((String) c0047p2.f107p);
                    c11240l2.f47796u.m18464c(c8315n.m13918i());
                    c0047p.f105n = Math.max(c0047p.f105n, parseInt + 1);
                    return;
                }
                Matcher matcher2 = pattern2.matcher((CharSequence) abstractC8318Q.get(0));
                AbstractC3489c.m6489z(matcher2.matches());
                String group3 = matcher2.group(1);
                group3.getClass();
                int parseInt2 = Integer.parseInt(group3);
                int indexOf2 = abstractC8318Q.indexOf("");
                AbstractC3489c.m6489z(indexOf2 > 0);
                List subList2 = abstractC8318Q.subList(1, indexOf2);
                C10375b c10375b2 = new C10375b(14);
                c10375b2.m16613H(subList2);
                C11241m c11241m3 = new C11241m(c10375b2);
                String m1361c = new C0548t(AbstractC11253y.f47872h).m1361c(abstractC8318Q.subList(indexOf2 + 1, abstractC8318Q.size()));
                String m18453b2 = c11241m3.m18453b("CSeq");
                m18453b2.getClass();
                int parseInt3 = Integer.parseInt(m18453b2);
                SparseArray sparseArray = c11240l.f47793r;
                C11254z c11254z = (C11254z) sparseArray.get(parseInt3);
                if (c11254z == null) {
                    return;
                }
                sparseArray.remove(parseInt3);
                C10375b c10375b3 = c11240l.f47788m;
                int i11 = c11254z.f47874b;
                try {
                    try {
                        if (parseInt2 != 200) {
                            if (parseInt2 == 401) {
                                if (c11240l.f47797v == null || c11240l.f47785C) {
                                    C11240l.m18447b(c11240l, new C0052V(AbstractC11253y.m18471g(i11) + " " + parseInt2));
                                    return;
                                }
                                AbstractC8318Q m13930d2 = c11241m3.f47802a.m13930d(C11241m.m18452a("WWW-Authenticate"));
                                if (m13930d2.isEmpty()) {
                                    throw C4670V.m7744b("Missing WWW-Authenticate header in a 401 response.", null);
                                }
                                for (int i12 = 0; i12 < m13930d2.size(); i12++) {
                                    C6483m m18469e = AbstractC11253y.m18469e((String) m13930d2.get(i12));
                                    c11240l.f47801z = m18469e;
                                    if (m18469e.f26159n == 2) {
                                        c0047p.m98E();
                                        c11240l.f47785C = true;
                                        return;
                                    }
                                }
                                c0047p.m98E();
                                c11240l.f47785C = true;
                                return;
                            }
                            if (parseInt2 == 461) {
                                String str4 = AbstractC11253y.m18471g(i11) + " " + parseInt2;
                                String m18453b3 = c11254z.f47875c.m18453b("Transport");
                                m18453b3.getClass();
                                C11240l.m18447b(c11240l, (i11 != 10 || m18453b3.contains("TCP")) ? new C0052V(str4) : new C11246r(str4));
                                return;
                            }
                            if (parseInt2 != 301 && parseInt2 != 302) {
                                C11240l.m18447b(c11240l, new C0052V(AbstractC11253y.m18471g(i11) + " " + parseInt2));
                                return;
                            }
                            if (c11240l.f47783A != -1) {
                                c11240l.f47783A = 0;
                            }
                            String m18453b4 = c11241m3.m18453b("Location");
                            if (m18453b4 == null) {
                                c10375b3.m16621R("Redirection without new location.", null);
                                return;
                            }
                            Uri parse = Uri.parse(m18453b4);
                            c11240l.f47795t = parse;
                            C5464C m18468d = AbstractC11253y.m18468d(parse);
                            if (m18468d != null) {
                                c11240l.f47797v = m18468d;
                            }
                            Uri uri = c11240l.f47795t;
                            String str5 = c11240l.f47798w;
                            c0047p.getClass();
                            c0047p.m99F(c0047p.m113k(2, str5, C8364s0.m13966k(new Object[]{"Accept", "application/sdp"}), uri));
                            return;
                        }
                        switch (i11) {
                            case 1:
                            case 3:
                            case 7:
                            case 8:
                            case 9:
                            case 11:
                            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                                return;
                            case 2:
                                c8991t.m15089D(new C7541b(c11241m3, AbstractC11226E.m18438a(m1361c)));
                                return;
                            case 4:
                                AbstractC8318Q m13922p = AbstractC8318Q.m13922p(AbstractC11253y.m18466b(c11241m3.m18453b("Public")));
                                if (c11240l.f47800y != null) {
                                    return;
                                }
                                if (!m13922p.isEmpty() && !m13922p.contains(2)) {
                                    c10375b3.m16621R("DESCRIBE not supported.", null);
                                    return;
                                }
                                Uri uri2 = c11240l.f47795t;
                                String str6 = c11240l.f47798w;
                                c0047p.getClass();
                                c0047p.m99F(c0047p.m113k(2, str6, C8364s0.m13966k(new Object[]{"Accept", "application/sdp"}), uri2));
                                return;
                            case 5:
                                c8991t.m15090E();
                                return;
                            case 6:
                                String m18453b5 = c11241m3.m18453b("Range");
                                C11222A m18435a = m18453b5 == null ? C11222A.f47670c : C11222A.m18435a(m18453b5);
                                try {
                                    String m18453b6 = c11241m3.m18453b("RTP-Info");
                                    if (m18453b6 == null) {
                                        C8316O c8316o = AbstractC8318Q.f35904n;
                                        c8354n0 = C8354n0.f35980q;
                                    } else {
                                        c8354n0 = C11223B.m18436a(c11240l.f47795t, m18453b6);
                                    }
                                } catch (C4670V unused) {
                                    C8316O c8316o2 = AbstractC8318Q.f35904n;
                                    c8354n0 = C8354n0.f35980q;
                                }
                                AbstractC8318Q m13922p2 = AbstractC8318Q.m13922p(c8354n0);
                                int i13 = c11240l.f47783A;
                                if (i13 != 1) {
                                    i8 = 2;
                                    if (i13 != 2) {
                                        z8 = false;
                                        AbstractC3489c.m6426F(z8);
                                        c11240l.f47783A = i8;
                                        if (c11240l.f47800y == null) {
                                            long j8 = c11240l.f47799x / 2;
                                            RunnableC11239k runnableC11239k = new RunnableC11239k(c11240l, j8);
                                            c11240l.f47800y = runnableC11239k;
                                            if (!runnableC11239k.f47781o) {
                                                runnableC11239k.f47781o = true;
                                                runnableC11239k.f47779m.postDelayed(runnableC11239k, j8);
                                            }
                                        }
                                        c11240l.f47787E = -9223372036854775807L;
                                        c11240l.f47789n.m16620Q(AbstractC5617G.m9277V(m18435a.f47672a), m13922p2);
                                        return;
                                    }
                                } else {
                                    i8 = 2;
                                }
                                z8 = true;
                                AbstractC3489c.m6426F(z8);
                                c11240l.f47783A = i8;
                                if (c11240l.f47800y == null) {
                                }
                                c11240l.f47787E = -9223372036854775807L;
                                c11240l.f47789n.m16620Q(AbstractC5617G.m9277V(m18435a.f47672a), m13922p2);
                                return;
                            case 10:
                                String m18453b7 = c11241m3.m18453b("Session");
                                String m18453b8 = c11241m3.m18453b("Transport");
                                if (m18453b7 == null || m18453b8 == null) {
                                    throw C4670V.m7744b("Missing mandatory session or transport header", null);
                                }
                                C0767b m18467c = AbstractC11253y.m18467c(m18453b7);
                                AbstractC3489c.m6426F(c11240l.f47783A != -1);
                                c11240l.f47783A = 1;
                                c11240l.f47798w = (String) m18467c.f2694o;
                                c11240l.f47799x = m18467c.f2693n;
                                c11240l.m18448c();
                                return;
                            default:
                                throw new IllegalStateException();
                        }
                    } catch (C4670V e3) {
                        e = e3;
                        C11240l.m18447b(c11240l, new C0052V(e));
                        return;
                    }
                } catch (IllegalArgumentException e8) {
                    e = e8;
                    C11240l.m18447b(c11240l, new C0052V(e));
                    return;
                }
            case 3:
                C11251w c11251w = (C11251w) this.f46921n;
                byte[] bArr = (byte[]) this.f46922o;
                c11251w.getClass();
                try {
                    c11251w.f47854m.write(bArr);
                    return;
                } catch (Exception unused2) {
                    if (c11251w.f47857p.f47864r) {
                        return;
                    }
                    C8991t c8991t2 = c11251w.f47857p.f47859m;
                    return;
                }
            case 4:
                C3540c c3540c = (C3540c) this.f46921n;
                c3540c.getClass();
                ((C5637t) c3540c.f12844n).m9387f(-1, new C11526s(c3540c, 1 == true ? 1 : 0, (C11501f0) this.f46922o));
                return;
            case 5:
                ((C11499e0) this.f46921n).m18749j((Bitmap) this.f46922o);
                return;
            case 6:
                C11515m0 c11515m0 = (C11515m0) this.f46921n;
                c11515m0.getClass();
                C8354n0 m13918i = ((C8315N) this.f46922o).m13918i();
                C10127h c10127h = c11515m0.f48985d;
                String str7 = (String) c10127h.f43375o;
                String str8 = (String) c10127h.f43376p;
                C11507i0 c11507i0 = (C11507i0) c11515m0.f48986e.f44270n;
                ((C8315N) c11507i0.f48938r.f45045n).m13908e(m13918i);
                C10592f c10592f = c11507i0.f48938r;
                if (str7 != null) {
                    c10592f.f45037f = str7;
                }
                if (str8 != null) {
                    c10592f.f45043l = str8;
                }
                c11507i0.f48940t = null;
                int i14 = c11507i0.f48944x;
                if (i14 != 1) {
                    if (i14 == 2) {
                        c11507i0.f48941u = null;
                        c11507i0.f48944x = 3;
                        throw null;
                    }
                    if (i14 == 3) {
                        c11507i0.f48944x = 4;
                        throw null;
                    }
                    if (i14 == 5) {
                        c11507i0.f48944x = 6;
                        C11512l c11512l = c11507i0.f48942v;
                        c11512l.getClass();
                        throw null;
                    }
                    if (i14 != 6) {
                        C11507i0.m18764a(c11507i0);
                        return;
                    } else {
                        c10592f.f45044m = 1;
                        C11507i0.m18764a(c11507i0);
                        return;
                    }
                }
                c11507i0.f48944x = 2;
                C11512l c11512l2 = c11507i0.f48942v;
                c11512l2.getClass();
                C11512l m18772b = c11512l2.m18772b();
                ArrayList arrayList = new ArrayList();
                int i15 = 0;
                while (true) {
                    AbstractC8318Q abstractC8318Q2 = c11512l2.f48961a;
                    if (i15 >= abstractC8318Q2.size()) {
                        Throwable th3 = th2;
                        AbstractC3489c.m6488y("The composition must contain at least one EditedMediaItemSequence.", !arrayList.isEmpty());
                        m18772b.f48961a = AbstractC8318Q.m13922p(arrayList);
                        m18772b.m18771a();
                        c11507i0.f48941u.getClass();
                        C11487X c11487x = c11507i0.f48941u;
                        AbstractC3489c.m6426F(c11487x.f48817n == 1);
                        c11487x.f48817n = 2;
                        throw th3;
                    }
                    C8354n0 c8354n02 = ((C11465A) abstractC8318Q2.get(i15)).f48698a;
                    ArrayList arrayList2 = new ArrayList();
                    int i16 = 0;
                    while (i16 < c8354n02.f35982p) {
                        C11534z c11534z = (C11534z) c8354n02.get(i16);
                        C11533y m18810a = c11534z.m18810a();
                        if (i16 == 0) {
                            C4662M c4662m = c11534z.f49111a;
                            C4644B m7692a = c4662m.f18124e.m7692a();
                            th = th2;
                            long m9277V = AbstractC5617G.m9277V(AbstractC5617G.m9307m0(0L) + c4662m.f18124e.f18020a);
                            AbstractC3489c.m6489z(m9277V >= 0);
                            m7692a.f18005a = m9277V;
                            C4646C c4646c = new C4646C(m7692a);
                            C1300c m7714a = c4662m.m7714a();
                            m7714a.f4448e = c4646c.m7692a();
                            m18810a.f49105a = m7714a.m2680a();
                        } else {
                            th = th2;
                        }
                        m18810a.f49106b = true;
                        arrayList2.add(new C11534z(m18810a.f49105a, m18810a.f49106b, m18810a.f49107c, m18810a.f49108d, m18810a.f49109e, m18810a.f49110f));
                        i16++;
                        th2 = th;
                    }
                    arrayList.add(new C11465A(new C10375b(arrayList2)));
                    i15++;
                    th2 = th2;
                }
            case 7:
                C11729D.m18939a((C11729D) this.f46921n, (Bitmap) this.f46922o);
                return;
            default:
                int i17 = JobInfoSchedulerService.f26605m;
                ((JobInfoSchedulerService) this.f46921n).jobFinished((JobParameters) this.f46922o, false);
                return;
        }
    }

    public /* synthetic */ RunnableC11039R0(C11251w c11251w, byte[] bArr, C8354n0 c8354n0) {
        this.f46920m = 3;
        this.f46921n = c11251w;
        this.f46922o = bArr;
    }
}
