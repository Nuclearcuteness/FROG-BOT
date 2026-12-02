package p091K4;

import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import com.anilili.data.model.Media;
import com.anilili.data.model.SubtitleItem;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0917p;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1119A;
import p050F6.C1127I;
import p050F6.C1157z;
import p129P.AbstractC3488b;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p221Z6.AbstractC5851d;
import p221Z6.C5850c;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11862s;
import p423w7.C11866w;
import p423w7.C11869z;
import p449z7.AbstractC12474H;
import p449z7.AbstractC12477K;
import p449z7.C12468B;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;
import p449z7.C12481b;

/* renamed from: K4.kb */
/* loaded from: classes3.dex */
public final class C2501kb {

    /* renamed from: i */
    public static final C12468B f9031i;

    /* renamed from: a */
    public final C12470D f9032a;

    /* renamed from: b */
    public final C11862s f9033b;

    /* renamed from: c */
    public final SharedPreferences f9034c;

    /* renamed from: g */
    public volatile C2459hb f9038g;

    /* renamed from: d */
    public final ConcurrentHashMap f9035d = new ConcurrentHashMap();

    /* renamed from: e */
    public final ConcurrentHashMap f9036e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f9037f = new ConcurrentHashMap();

    /* renamed from: h */
    public final Object f9039h = new Object();

    static {
        Pattern pattern = C12468B.f52508d;
        f9031i = AbstractC12474H.m19727g("application/json; charset=UTF-8");
    }

    public C2501kb(MiruroApp miruroApp, C12470D c12470d, C11862s c11862s) {
        this.f9032a = c12470d;
        this.f9033b = c11862s;
        this.f9034c = miruroApp.getApplicationContext().getSharedPreferences("rift_session", 0);
    }

    /* renamed from: b */
    public static /* synthetic */ C11869z m4721b(C2501kb c2501kb, String str, C11869z c11869z, int i8) {
        String str2 = (i8 & 2) != 0 ? "GET" : "POST";
        if ((i8 & 4) != 0) {
            c11869z = null;
        }
        return c2501kb.m4723a(str, str2, c11869z, 0);
    }

