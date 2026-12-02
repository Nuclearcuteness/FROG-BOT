package p066H4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Process;
import com.anilili.MiruroApp;
import com.anilili.data.profiles.ProfileRestartActivity;
import java.io.File;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p005A4.AbstractC0165m;
import p005A4.C0153a;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p084J6.C1953a;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p357o7.ExecutorC10362d;
import p395t2.AbstractC10980c;
import p414v7.C11588d;
import p423w7.C11862s;

/* renamed from: H4.I */
/* loaded from: classes3.dex */
public final class C1447I {

    /* renamed from: a */
    public static final C1447I f5064a = new C1447I();

    /* renamed from: b */
    public static final List f5065b = AbstractC1148q.m2345h0("miruro_library", "miruro_auth", "anilili_search_history");

    /* renamed from: c */
    public static final C11862s f5066c = AbstractC10102f.m16041H(new C0153a(25));

    /* renamed from: d */
    public static final C11588d f5067d = AbstractC10108l.m16108K(C1453f.Companion.serializer());

    /* renamed from: e */
    public static Context f5068e;

    /* renamed from: f */
    public static SharedPreferences f5069f;

    /* renamed from: g */
    public static final C9528m0 f5070g;

    /* renamed from: h */
    public static final C9497U f5071h;

    /* renamed from: i */
    public static final C9528m0 f5072i;

    /* renamed from: j */
    public static final C9497U f5073j;

    /* renamed from: k */
    public static File f5074k;

