package p091K4;

import android.app.TimePickerDialog;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.format.DateFormat;
import android.view.ContextThemeWrapper;
import android.webkit.WebView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.compose.p231ui.focus.C6094b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.anilili.data.model.Media;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.VerifiedProgressiveFile;
import com.anilili.data.model.WatchedFilter;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.chromium.net.UrlRequest;
import p017C.C0396I;
import p018C0.C0430d;
import p039E4.C0812O;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p057G4.C1285n;
import p058G5.AbstractC1302e;
import p059G6.C1329g;
import p066H4.C1447I;
import p066H4.C1453f;
import p070I0.C1616k0;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p085J7.AbstractC1965l;
import p100L4.AbstractC2810G;
import p100L4.C2880c2;
import p100L4.C2906j0;
import p100L4.EnumC2893g;
import p109M4.C3057n0;
import p125O4.AbstractC3265D2;
import p125O4.C3335V1;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p129P.AbstractC3489c;
import p145R.C3719g;
import p150R4.C3757A2;
import p150R4.C3855Z1;
import p152R6.AbstractC4000l;
import p166T3.C4508i;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.AbstractC4759u;
import p175U4.AbstractC4775K;
import p175U4.EnumC4779d;
import p184V4.C4907C1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p189W0.C5179E;
import p193W4.AbstractC5343e2;
import p193W4.C5274J;
import p193W4.C5318Y;
import p193W4.C5379n2;
import p195W6.AbstractC5444k;
import p219Z4.C5841y;
import p225a2.C5889m;
import p225a2.C5894r;
import p225a2.C5896t;
import p228a5.AbstractC5944M;
import p228a5.EnumC6010t;
import p236b2.C6320f;
import p236b2.C6327m;
import p236b2.C6329o;
import p236b2.C6336v;
import p247c4.C6493b;
import p247c4.C6494c;
import p247c4.C6506o;
import p247c4.C6507p;
import p247c4.C6510s;
import p248c5.C6520C;
import p248c5.C6535S;
import p256d4.C6851r;
import p257d5.AbstractC6858D;
import p257d5.C6871i;
import p264e5.C6961I0;
import p264e5.C6982b;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p271f3.AbstractC7166j;
import p273f5.AbstractC7277l1;
import p273f5.C7225R0;
import p273f5.C7272k;
import p273f5.C7283n1;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalTime;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p322k7.C9528m0;
import p340m7.C10207e;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p423w7.C11862s;
import p437y4.C12186a;
import p442z0.AbstractC12295c;