    /* renamed from: h */
    public static Map m4722h(String str, String str2, String str3) {
        C0911j c0911j = new C0911j("x-device-os-id", AbstractC7049p.m12354c1(str3) ? "AP2A.240805.015" : str3);
        C0911j c0911j2 = new C0911j("user-agent", "Dart/3.10 (dart:io)");
        C0911j c0911j3 = new C0911j("x-device-release-version", "99.0.0");
        C0911j c0911j4 = new C0911j("x-firebase-app-check", "null");
        C0911j c0911j5 = new C0911j("authorization", "Bearer null");
        C0911j c0911j6 = new C0911j("content-type", "application/json; charset=UTF-8");
        C0911j c0911j7 = new C0911j("x-installation-source", "IS_INSTALLED_FROM_PLAY_PACKAGE_INSTALLER");
        C0911j c0911j8 = new C0911j("accept", "application/json");
        C0911j c0911j9 = new C0911j("x-firebase-id", str);
        C0911j c0911j10 = new C0911j("x-device-id", str2);
        C5850c c5850c = C2473ib.f8947a;
        String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US).format(new Date());
        C2473ib.f8947a.getClass();
        return AbstractC1125G.m2226e0(c0911j, c0911j2, c0911j3, c0911j4, c0911j5, c0911j6, c0911j7, c0911j8, c0911j9, c0911j10, new C0911j("x-device-timezone", AbstractC5147m.m8428G(format, ".", AbstractC7049p.m12361j1(6, String.valueOf(AbstractC5851d.f23062n.mo9637d(0, 999999))))), new C0911j("x-device-language", "ar"), new C0911j("x-platform", "Mobile"), new C0911j("x-os", "android"));
    }

    /* renamed from: a */
    public final C11869z m4723a(String str, String str2, C11869z c11869z, int i8) {
        Throwable th;
        synchronized (this.f9039h) {
            try {
                C2459hb c2459hb = this.f9038g;
                Boolean bool = null;
                C2459hb c2459hb2 = null;
                if (c2459hb == null) {
                    String string = this.f9034c.getString("fid", null);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    String string2 = this.f9034c.getString("firebaseToken", null);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str4 = string2;
                    String string3 = this.f9034c.getString("gateway", null);
                    if (string3 == null) {
                        string3 = "";
                    }
                    String str5 = string3;
                    String string4 = this.f9034c.getString("deviceId", null);
                    if (string4 == null) {
                        string4 = "";
                    }
                    String str6 = string4;
                    String string5 = this.f9034c.getString("buildId", null);
                    if (string5 == null) {
                        string5 = "";
                    }
                    C2459hb c2459hb3 = new C2459hb(str3, str4, str5, str6, string5);
                    try {
                        if (AbstractC7049p.m12354c1(str3) || AbstractC7049p.m12354c1(str5) || AbstractC7049p.m12354c1(str6)) {
                            c2459hb = m4724c();
                            this.f9038g = c2459hb;
                        } else {
                            this.f9038g = c2459hb3;
                            c2459hb = c2459hb3;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                boolean z8 = false;
                C11869z m4728g = m4728g(AbstractC7056w.m12391I0(str, "http", false) ? str : c2459hb.f8906c.concat(str), str2, c11869z, m4722h(c2459hb.f8904a, c2459hb.f8907d, c2459hb.f8908e), null);
                String m6807n = m4728g != null ? AbstractC3656a.m6807n("errorCode", m4728g) : null;
                if (m4728g != null && m6807n == null) {
                    return m4728g;
                }
                if (i8 == 0) {
                    if (!AbstractC5444k.m9023c(m6807n, "HTTP_429")) {
                        if (AbstractC5444k.m9023c(m6807n, "DEVICE_SUSPENDED")) {
                            try {
                                c2459hb2 = m4731k();
                            } catch (SocketTimeoutException | Exception unused) {
                            } catch (InterruptedIOException e3) {
                                throw e3;
                            } catch (InterruptedException e8) {
                                throw e8;
                            }
                            if (c2459hb2 != null) {
                                z8 = true;
                            }
                        } else {
                            try {
                                bool = Boolean.valueOf(m4732l());
                            } catch (InterruptedException e9) {
                                throw e9;
                            } catch (SocketTimeoutException | Exception unused2) {
                            } catch (InterruptedIOException e10) {
                                throw e10;
                            }
                            if (bool != null) {
                                z8 = bool.booleanValue();
                            }
                        }
                    }
                    if (z8) {
                        return m4723a(str, str2, c11869z, i8 + 1);
                    }
                }
                if (m6807n == null) {
                    m6807n = "no response";
                }
                throw new IllegalStateException(("Rift failed " + str + " (" + m6807n + ")").toString());
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* renamed from: c */
    public final C2459hb m4724c() {
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "fid", "");
        AbstractC10108l.m16139r0(c11837a, "appId", "1:536921039715:android:78825c96b74de921b8e956");
        AbstractC10108l.m16139r0(c11837a, "authVersion", "FIS_v2");
        AbstractC10108l.m16139r0(c11837a, "sdkVersion", "a:19.1.0");
        C11869z m4728g = m4728g("https://firebaseinstallations.googleapis.com/v1/projects/anime-rift-4142e/installations", "POST", c11837a.m19033a(), AbstractC1125G.m2226e0(new C0911j("X-Android-Package", "com.riftapps.animerift"), new C0911j("X-Android-Cert", "AF40CE82A52AA4107F311D8B9727D01C8D02250B"), new C0911j("x-goog-api-key", "AIzaSyBiLkiGEm7ruugny3tDFHEZvqli8yv1k7I"), new C0911j("x-firebase-client", "H4sIAAAAAAAA_6tWykhNLCpJSk0sKVayio7VUSpLLSrOzM9TslIyUqoFAFyivEQfAAAA"), new C0911j("Accept", "application/json"), new C0911j("Cache-Control", "no-cache")), "Dalvik/2.1.0 (Linux; U; Android 14; Pixel 8 Pro Build/AP2A.240805.015)");
        if (m4728g == null) {
            throw new IllegalStateException("Rift: Firebase returned nothing for the installation");
        }
        String m6807n = AbstractC3656a.m6807n("fid", m4728g);
        String str = m6807n == null ? "" : m6807n;
        C11869z m6806m = AbstractC3656a.m6806m("authToken", m4728g);
        String m6807n2 = m6806m != null ? AbstractC3656a.m6807n("token", m6806m) : null;
        String str2 = m6807n2 == null ? "" : m6807n2;
        if (str.length() == 0 || str2.length() == 0) {
            String m6807n3 = AbstractC3656a.m6807n("errorCode", m4728g);
            if (m6807n3 == null) {
                m6807n3 = "no error code";
            }
            throw new IllegalStateException(AbstractC5147m.m8443n("Rift: Firebase returned no installation (", m6807n3, ")").toString());
        }
        String m4733m = m4733m(str, str2);
        if (m4733m == null) {
            m4733m = "https://gateway.embrassme.top/api/v4";
        }
        String str3 = m4733m;
        C0917p c0917p = (C0917p) AbstractC1147p.m2319e1(C2473ib.f8949c, AbstractC5851d.f23061m);
        String str4 = (String) c0917p.f3278m;
        String str5 = (String) c0917p.f3279n;
        String str6 = (String) c0917p.f3280o;
        C2473ib.f8947a.getClass();
        String m513n = AbstractC0203L.m513n("AP2A.240805.", AbstractC5851d.f23062n.mo9637d(100000, 999999), ".015");
        String uuid = UUID.randomUUID().toString();
        AbstractC5444k.m9027g(uuid, "toString(...)");
        String m12332D1 = AbstractC7049p.m12332D1(8, uuid);
        C11837A c11837a2 = new C11837A();
        AbstractC10108l.m16139r0(c11837a2, "model", str6);
        AbstractC10108l.m16139r0(c11837a2, "brand", str4);
        AbstractC10108l.m16139r0(c11837a2, "manufacturer", str5);
        AbstractC10108l.m16139r0(c11837a2, "device", str4);
        AbstractC10108l.m16139r0(c11837a2, "hardware", "qcom");
        AbstractC10108l.m16139r0(c11837a2, "product", str4);
        AbstractC10108l.m16139r0(c11837a2, "androidVersion", "14");
        AbstractC10108l.m16138q0(c11837a2, "sdkInt", 34);
        AbstractC10108l.m16139r0(c11837a2, "securityPatch", "2025-01-01");
        AbstractC10108l.m16137p0(c11837a2, "isPhysicalDevice", Boolean.TRUE);
        c11837a2.m19034b("supportedAbis", new C11849f(AbstractC4759u.m7871M(AbstractC11858o.m19045b("arm64-v8a"))));
        AbstractC10108l.m16139r0(c11837a2, "tags", "release-keys");
        AbstractC10108l.m16139r0(c11837a2, "type", "user");
        AbstractC10108l.m16139r0(c11837a2, "buildId", m513n);
        AbstractC10108l.m16139r0(c11837a2, "host", "build-server-".concat(m12332D1));
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        AbstractC0203L.m525z(sb, "/", str6, "/", str4);
        AbstractC0203L.m525z(sb, ":14/", m513n, "/V.1e9a_", m12332D1);
        sb.append(":user/release-keys");
        AbstractC10108l.m16139r0(c11837a2, "fingerprint", sb.toString());
        String c11869z = c11837a2.m19033a().toString();
        C6434f c6434f = new C6434f(1, 80, 1);
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
        C6433e it = c6434f.iterator();
        while (it.f25940o) {
            it.mo2221a();
            C5850c c5850c = AbstractC5851d.f23061m;
            arrayList.add(Character.valueOf("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(AbstractC5851d.f23062n.mo9635c(62))));
        }
        String m8428G = AbstractC5147m.m8428G(str, ":", AbstractC5147m.m8427F("APA91b", AbstractC1147p.m2306R0(arrayList, "", null, null, 0, null, null, 62)));
        C11837A c11837a3 = new C11837A();
        AbstractC10108l.m16139r0(c11837a3, "deviceId", m8428G);
        AbstractC10108l.m16139r0(c11837a3, "current_app_version", "99.0.0");
        AbstractC10108l.m16139r0(c11837a3, "device_os", "android");
        AbstractC10108l.m16139r0(c11837a3, "device_environment", "production");
        AbstractC10108l.m16139r0(c11837a3, "device_info", c11869z);
        AbstractC10108l.m16139r0(c11837a3, "install_source", "IS_INSTALLED_FROM_PLAY_PACKAGE_INSTALLER");
        AbstractC10108l.m16139r0(c11837a3, "deviceOsId", m513n);
        AbstractC10108l.m16139r0(c11837a3, "firebaseInstallationId", str);
        c11837a3.m19034b("apn_token", C11866w.INSTANCE);
        AbstractC10108l.m16138q0(c11837a3, "install_mode", 2);
        C11869z m4728g2 = m4728g(str3.concat("/auth/register/device"), "POST", c11837a3.m19033a(), m4722h(str, m8428G, m513n), null);
        if (m4728g2 == null) {
            throw new IllegalStateException("Rift: device registration returned nothing");
        }
        String m6807n4 = AbstractC3656a.m6807n("errorCode", m4728g2);
        if (m6807n4 != null) {
            throw new IllegalStateException(("Rift: device registration refused (" + m6807n4 + ")").toString());
        }
        String m6807n5 = AbstractC3656a.m6807n("sessionKey", m4728g2);
        if (m6807n5 == null || AbstractC7049p.m12354c1(m6807n5)) {
            throw new IllegalStateException("Rift: device registration returned no session");
        }
        C2459hb c2459hb = new C2459hb(str, str2, str3, m8428G, m513n);
        this.f9034c.edit().putString("fid", str).putString("firebaseToken", str2).putString("gateway", str3).putString("deviceId", m8428G).putString("buildId", m513n).apply();
        return c2459hb;
    }

    /* renamed from: d */
    public final String m4725d(String str, String str2) {
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "episodeId", str);
        AbstractC10108l.m16139r0(c11837a, "hostId", str2);
        AbstractC10108l.m16137p0(c11837a, "is_download", Boolean.FALSE);
        AbstractC10108l.m16139r0(c11837a, "event_name", "play_episode_unlocked");
        String m6807n = AbstractC3656a.m6807n("sessionId", m4721b(this, "/library/episode/source/can_play", c11837a.m19033a(), 8));
        return m6807n == null ? "" : m6807n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v5, types: [com.anilili.data.model.SubtitleItem] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2431fb m4726e(String str, String str2, String str3) {
        String str4;
        Map map;
        C0911j c0911j;
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "id", str);
        AbstractC10108l.m16139r0(c11837a, "quality", str2);
        AbstractC10108l.m16139r0(c11837a, "with_internal_player", "1");
        AbstractC10108l.m16139r0(c11837a, "sessionId", str3);
        C11869z m4721b = m4721b(this, "/library/episode/source/direct_link", c11837a.m19033a(), 8);
        C5850c c5850c = C2473ib.f8947a;
        C0163k c0163k = new C0163k(m4721b, 6, this);
        AbstractC5444k.m9028h(m4721b, "root");
        Iterable m6801h = AbstractC3656a.m6801h("tracks", m4721b);
        if (m6801h == null) {
            m6801h = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = m6801h.iterator();
        while (true) {
            str4 = null;
            if (!it.hasNext()) {
                break;
            }
            AbstractC11857n abstractC11857n = (AbstractC11857n) it.next();
            C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z != null) {
                String m6807n = AbstractC3656a.m6807n("file", c11869z);
                if (m6807n == null) {
                    m6807n = AbstractC3656a.m6807n("url", c11869z);
                }
                if (m6807n != null) {
                    String str5 = !AbstractC7049p.m12354c1(m6807n) ? m6807n : null;
                    if (str5 != null) {
                        String m6807n2 = AbstractC3656a.m6807n("label", c11869z);
                        if (m6807n2 == null && (m6807n2 = AbstractC3656a.m6807n("language", c11869z)) == null) {
                            m6807n2 = "Arabic";
                        }
                        String str6 = m6807n2;
                        String str7 = "ar";
                        if (!AbstractC7056w.m12391I0(str6, "ar", true) && !AbstractC7049p.m12340O0(str6, "arabic", true)) {
                            str7 = "en";
                            if (!AbstractC7056w.m12391I0(str6, "en", true) && !AbstractC7049p.m12340O0(str6, "english", true)) {
                                str7 = "it";
                                if (!AbstractC7056w.m12391I0(str6, "it", true) && !AbstractC7049p.m12340O0(str6, "italian", true)) {
                                    str7 = "fr";
                                    if (!AbstractC7056w.m12391I0(str6, "fr", true) && !AbstractC7049p.m12340O0(str6, "french", true)) {
                                        str7 = "und";
                                    }
                                }
                            }
                        }
                        str4 = new SubtitleItem(str5, str6, str7, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
                    }
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            if (hashSet.add(((SubtitleItem) obj).getUrl())) {
                arrayList2.add(obj);
            }
        }
        C11869z m6806m = AbstractC3656a.m6806m("http_headers", m4721b);
        if (m6806m != null) {
            Set<String> keySet = m6806m.f50184m.keySet();
            ArrayList arrayList3 = new ArrayList();
            for (String str8 : keySet) {
                String m6807n3 = AbstractC3656a.m6807n(str8, m6806m);
                if (m6807n3 != null) {
                    if (AbstractC7049p.m12354c1(m6807n3)) {
                        m6807n3 = null;
                    }
                    if (m6807n3 != null) {
                        c0911j = new C0911j(str8, m6807n3);
                        if (c0911j == null) {
                            arrayList3.add(c0911j);
                        }
                    }
                }
                c0911j = null;
                if (c0911j == null) {
                }
            }
            map = AbstractC1125G.m2232k0(arrayList3);
        } else {
            map = null;
        }
        if (map == null) {
            map = C1119A.f3913m;
        }
        Object obj2 = m4721b.get("url_response");
        AbstractC11841E abstractC11841E = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
        Boolean m19047d = abstractC11841E != null ? AbstractC11858o.m19047d(abstractC11841E) : null;
        Boolean bool = Boolean.TRUE;
        if (AbstractC5444k.m9023c(m19047d, bool)) {
            str4 = AbstractC3656a.m6807n("videoUrl", m4721b);
        } else {
            Object obj3 = m4721b.get("ticket_response");
            AbstractC11841E abstractC11841E2 = obj3 instanceof AbstractC11841E ? (AbstractC11841E) obj3 : null;
            if (AbstractC5444k.m9023c(abstractC11841E2 != null ? AbstractC11858o.m19047d(abstractC11841E2) : null, bool)) {
                str4 = (String) c0163k.mo350c(m4721b);
            }
        }
        return new C2431fb(str4, arrayList2, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052 A[SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List m4727f(String str) {
        String m6807n;
        Integer m6803j;
        C2403db c2403db;
        ConcurrentHashMap concurrentHashMap = this.f9036e;
        C0911j c0911j = (C0911j) concurrentHashMap.get(str);
        if (c0911j != null) {
            if (System.currentTimeMillis() - ((Number) c0911j.f3268m).longValue() >= 1800000) {
                c0911j = null;
            }
            if (c0911j != null) {
                return (List) c0911j.f3269n;
            }
        }
        C11869z m4721b = m4721b(this, AbstractC5147m.m8443n("/library/episodes/", str, "?sort_by_latest=1&with_arcs=true&with_favorites=true"), null, 14);
        C5850c c5850c = C2473ib.f8947a;
        AbstractC5444k.m9028h(m4721b, "root");
        Iterable<AbstractC11857n> m6801h = AbstractC3656a.m6801h("items", m4721b);
        if (m6801h == null) {
            m6801h = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : m6801h) {
            C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z != null && (m6807n = AbstractC3656a.m6807n("_id", c11869z)) != null) {
                if (AbstractC7049p.m12354c1(m6807n)) {
                    m6807n = null;
                }
                if (m6807n != null && (m6803j = AbstractC3656a.m6803j("episode_number", c11869z)) != null) {
                    if (m6803j.intValue() <= 0) {
                        m6803j = null;
                    }
                    if (m6803j != null) {
                        int intValue = m6803j.intValue();
                        C5850c c5850c2 = C2473ib.f8947a;
                        c2403db = new C2403db(m6807n, intValue, C2473ib.m4690d(AbstractC3656a.m6806m("intro", c11869z)), C2473ib.m4690d(AbstractC3656a.m6806m("outro", c11869z)));
                        if (c2403db == null) {
                            arrayList.add(c2403db);
                        }
                    }
                }
            }
            c2403db = null;
            if (c2403db == null) {
            }
        }
        List m2324j1 = AbstractC1147p.m2324j1(arrayList, new C2228Qa(1));
        concurrentHashMap.put(str, new C0911j(Long.valueOf(System.currentTimeMillis()), m2324j1));
        return m2324j1;
    }

    /* renamed from: g */
    public final C11869z m4728g(String str, String str2, C11869z c11869z, Map map, String str3) {
        String str4;
        Object m7903z;
        try {
            try {
                C12472F c12472f = new C12472F();
                c12472f.m19719i(str);
                for (Map.Entry entry : map.entrySet()) {
                    c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
                }
                if (str3 != null) {
                    c12472f.m19715e("User-Agent", str3);
                }
                if (AbstractC5444k.m9023c(str2, "GET")) {
                    c12472f.m19714d();
                } else {
                    if (c11869z == null || (str4 = c11869z.toString()) == null) {
                        str4 = "{}";
                    }
                    c12472f.m19717g(str2, C12481b.m19748d(str4, f9031i));
                }
                C12476J m2010f = this.f9032a.m19710b(c12472f.m19712b()).m2010f();
                try {
                    AbstractC12477K abstractC12477K = m2010f.f52606s;
                    String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    if (m19744m == null) {
                        m19744m = "";
                    }
                    try {
                        Object m19040d = this.f9033b.m19040d(m19744m);
                        m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C11869z c11869z2 = (C11869z) m7903z;
                    if (c11869z2 == null || (!m2010f.m19739e() && c11869z2.get("errorCode") == null)) {
                        c11869z2 = new C11869z(AbstractC1125G.m2225d0(new C0911j("errorCode", AbstractC11858o.m19045b("HTTP_" + m2010f.f52603p))));
                    }
                    m2010f.close();
                    return c11869z2;
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        AbstractC3488b.m6408s(m2010f, th2);
                        throw th3;
                    }
                }
            } catch (SocketTimeoutException | Exception unused) {
                return null;
            }
        } catch (InterruptedIOException e3) {
            throw e3;
        } catch (InterruptedException e8) {
            throw e8;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C11869z m4729i(String str) {
        Object m7903z;
        try {
            try {
                C12470D c12470d = this.f9032a;
                C12472F c12472f = new C12472F();
                c12472f.m19719i(str);
                c12472f.m19714d();
                C12476J m2010f = c12470d.m19710b(c12472f.m19712b()).m2010f();
                try {
                    try {
                        C11862s c11862s = this.f9033b;
                        AbstractC12477K abstractC12477K = m2010f.f52606s;
                        String m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                        if (m19744m == null) {
                            m19744m = "";
                        }
                        Object m19040d = c11862s.m19040d(m19744m);
                        m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                    } finally {
                        if (m7903z instanceof C0913l) {
                        }
                        C11869z c11869z = (C11869z) m7903z;
                        m2010f.close();
                        return c11869z;
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    C11869z c11869z2 = (C11869z) m7903z;
                    m2010f.close();
                    return c11869z2;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3488b.m6408s(m2010f, th);
                    }
                }
            } catch (SocketTimeoutException | Exception unused) {
                return null;
            }
        } catch (InterruptedIOException e3) {
            throw e3;
        } catch (InterruptedException e8) {
            throw e8;
        }
    }

    /* renamed from: j */
    public final C11869z m4730j(String str, C2403db c2403db) {
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "animeId", str);
        AbstractC10108l.m16139r0(c11837a, "episodeId", c2403db.f8707a);
        AbstractC10108l.m16138q0(c11837a, "episode_number", Integer.valueOf(c2403db.f8708b));
        return m4721b(this, "/library/episode/sources", c11837a.m19033a(), 8);
    }

    /* renamed from: k */
    public final C2459hb m4731k() {
        C2459hb m4724c;
        synchronized (this.f9039h) {
            this.f9034c.edit().remove("fid").remove("firebaseToken").remove("gateway").remove("deviceId").remove("buildId").apply();
            this.f9038g = null;
            m4724c = m4724c();
            this.f9038g = m4724c;
        }
        return m4724c;
    }

    /* renamed from: l */
    public final boolean m4732l() {
        synchronized (this.f9039h) {
            C2459hb c2459hb = this.f9038g;
            if (c2459hb == null) {
                return false;
            }
            String str = null;
            try {
                try {
                    str = m4733m(c2459hb.f8904a, c2459hb.f8905b);
                } catch (InterruptedIOException e3) {
                    throw e3;
                }
            } catch (InterruptedException e8) {
                throw e8;
            } catch (SocketTimeoutException | Exception unused) {
            }
            String str2 = str;
            if (str2 != null && !AbstractC7049p.m12354c1(str2) && !str2.equals(c2459hb.f8906c)) {
                this.f9034c.edit().putString("gateway", str2).apply();
                String str3 = c2459hb.f8904a;
                String str4 = c2459hb.f8905b;
                String str5 = c2459hb.f8907d;
                String str6 = c2459hb.f8908e;
                AbstractC5444k.m9028h(str5, "deviceId");
                this.f9038g = new C2459hb(str3, str4, str2, str5, str6);
                return true;
            }
            return false;
        }
    }

    /* renamed from: m */
    public final String m4733m(String str, String str2) {
        C11869z m6806m;
        String m6807n;
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "appVersion", "99.0.0");
        AbstractC10108l.m16139r0(c11837a, "appInstanceIdToken", str2);
        AbstractC10108l.m16139r0(c11837a, "appBuild", "68");
        AbstractC10108l.m16139r0(c11837a, "appInstanceId", str);
        c11837a.m19034b("analyticsUserProperties", new C11869z(new LinkedHashMap()));
        AbstractC10108l.m16139r0(c11837a, "appId", "1:536921039715:android:78825c96b74de921b8e956");
        AbstractC10108l.m16139r0(c11837a, "platformVersion", "34");
        AbstractC10108l.m16139r0(c11837a, "sdkVersion", "23.0.1");
        AbstractC10108l.m16139r0(c11837a, "packageName", "com.riftapps.animerift");
        C11869z m4728g = m4728g("https://firebaseremoteconfig.googleapis.com/v1/projects/536921039715/namespaces/firebase:fetch", "POST", c11837a.m19033a(), AbstractC1125G.m2226e0(new C0911j("X-Goog-Api-Key", "AIzaSyBiLkiGEm7ruugny3tDFHEZvqli8yv1k7I"), new C0911j("X-Android-Package", "com.riftapps.animerift"), new C0911j("X-Android-Cert", "AF40CE82A52AA4107F311D8B9727D01C8D02250B"), new C0911j("X-Goog-Firebase-Installations-Auth", str2), new C0911j("Accept", "application/json")), "Dalvik/2.1.0 (Linux; U; Android 14; Pixel 8 Pro Build/AP2A.240805.015)");
        if (m4728g == null || (m6806m = AbstractC3656a.m6806m("entries", m4728g)) == null || (m6807n = AbstractC3656a.m6807n("anime_rift_android_gateway_base_url_v4", m6806m)) == null) {
            return null;
        }
        return AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(m6807n, "\"", "", false)).toString();
    }

    /* renamed from: n */
    public final String m4734n(Media media) {
        Iterable iterable;
        ConcurrentHashMap concurrentHashMap = this.f9035d;
        String str = (String) concurrentHashMap.get(Integer.valueOf(media.getId()));
        if (str != null) {
            if (AbstractC7049p.m12354c1(str)) {
                str = null;
            }
            if (str != null) {
                return str;
            }
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new String[]{media.getTitle().getRomaji(), media.getTitle().getEnglish(), media.getTitle().getNative()});
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2276j0, 10));
        int size = m2276j0.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj = m2276j0.get(i9);
            i9++;
            AbstractC0165m.m382E((String) obj, arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (!AbstractC7049p.m12354c1((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        List m2295G0 = AbstractC1147p.m2295G0(arrayList2);
        if (m2295G0.isEmpty()) {
            throw new IllegalStateException("Rift cannot be searched without a title");
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = AbstractC1147p.m2326l1(m2295G0, 3).iterator();
        while (it.hasNext()) {
            try {
                iterable = m4735o((String) it.next());
            } catch (InterruptedException e3) {
                throw e3;
            } catch (SocketTimeoutException | Exception unused) {
                iterable = null;
            } catch (InterruptedIOException e8) {
                throw e8;
            }
            if (iterable == null) {
                iterable = C1157z.f3959m;
            }
            AbstractC1154w.m2361v0(arrayList3, iterable);
            C5850c c5850c = C2473ib.f8947a;
            if (C2473ib.m4687a(arrayList3, m2295G0, media.getSeasonYear(), media.getId()) != null) {
                break;
            }
        }
        C5850c c5850c2 = C2473ib.f8947a;
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i8 < size3) {
            Object obj3 = arrayList3.get(i8);
            i8++;
            if (hashSet.add(((C2389cb) obj3).f8660a)) {
                arrayList4.add(obj3);
            }
        }
        C2389cb m4687a = C2473ib.m4687a(arrayList4, m2295G0, media.getSeasonYear(), media.getId());
        if (m4687a == null) {
            throw new IllegalStateException("Rift match not found");
        }
        Integer valueOf = Integer.valueOf(media.getId());
        String str2 = m4687a.f8660a;
        concurrentHashMap.put(valueOf, str2);
        return str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [K4.cb] */
    /* renamed from: o */
    public final ArrayList m4735o(String str) {
        String m6807n;
        C7045l m12323b;
        C11837A c11837a = new C11837A();
        AbstractC10108l.m16139r0(c11837a, "query", str);
        C11869z m4721b = m4721b(this, "/library/search?page=0&sort_by=release_year&sort_direction=1&text_direction=jp", c11837a.m19033a(), 8);
        C5850c c5850c = C2473ib.f8947a;
        AbstractC5444k.m9028h(m4721b, "root");
        Iterable<AbstractC11857n> m6801h = AbstractC3656a.m6801h("items", m4721b);
        if (m6801h == null) {
            m6801h = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n : m6801h) {
            Integer num = null;
            C11869z c11869z = abstractC11857n instanceof C11869z ? (C11869z) abstractC11857n : null;
            if (c11869z != null && (m6807n = AbstractC3656a.m6807n("_id", c11869z)) != null) {
                String str2 = !AbstractC7049p.m12354c1(m6807n) ? m6807n : null;
                if (str2 != null) {
                    String m6807n2 = AbstractC3656a.m6807n("title", c11869z);
                    if (m6807n2 == null) {
                        m6807n2 = "";
                    }
                    String str3 = m6807n2;
                    String m6807n3 = AbstractC3656a.m6807n("alternative_title", c11869z);
                    Integer m6803j = AbstractC3656a.m6803j("release_year", c11869z);
                    Iterator it = AbstractC1148q.m2345h0("medium_picture", "large_picture", "thumbnail_picture").iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String m6807n4 = AbstractC3656a.m6807n((String) it.next(), c11869z);
                        if (m6807n4 != null && (m12323b = C2473ib.f8950d.m12323b(m6807n4, 0)) != null) {
                            num = AbstractC7056w.m12394L0((String) ((C1127I) m12323b.m12317a()).get(1));
                            break;
                        }
                    }
                    num = new C2389cb(m6803j, num, str2, str3, m6807n3);
                }
            }
            if (num != null) {
                arrayList.add(num);
            }
        }
        return arrayList;
    }
}