    /* renamed from: l */
    public static boolean f5075l;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1157z.f3959m);
        f5070g = m15748b;
        f5071h = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(null);
        f5072i = m15748b2;
        f5073j = new C9497U(m15748b2);
    }

    /* renamed from: a */
    public static C1453f m3139a() {
        Object obj;
        Iterator it = ((Iterable) f5070g.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC5444k.m9023c(((C1453f) obj).f5078a, f5072i.getValue())) {
                break;
            }
        }
        return (C1453f) obj;
    }

    /* renamed from: b */
    public static boolean m3140b() {
        return f5075l;
    }

    /* renamed from: c */
    public static File m3141c() {
        return f5074k;
    }

    /* renamed from: d */
    public static C9497U m3142d() {
        return f5071h;
    }

    /* renamed from: e */
    public static String m3143e(String str, String str2) {
        AbstractC5444k.m9028h(str, "pin");
        AbstractC5444k.m9028h(str2, "salt");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str2.concat(str).getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC5444k.m9025e(digest);
        return AbstractC5147m.m8428G(str2, ":", AbstractC1145n.m2280n0(digest, "", new C0153a(23), 30));
    }

    /* renamed from: f */
    public static void m3144f(MiruroApp miruroApp) {
        Object m7903z;
        if (f5069f != null) {
            return;
        }
        Context applicationContext = miruroApp.getApplicationContext();
        f5068e = applicationContext;
        if (applicationContext == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("anilili_profiles", 0);
        f5069f = sharedPreferences;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        String string = sharedPreferences.getString("profiles", null);
        m7903z = string != null ? (List) f5066c.m19038b(string, f5067d) : null;
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Object obj = (List) m7903z;
        if (obj == null) {
            obj = C1157z.f3959m;
        }
        C9528m0 c9528m0 = f5070g;
        c9528m0.getClass();
        c9528m0.m15773k(null, obj);
        SharedPreferences sharedPreferences2 = f5069f;
        if (sharedPreferences2 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        String string2 = sharedPreferences2.getString("active", null);
        if (string2 != null) {
            Iterable iterable = (Iterable) c9528m0.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    if (AbstractC5444k.m9023c(((C1453f) it.next()).f5078a, string2)) {
                        break;
                    }
                }
            }
        }
        string2 = null;
        C9528m0 c9528m02 = f5072i;
        c9528m02.m15772i(string2);
        SharedPreferences sharedPreferences3 = f5069f;
        if (sharedPreferences3 == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        String string3 = sharedPreferences3.getString("pending_switch", null);
        if (string3 == null) {
            return;
        }
        String str = (String) c9528m02.getValue();
        if (str != null && !string3.equals(str)) {
            Iterable iterable2 = (Iterable) c9528m0.getValue();
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    if (AbstractC5444k.m9023c(((C1453f) it2.next()).f5078a, string3)) {
                        File m3147i = m3147i(str);
                        m3147i.mkdirs();
                        File m3147i2 = m3147i(string3);
                        Context context = f5068e;
                        if (context == null) {
                            AbstractC5444k.m9032l("appContext");
                            throw null;
                        }
                        File file = new File(context.getApplicationInfo().dataDir, "shared_prefs");
                        List list = f5065b;
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list, 10));
                        Iterator it3 = list.iterator();
                        while (it3.hasNext()) {
                            arrayList.add(new File(file, AbstractC5147m.m8442m((String) it3.next(), ".xml")));
                        }
                        Context context2 = f5068e;
                        if (context2 == null) {
                            AbstractC5444k.m9032l("appContext");
                            throw null;
                        }
                        ArrayList m2318d1 = AbstractC1147p.m2318d1(arrayList, new File(new File(context2.getFilesDir(), "datastore"), "anilili_settings.preferences_pb"));
                        Iterator it4 = m2318d1.iterator();
                        while (it4.hasNext()) {
                            File file2 = (File) it4.next();
                            File parentFile = file2.getParentFile();
                            String name = file2.getName();
                            AbstractC5444k.m9027g(name, "getName(...)");
                            new File(parentFile, AbstractC7049p.m12331C1(name, ".").concat(".bak")).delete();
                            if (file2.exists()) {
                                File file3 = new File(m3147i, file2.getName());
                                File parentFile2 = file3.getParentFile();
                                if (parentFile2 != null) {
                                    parentFile2.mkdirs();
                                }
                                file3.delete();
                                if (!file2.renameTo(file3)) {
                                    AbstractC4000l.m7144u0(file2, file3);
                                    file2.delete();
                                }
                            }
                        }
                        int size = m2318d1.size();
                        int i8 = 0;
                        while (i8 < size) {
                            Object obj2 = m2318d1.get(i8);
                            i8++;
                            File file4 = (File) obj2;
                            File file5 = new File(m3147i2, file4.getName());
                            if (file5.exists()) {
                                File parentFile3 = file4.getParentFile();
                                if (parentFile3 != null) {
                                    parentFile3.mkdirs();
                                }
                                file4.delete();
                                if (!file5.renameTo(file4)) {
                                    AbstractC4000l.m7144u0(file5, file4);
                                    file5.delete();
                                }
                            } else if (AbstractC5444k.m9023c(file4.getName(), "anilili_settings.preferences_pb")) {
                                File file6 = new File(m3147i, file4.getName());
                                if (!file6.exists()) {
                                    file6 = null;
                                }
                                if (file6 != null) {
                                    File parentFile4 = file4.getParentFile();
                                    if (parentFile4 != null) {
                                        parentFile4.mkdirs();
                                    }
                                    AbstractC4000l.m7144u0(file6, file4);
                                }
                            }
                        }
                        f5074k = new File(m3147i, "anilili_settings.preferences_pb");
                        c9528m02.m15773k(null, string3);
                        SharedPreferences sharedPreferences4 = f5069f;
                        if (sharedPreferences4 == null) {
                            AbstractC5444k.m9032l("prefs");
                            throw null;
                        }
                        sharedPreferences4.edit().putString("active", string3).remove("pending_switch").putBoolean("login_cookies_stale", true).commit();
                        f5075l = true;
                        AbstractC0165m.m381D("Profiles switched from=", str, " to=", string3, C3057n0.f11008a);
                        return;
                    }
                }
            }
        }
        SharedPreferences sharedPreferences5 = f5069f;
        if (sharedPreferences5 != null) {
            sharedPreferences5.edit().remove("pending_switch").commit();
        } else {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
    }

    /* renamed from: g */
    public static C1453f m3145g(String str, int i8, String str2) {
        String uuid = UUID.randomUUID().toString();
        AbstractC5444k.m9027g(uuid, "toString(...)");
        String m12332D1 = AbstractC7049p.m12332D1(12, uuid);
        String m12332D12 = AbstractC7049p.m12332D1(20, AbstractC7049p.m12333E1(str).toString());
        if (m12332D12.length() == 0) {
            m12332D12 = "Viewer";
        }
        return new C1453f(m12332D1, m12332D12, str2, i8, System.currentTimeMillis(), false, null);
    }

    /* renamed from: h */
    public static void m3146h() {
        SharedPreferences sharedPreferences = f5069f;
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        SharedPreferences.Editor edit = sharedPreferences.edit();
        C9528m0 c9528m0 = f5070g;
        edit.putString("profiles", f5066c.m19039c(f5067d, c9528m0.getValue())).putString("active", (String) f5072i.getValue()).apply();
        Context context = f5068e;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        Iterable iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((C1453f) it.next()).f5080c);
        }
        C1953a c1953a = new C1953a(new C1471x(new File(context.getFilesDir(), "profile_pictures"), 0, AbstractC1147p.m2337w1(AbstractC1147p.m2297I0(arrayList))));
        c1953a.setName("profile-picture-prune");
        c1953a.start();
    }

    /* renamed from: i */
    public static File m3147i(String str) {
        Context context = f5068e;
        if (context != null) {
            return new File(new File(context.getFilesDir(), "profiles"), str);
        }
        AbstractC5444k.m9032l("appContext");
        throw null;
    }

    /* renamed from: j */
    public static void m3148j(String str, String str2) {
        Object obj;
        String str3;
        AbstractC5444k.m9028h(str, "id");
        Iterator it = ((Iterable) f5070g.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC5444k.m9023c(((C1453f) obj).f5078a, str)) {
                    break;
                }
            }
        }
        C1453f c1453f = (C1453f) obj;
        if (c1453f == null) {
            return;
        }
        if (str2 != null) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            str3 = m3143e(str2, AbstractC1145n.m2280n0(bArr, "", new C0153a(24), 30));
        } else {
            str3 = null;
        }
        m3149l(C1453f.m3151a(c1453f, null, null, str3, 63));
        AbstractC0165m.m381D("Profiles lock ", str2 == null ? "removed" : "set", " id=", str, C3057n0.f11008a);
    }

    /* renamed from: l */
    public static void m3149l(C1453f c1453f) {
        C9528m0 c9528m0 = f5070g;
        Iterable<C1453f> iterable = (Iterable) c9528m0.getValue();
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
        for (C1453f c1453f2 : iterable) {
            if (AbstractC5444k.m9023c(c1453f2.f5078a, c1453f.f5078a)) {
                c1453f2 = c1453f;
            }
            arrayList.add(c1453f2);
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, arrayList);
        m3146h();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3150k(Activity activity, String str, AbstractC3097c abstractC3097c) {
        C1445G c1445g;
        int i8;
        if (abstractC3097c instanceof C1445G) {
            c1445g = (C1445G) abstractC3097c;
            int i9 = c1445g.f5060s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1445g.f5060s = i9 - Integer.MIN_VALUE;
                Object obj = c1445g.f5058q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1445g.f5060s;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!AbstractC5444k.m9023c(str, f5072i.getValue())) {
                        Iterable iterable = (Iterable) f5070g.getValue();
                        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                            Iterator it = iterable.iterator();
                            while (it.hasNext()) {
                                if (AbstractC5444k.m9023c(((C1453f) it.next()).f5078a, str)) {
                                    AbstractC10980c.m17938t("Profiles switch requested to=", str, C3057n0.f11008a);
                                    ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                                    C1446H c1446h = new C1446H(str, null);
                                    c1445g.f5057p = activity;
                                    c1445g.f5060s = 1;
                                    if (AbstractC7635F.m13216H(executorC10362d, c1446h, c1445g) == enumC2975a) {
                                        return enumC2975a;
                                    }
                                }
                            }
                        }
                    }
                    return c0900b;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                activity = c1445g.f5057p;
                AbstractC4759u.m7881Y(obj);
                activity.startActivity(new Intent(activity, (Class<?>) ProfileRestartActivity.class).putExtra("com.anilili.extra.PROFILE_RESTART_PID", Process.myPid()));
                activity.finishAffinity();
                return c0900b;
            }
        }
        c1445g = new C1445G(this, abstractC3097c);
        Object obj2 = c1445g.f5058q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1445g.f5060s;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        activity.startActivity(new Intent(activity, (Class<?>) ProfileRestartActivity.class).putExtra("com.anilili.extra.PROFILE_RESTART_PID", Process.myPid()));
        activity.finishAffinity();
        return c0900b2;
    }
}