/* renamed from: K4.k2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2492k2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f8998m;

    /* renamed from: n */
    public final /* synthetic */ Object f8999n;

    /* renamed from: o */
    public final /* synthetic */ Object f9000o;

    /* renamed from: p */
    public final /* synthetic */ Object f9001p;

    public /* synthetic */ C2492k2(Object obj, Object obj2, Object obj3, int i8) {
        this.f8998m = i8;
        this.f8999n = obj;
        this.f9000o = obj2;
        this.f9001p = obj3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:203|204|(9:206|(1:208)|(1:210)(1:283)|211|212|(5:273|274|(1:280)|278|279)(6:216|(2:218|(1:220)(3:221|222|223))|271|272|222|223)|224|225|(2:227|228)(3:229|(2:230|(3:263|264|(1:269)(1:268))(5:232|(2:235|233)|236|237|(2:261|262)(2:239|(2:241|(1:257)(5:243|(2:246|244)|247|248|(2:250|(1:253)(1:252))(1:256)))(4:258|(1:260)|248|(0)(0)))))|255))|284|(1:286)(1:287)|(0)(0)|211|212|(1:214)|273|274|(1:276)|280|278|279|224|225|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0460, code lost:
    
        if ((r3 <= 0.0f ? 0.0f : p129P.AbstractC3487a.m6300D(r0.f13581b.m8386f() / r3, 0.0f, 1.0f)) > 0.0f) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x05f7, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x0591, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0592, code lost:
    
        p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0540 A[Catch: all -> 0x0524, TryCatch #4 {all -> 0x0524, blocks: (B:204:0x050a, B:206:0x051b, B:210:0x0540, B:214:0x0553, B:216:0x0560, B:218:0x0565, B:220:0x0570, B:222:0x0577, B:274:0x0596, B:276:0x05a4, B:278:0x05ae, B:284:0x0528, B:286:0x0536), top: B:203:0x050a }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05c0  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05cc  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x05f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x054d  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2, types: [C0.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        int i8;
        String str;
        Long m12395M0;
        byte[] bArr;
        char c6;
        C1329g c1329g;
        Long valueOf;
        StreamItem streamItem;
        C0911j c0911j;
        List list;
        String url;
        boolean z8;
        String str2;
        Object obj;
        Object obj2;
        boolean z9 = false;
        ?? r72 = 1;
        WebView webView = null;
        switch (this.f8998m) {
            case 0:
                return ((C2382c4) this.f8999n).f8608A.m4405c((Media) this.f9000o, null, (C2414e8) this.f9001p);
            case 1:
                return ((C2382c4) this.f8999n).f8608A.m4405c((Media) this.f9000o, (C2665w7) this.f9001p, null);
            case 2:
                Context context = (Context) this.f8999n;
                StreamItem streamItem2 = (StreamItem) this.f9000o;
                Uri uri = (Uri) this.f9001p;
                Context applicationContext = context.getApplicationContext();
                AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                String referer = streamItem2.getReferer();
                if (referer == null || AbstractC7049p.m12354c1(referer)) {
                    referer = null;
                }
                C1329g m5788S = AbstractC3265D2.m5788S(referer, "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36", streamItem2.getHeaders(), false);
                VerifiedProgressiveFile verifiedFile = streamItem2.getVerifiedFile();
                if (verifiedFile != null) {
                    c0911j = new C0911j(Long.valueOf(verifiedFile.getSize()), verifiedFile.getIndexOffset());
                    streamItem = streamItem2;
                    c1329g = m5788S;
                    i8 = 0;
                } else {
                    String url2 = streamItem2.getUrl();
                    C6494c c6494c = new C6494c();
                    c6494c.m11313a(m5788S);
                    i8 = 0;
                    C5894r c5894r = new C5894r(8000, 8000, true, c6494c);
                    Map map = Collections.EMPTY_MAP;
                    Uri parse = Uri.parse(url2);
                    AbstractC3489c.m6428H(parse, "The uri must be set.");
                    try {
                        c5894r.mo346w(new C5889m(parse, 0L, 1, null, map, 0L, 8192L, null, 0));
                        List list2 = (List) c5894r.mo344r().get("Content-Range");
                        if (list2 != null) {
                            str = (String) AbstractC1147p.m2301M0(list2);
                            if (str == null) {
                            }
                            m12395M0 = str == null ? AbstractC7056w.m12395M0(AbstractC7049p.m12373v1('/', str, str)) : null;
                            long j8 = 0;
                            if (m12395M0 != null || m12395M0.longValue() <= 0) {
                                c6 = '\b';
                                list = (List) c5894r.mo344r().get("Accept-Ranges");
                                if (list != null || (r0 = (String) AbstractC1147p.m2301M0(list)) == null) {
                                    String str3 = "unstated";
                                }
                                C0430d c0430d = new C0430d("noContentRange ranges=".concat(str3), null, 0L);
                                c5894r.close();
                                r72 = c0430d;
                            } else {
                                byte[] bArr2 = new byte[8192];
                                int i9 = 0;
                                for (int i10 = 8192; i9 < i10; i10 = 8192) {
                                    int mo343N = c5894r.mo343N(bArr2, i9, 8192 - i9);
                                    if (mo343N != -1) {
                                        i9 += mo343N;
                                    } else {
                                        byte[] copyOf = Arrays.copyOf(bArr2, i9);
                                        AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                                        c6 = '\b';
                                        C0430d c0430d2 = new C0430d("ok", copyOf, m12395M0.longValue());
                                        c5894r.close();
                                        r72 = c0430d2;
                                    }
                                }
                                byte[] copyOf2 = Arrays.copyOf(bArr2, i9);
                                AbstractC5444k.m9027g(copyOf2, "copyOf(...)");
                                c6 = '\b';
                                C0430d c0430d22 = new C0430d("ok", copyOf2, m12395M0.longValue());
                                c5894r.close();
                                r72 = c0430d22;
                            }
                            bArr = (byte[]) r72.f1532c;
                            if (bArr != null) {
                                return AbstractC5147m.m8427F("noRanges ", (String) r72.f1531b);
                            }
                            Long valueOf2 = Long.valueOf(r72.f1530a);
                            long j9 = r72.f1530a;
                            while (true) {
                                c1329g = m5788S;
                                if (j8 <= bArr.length - 8) {
                                    int i11 = (int) j8;
                                    long j10 = 0;
                                    int i12 = 0;
                                    while (i12 < 4) {
                                        j10 = (j10 << c6) | (bArr[i11 + i12] & 255);
                                        i12++;
                                        streamItem2 = streamItem2;
                                        i11 = i11;
                                    }
                                    int i13 = i11;
                                    streamItem = streamItem2;
                                    if (!new String(bArr, i13 + 4, 4, AbstractC7034a.f28353b).equals("moov")) {
                                        if (j10 == 1) {
                                            if (j8 > bArr.length - 16) {
                                                break;
                                            } else {
                                                int i14 = i13 + 8;
                                                j10 = 0;
                                                for (int i15 = 0; i15 < 8; i15++) {
                                                    j10 = (j10 << 8) | (bArr[i14 + i15] & 255);
                                                }
                                                if (j10 >= 8) {
                                                    break;
                                                } else {
                                                    j8 += j10;
                                                    if (j8 > j9) {
                                                        break;
                                                    } else {
                                                        m5788S = c1329g;
                                                        streamItem2 = streamItem;
                                                        c6 = '\b';
                                                    }
                                                }
                                            }
                                        } else {
                                            if (j10 == 0) {
                                                break;
                                            }
                                            if (j10 >= 8) {
                                            }
                                        }
                                    } else {
                                        valueOf = Long.valueOf(j8);
                                    }
                                } else {
                                    long j11 = j9 - j8;
                                    valueOf = Long.valueOf(j8);
                                    if (8 > j11 || j11 >= 33554433) {
                                        streamItem = streamItem2;
                                        break;
                                    } else {
                                        streamItem = streamItem2;
                                    }
                                }
                            }
                            c0911j = new C0911j(valueOf2, valueOf);
                        }
                        List list3 = (List) c5894r.mo344r().get("content-range");
                        str = list3 != null ? (String) AbstractC1147p.m2301M0(list3) : null;
                        if (str == null) {
                        }
                        long j82 = 0;
                        if (m12395M0 != null) {
                        }
                        c6 = '\b';
                        list = (List) c5894r.mo344r().get("Accept-Ranges");
                        if (list != null) {
                        }
                        String str32 = "unstated";
                        C0430d c0430d3 = new C0430d("noContentRange ranges=".concat(str32), null, 0L);
                        c5894r.close();
                        r72 = c0430d3;
                        bArr = (byte[]) r72.f1532c;
                        if (bArr != null) {
                        }
                    } finally {
                    }
                }
                long longValue = ((Number) c0911j.f3268m).longValue();
                Long l8 = (Long) c0911j.f3269n;
                if (l8 == null) {
                    return "noIndexFound";
                }
                long longValue2 = l8.longValue();
                if (longValue2 <= 8192) {
                    return "alreadyAtFront";
                }
                long j12 = longValue - longValue2;
                if (verifiedFile == null || (url = verifiedFile.getCacheKey()) == null) {
                    url = streamItem.getUrl();
                }
                C6336v m5909b = C3335V1.f11987a.m5909b(applicationContext);
                synchronized (m5909b) {
                    try {
                        C6329o m3221g = m5909b.f25583c.m3221g(url);
                        if (m3221g != null) {
                            z8 = m3221g.m10897c(longValue2, j12) >= j12;
                        }
                    } catch (Throwable th) {
                        th = th;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                if (z8) {
                    return "alreadyCached";
                }
                C6494c c6494c2 = new C6494c();
                c6494c2.m11313a(c1329g);
                C5179E c5179e = new C5179E(4, false);
                c5179e.m8669x(m5909b);
                new C6327m(new C6320f(m5909b, new C5894r(8000, 8000, true, c6494c2), new C5896t(), c5179e.m8662l(), i8 | 1), new C5889m(uri, 0L, 1, null, Collections.EMPTY_MAP, longValue2, j12, url, 0), null, null).m10894a();
                return "cached bytes=" + j12 + " atByte=" + longValue2 + " ofBytes=" + longValue;
            case 3:
                C0854p0 c0854p0 = (C0854p0) this.f8999n;
                if (c0854p0 == null) {
                    c0854p0 = (C0854p0) this.f9000o;
                }
                if (c0854p0 != null) {
                    C0812O c0812o = C0812O.f2913a;
                    C0812O.m1864u(c0854p0);
                }
                ((InterfaceC5040a) this.f9001p).mo15a();
                return C0900B.f3255a;
            case 4:
                if (!((Boolean) ((InterfaceC5122Z) this.f8999n).getValue()).booleanValue()) {
                    C3719g c3719g = (C3719g) this.f9000o;
                    if (c3719g.m6879a() / c3719g.f13495g.m8386f() <= 0.0f) {
                        C3757A2 c3757a2 = (C3757A2) this.f9001p;
                        float f8 = c3757a2.f13580a;
                        break;
                    }
                }
                z9 = true;
                return Boolean.valueOf(z9);
            case 5:
                ArrayList arrayList = (ArrayList) this.f8999n;
                int size = arrayList.size();
                int i16 = 0;
                while (i16 < size) {
                    Object obj3 = arrayList.get(i16);
                    i16++;
                    C3355a1 c3355a1 = C3355a1.f12085a;
                    C3355a1.f12085a.m5987n((Context) this.f9000o, ((C3356a2) obj3).f12094a, false);
                }
                ((InterfaceC5122Z) this.f9001p).setValue(C1120B.f3914m);
                return C0900B.f3255a;
            case 6:
                ((InterfaceC5040a) this.f8999n).mo15a();
                String name = ((EnumC4779d) this.f9000o).name();
                float f9 = AbstractC4775K.f18913a;
                ((InterfaceC5122Z) this.f9001p).setValue(name);
                return C0900B.f3255a;
            case 7:
                ((InterfaceC5122Z) this.f8999n).setValue(null);
                AbstractC1302e.m2728h((C5128c0) this.f9000o, 0.0f);
                ((InterfaceC5122Z) this.f9001p).setValue(null);
                return C0900B.f3255a;
            case 8:
                AbstractC7635F.m13243x((C10207e) this.f8999n, null, null, new C4907C1((C0396I) this.f9000o, (C10257p) this.f9001p, null), 3);
                return Boolean.TRUE;
            case 9:
                final Context context2 = (Context) this.f8999n;
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context2, R.style.Theme_FrogManga_Reminder);
                final C5318Y c5318y = (C5318Y) this.f9000o;
                final InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f9001p;
                new TimePickerDialog(contextThemeWrapper, new TimePickerDialog.OnTimeSetListener() { // from class: W4.Q0
                    @Override // android.app.TimePickerDialog.OnTimeSetListener
                    public final void onTimeSet(TimePicker timePicker, int i17, int i18) {
                        C5318Y c5318y2 = C5318Y.this;
                        long epochMilli = c5318y2.m8810b().mo14121z(LocalTime.m14144of(i17, i18)).mo14138p(ZoneId.systemDefault()).toInstant().toEpochMilli();
                        long currentTimeMillis = System.currentTimeMillis();
                        Context context3 = context2;
                        if (epochMilli <= currentTimeMillis) {
                            Toast.makeText(context3, "Choose a time later than now.", 1).show();
                        } else {
                            C5417y.f22035a.m8881b(context3, c5318y2, epochMilli);
                            interfaceC5122Z.setValue(null);
                        }
                    }
                }, 9, 0, DateFormat.is24HourFormat(context2)).show();
                return C0900B.f3255a;
            case 10:
                ((C5274J) this.f8999n).m8800n((C5379n2) this.f9000o);
                int i17 = AbstractC5343e2.f21676c;
                C5130d0 c5130d0 = (C5130d0) this.f9001p;
                AbstractC5343e2.m8830o(c5130d0, c5130d0.m8389f() + 1);
                return C0900B.f3255a;
            case 11:
                C1285n m4104F = AbstractC1965l.m4104F((String) ((InterfaceC5122Z) this.f8999n).getValue());
                if (m4104F != null) {
                    ((C5841y) this.f9000o).m9623h(m4104F, (String) this.f9001p);
                }
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5944M.m9843d((InterfaceC5122Z) this.f9000o, false);
                WebView webView2 = (WebView) ((InterfaceC5122Z) this.f9001p).getValue();
                if (webView2 != null && webView2.isAttachedToWindow()) {
                    webView = webView2;
                }
                C3057n0 c3057n0 = C3057n0.f11008a;
                if (webView == null || (str2 = webView.getUrl()) == null) {
                    str2 = (String) this.f8999n;
                }
                C3057n0.m5402f(c3057n0, "auth", "oauth.challenge_manual_retry", AbstractC10303E.m16471y("host", AbstractC5944M.m9844e(str2)), 8);
                if (webView != null) {
                    webView.reload();
                }
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((InterfaceC5040a) this.f8999n).mo15a();
                ((InterfaceC5042c) this.f9000o).mo350c((EnumC6010t) this.f9001p);
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((InterfaceC5040a) this.f8999n).mo15a();
                ((InterfaceC5042c) this.f9000o).mo350c(((C3855Z1) this.f9001p).f14023a);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                ((InterfaceC5122Z) this.f9001p).setValue(Boolean.FALSE);
                C1447I c1447i = C1447I.f5064a;
                String str4 = ((C1453f) this.f8999n).f5078a;
                AbstractC5444k.m9028h(str4, "id");
                if (!str4.equals(C1447I.f5072i.getValue())) {
                    C9528m0 c9528m0 = C1447I.f5070g;
                    Iterable iterable = (Iterable) c9528m0.getValue();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj4 : iterable) {
                        if (!AbstractC5444k.m9023c(((C1453f) obj4).f5078a, str4)) {
                            arrayList2.add(obj4);
                        }
                    }
                    c9528m0.m15773k(null, arrayList2);
                    C1447I.m3146h();
                    AbstractC4000l.m7145v0(C1447I.m3147i(str4));
                    C3057n0.f11008a.m5415e("Profiles deleted id=".concat(str4));
                }
                ((InterfaceC5040a) this.f9000o).mo15a();
                return C0900B.f3255a;
            case 16:
                return AbstractC7635F.m13243x((C10207e) this.f8999n, null, null, new C6520C((C6535S) this.f9000o, (InterfaceC5040a) this.f9001p, null), 3);
            case 17:
                C6851r c6851r = (C6851r) this.f8999n;
                c6851r.getClass();
                UUID uuid = (UUID) this.f9000o;
                String uuid2 = uuid.toString();
                C4521v m7575e = C4521v.m7575e();
                StringBuilder sb = new StringBuilder("Updating progress for ");
                sb.append(uuid);
                sb.append(" (");
                C4508i c4508i = (C4508i) this.f9001p;
                sb.append(c4508i);
                sb.append(")");
                String sb2 = sb.toString();
                String str5 = C6851r.f27402c;
                m7575e.m7577a(str5, sb2);
                WorkDatabase workDatabase = c6851r.f27403a;
                workDatabase.m10813c();
                try {
                    C6510s m11448j = workDatabase.mo10831v().m11448j(uuid2);
                    if (m11448j == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (m11448j.f26275b == EnumC4493I.f17390n) {
                        C6506o c6506o = new C6506o(uuid2, c4508i);
                        C6507p mo10830u = workDatabase.mo10830u();
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mo10830u.f26249a;
                        workDatabase_Impl.m10812b();
                        workDatabase_Impl.m10813c();
                        try {
                            ((C6493b) mo10830u.f26250b).m11312f(c6506o);
                            workDatabase_Impl.m10827q();
                            workDatabase_Impl.m10821k();
                        } catch (Throwable th3) {
                            workDatabase_Impl.m10821k();
                            throw th3;
                        }
                    } else {
                        C4521v.m7575e().m7582h(str5, "Ignoring setProgressAsync(...). WorkSpec (" + uuid2 + ") is not in a RUNNING state.");
                    }
                    workDatabase.m10827q();
                    return null;
                } finally {
                    try {
                        C4521v.m7575e().m7580d(str5, "Error updating Worker progress", th);
                        throw th;
                    } finally {
                        workDatabase.m10821k();
                    }
                }
            case 18:
                C1616k0 c1616k0 = (C1616k0) this.f8999n;
                C6871i c6871i = (C6871i) this.f9000o;
                Object obj5 = C0900B.f3255a;
                try {
                    c1616k0.m3549a(c6871i.f27520k);
                    obj = obj5;
                } catch (Throwable th4) {
                    obj = AbstractC4759u.m7903z(th4);
                }
                DateTimeFormatter dateTimeFormatter = AbstractC6858D.f27440a;
                ((InterfaceC5122Z) this.f9001p).setValue(Boolean.valueOf(obj instanceof C0913l));
                return obj5;
            case 19:
                ((InterfaceC5040a) this.f8999n).mo15a();
                ((InterfaceC5042c) this.f9000o).mo350c(((C6982b) this.f9001p).f28045a);
                return C0900B.f3255a;
            case 20:
                ((InterfaceC5040a) this.f8999n).mo15a();
                ((C6961I0) this.f9000o).m12246A(((C6982b) this.f9001p).f28045a);
                return C0900B.f3255a;
            case 21:
                ((InterfaceC5040a) this.f8999n).mo15a();
                ((C6961I0) this.f9000o).m12274y((WatchedFilter) this.f9001p);
                return C0900B.f3255a;
            case 22:
                InterfaceC1599e1 interfaceC1599e1 = (InterfaceC1599e1) this.f8999n;
                if (interfaceC1599e1 != null) {
                    ((C1655x0) interfaceC1599e1).m3563a();
                }
                AbstractC7166j.m12510d((InterfaceC10248g) this.f9000o);
                ((InterfaceC5040a) this.f9001p).mo15a();
                return C0900B.f3255a;
            case 23:
                C10257p c10257p = (C10257p) this.f9001p;
                Object obj6 = C0900B.f3255a;
                ((C6961I0) this.f8999n).m12259j();
                try {
                    c10257p.m16366b();
                    obj2 = obj6;
                } catch (Throwable th5) {
                    obj2 = AbstractC4759u.m7903z(th5);
                }
                if (obj2 instanceof C0913l) {
                    ((C6094b) ((InterfaceC10248g) this.f9000o)).m10262d(4);
                }
                return obj6;
            case 24:
                C2880c2 c2880c2 = C2880c2.f10210a;
                C12186a c12186a = (C12186a) this.f8999n;
                C7272k c7272k = (C7272k) this.f9000o;
                String str6 = c12186a.f51427a;
                AbstractC5444k.m9028h(str6, "url");
                C9528m0 c9528m02 = C2880c2.f10306q1;
                c9528m02.getClass();
                c9528m02.m15773k(null, str6);
                C9528m0 c9528m03 = C2880c2.f10316s1;
                String str7 = c7272k.f29559b;
                c9528m03.m15772i(str7);
                C9528m0 c9528m04 = C2880c2.f10296o1;
                EnumC2893g enumC2893g = EnumC2893g.f10410r;
                c9528m04.getClass();
                c9528m04.m15773k(null, enumC2893g);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2906j0(str6, str7, null), 3);
                ((InterfaceC5040a) this.f9001p).mo15a();
                return C0900B.f3255a;
            case 25:
                long elapsedRealtime = SystemClock.elapsedRealtime();
                C5132e0 c5132e0 = (C5132e0) this.f8999n;
                long m8391f = elapsedRealtime - c5132e0.m8391f();
                C5130d0 c5130d02 = (C5130d0) this.f9000o;
                c5130d02.m8390g(m8391f <= 1200 ? 1 + c5130d02.m8389f() : 1);
                c5132e0.m8392g(elapsedRealtime);
                if (c5130d02.m8389f() >= 3) {
                    ((InterfaceC5122Z) this.f9001p).setValue(Boolean.TRUE);
                    c5130d02.m8390g(0);
                }
                return C0900B.f3255a;
            case 26:
                ((InterfaceC5042c) this.f8999n).mo350c(AbstractC1130L.m2241T((Set) this.f9000o, (List) this.f9001p));
                return C0900B.f3255a;
            case 27:
                List list4 = AbstractC7277l1.f29576a;
                ((InterfaceC5044e) this.f8999n).mo3i((String) ((InterfaceC5122Z) this.f9000o).getValue(), (String) ((InterfaceC5122Z) this.f9001p).getValue());
                return C0900B.f3255a;
            case 28:
                List list5 = AbstractC7277l1.f29576a;
                ((C5136g0) this.f9000o).setValue(Boolean.FALSE);
                AbstractC7635F.m13243x((InterfaceC7631D) this.f8999n, null, null, new C7225R0((C5136g0) this.f9001p, null), 3);
                return C0900B.f3255a;
            default:
                C11862s c11862s = AbstractC2810G.f9923a;
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f9001p;
                AbstractC2810G.m5124c((String) interfaceC5122Z2.getValue());
                interfaceC5122Z2.setValue("");
                ((InterfaceC5042c) this.f8999n).mo350c((C7283n1) this.f9000o);
                return C0900B.f3255a;
        }
    }
}
