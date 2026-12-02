package p174U3;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.foundation.lazy.layout.AbstractC6082c;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.input.nestedscroll.AbstractC6098a;
import androidx.compose.p231ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.anilili.playback.PlaybackService;
import com.frogmode.skeleton.R;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p002A1.C0027a;
import p004A3.C0126S;
import p004A3.C0133g;
import p004A3.C0135i;
import p004A3.C0137k;
import p004A3.C0140n;
import p004A3.C0141o;
import p004A3.C0142p;
import p004A3.C0143q;
import p004A3.C0146t;
import p004A3.C0147u;
import p004A3.C0148v;
import p008B.AbstractC0203L;
import p008B.C0208P;
import p008B.C0229f0;
import p008B.C0252r;
import p008B.C0253r0;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0232h;
import p008B.InterfaceC0251q0;
import p009B0.C0307x;
import p017C.C0396I;
import p017C.C0399L;
import p017C.C0404d;
import p017C.C0405e;
import p017C.C0407g;
import p017C.C0416p;
import p017C.C0417q;
import p017C.C0418r;
import p017C.C0420t;
import p019C1.C0439i;
import p026D.C0510r;
import p028D1.C0532d;
import p028D1.C0551w;
import p028D1.C0552x;
import p035E.AbstractC0653J;
import p035E.C0663U;
import p035E.InterfaceC0680f0;
import p036E1.C0717b;
import p041E6.C0899A;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p043F.C0946B;
import p043F.C0961Q;
import p043F.C0962a;
import p043F.C0966e;
import p043F.C0967f;
import p043F.C0968g;
import p043F.C0971j;
import p043F.C0972k;
import p043F.C0973l;
import p043F.C0974m;
import p043F.C0975n;
import p043F.C0976o;
import p043F.C0983v;
import p043F.C0987z;
import p044F0.InterfaceC0996I;
import p047F3.C1066e;
import p047F3.C1076o;
import p047F3.C1077p;
import p047F3.ExecutorC1083v;
import p050F6.AbstractC1140i;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p050F6.C1131M;
import p050F6.C1156y;
import p050F6.C1157z;
import p052G.C1174i;
import p052G.C1175j;
import p052G.InterfaceC1166a;
import p056G3.AbstractC1242a;
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.AbstractC1382g;
import p062H0.AbstractC1383g0;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p062H0.InterfaceC1396n;
import p070I0.AbstractC1555K0;
import p070I0.AbstractC1652w0;
import p078J.AbstractC1857g;
import p078J.C1832T0;
import p078J.C1833U;
import p078J.C1834U0;
import p078J.C1836V0;
import p078J.C1838W0;
import p078J.C1846a0;
import p078J.C1865k;
import p078J.C1866k0;
import p078J.C1867l;
import p078J.C1869m;
import p078J.C1871n;
import p078J.C1873o;
import p081J3.InterfaceC1903b;
import p093K6.C2718e;
import p093K6.C2720g;
import p093K6.C2724k;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2719f;
import p093K6.InterfaceC2721h;
import p093K6.InterfaceC2722i;
import p093K6.InterfaceC2723j;
import p100L4.C2792A;
import p102L6.C2976b;
import p102L6.C2977c;
import p102L6.C2978d;
import p102L6.C2979e;
import p102L6.EnumC2975a;
import p105M0.C2992a;
import p105M0.C2993b;
import p105M0.C2994c;
import p105M0.C2995d;
import p106M1.AbstractC2997b;
import p106M1.C2996a;
import p109M4.C3057n0;
import p111M6.AbstractC3095a;
import p111M6.AbstractC3097c;
import p112N.AbstractC3111H;
import p121O0.AbstractC3225m;
import p121O0.C3214b;
import p121O0.C3223k;
import p121O0.C3228p;
import p121O0.C3231s;
import p121O0.C3235w;
import p122O1.C3237b;
import p125O4.C3365c1;
import p125O4.C3374e0;
import p125O4.C3395i1;
import p125O4.C3419n0;
import p125O4.C3424o0;
import p125O4.EnumC3394i0;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p136P7.C3591m;
import p137Q0.C3617M;
import p137Q0.C3625f;
import p137Q0.C3636q;
import p162T.C4317X;
import p166T3.C4491G;
import p166T3.C4500a;
import p166T3.C4521v;
import p169T7.AbstractC4587d;
import p172U1.InterfaceC4684e0;
import p180V0.InterfaceC4859h;
import p183V3.C4897c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p192W3.C5246j;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.C5438e;
import p201X3.C5651d;
import p213Y6.AbstractC5779a;
import p244c1.AbstractC6463r;
import p244c1.EnumC6458m;
import p247c4.C6491A;
import p247c4.C6494c;
import p247c4.C6507p;
import p249c7.InterfaceC6564c;
import p256d4.AbstractC6843j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p268f0.C7066h;
import p277g0.C7365r;
import p278g1.C7388o;
import p293h7.AbstractC7719z;
import p295i0.AbstractC7737p;
import p295i0.AbstractC7739r;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7724c;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p334m1.C10110b;
import p340m7.C10207e;
import p340m7.C10210h;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p359p0.C10525d0;
import p359p0.C10532h;
import p359p0.C10548x;
import p359p0.InterfaceC10501I;
import p367q.C10654b;
import p367q.ExecutorC10653a;
import p369q1.C10679d;
import p384s.C10838r;
import p400u0.AbstractC11205b;
import p400u0.C11204a;
import p401u1.C11212g;
import p408v0.AbstractC11418H;
import p408v0.C11420J;
import p408v0.C11427f;
import p408v0.C11428g;
import p416w0.AbstractC11709b;
import p432y.AbstractC12007g;
import p432y.EnumC11999d0;
import p432y.InterfaceC11990a0;
import p432y.InterfaceC11998d;
import p441z.C12286i;
import p441z.C12292o;
import p442z0.AbstractC12295c;
import p445z3.AbstractC12403y;
import p445z3.C12363D;
import p445z3.C12378T;
import p445z3.C12391m;

/* renamed from: U3.u */
/* loaded from: classes.dex */
public abstract class AbstractC4759u {

    /* renamed from: m */
    public static C11428g f18829m;

    /* renamed from: A */
    public static C1326d m7859A() {
        return new C1326d(10);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03cd A[LOOP:6: B:104:0x0398->B:118:0x03cd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ca  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C4757s m7860B(Context context, C4500a c4500a) {
        C1076o c1076o;
        char c6;
        int i8;
        InterfaceC4745g interfaceC4745g;
        boolean z8;
        int i9 = 2;
        AbstractC5444k.m9028h(context, "context");
        C6507p c6507p = new C6507p(c4500a.f17420c);
        Context applicationContext = context.getApplicationContext();
        AbstractC5444k.m9027g(applicationContext, "context.applicationContext");
        ExecutorC1083v executorC1083v = (ExecutorC1083v) c6507p.f26249a;
        AbstractC5444k.m9027g(executorC1083v, "workTaskExecutor.serialTaskExecutor");
        boolean z9 = context.getResources().getBoolean(R.bool.workmanager_test_configuration);
        C4491G c4491g = c4500a.f17421d;
        AbstractC5444k.m9028h(c4491g, "clock");
        if (z9) {
            c1076o = new C1076o(applicationContext, null);
            c1076o.f3810i = true;
        } else {
            if (AbstractC7049p.m12354c1("androidx.work.workdb")) {
                throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
            }
            C1076o c1076o2 = new C1076o(applicationContext, "androidx.work.workdb");
            c1076o2.f3809h = new C3424o0(i9, applicationContext);
            c1076o = c1076o2;
        }
        c1076o.f3807f = executorC1083v;
        C4739a c4739a = new C4739a(c4491g);
        ArrayList arrayList = c1076o.f3804c;
        arrayList.add(c4739a);
        c1076o.m2156a(C4741c.f18759h);
        c1076o.m2156a(new C4744f(applicationContext, 2, 3));
        c1076o.m2156a(C4741c.f18760i);
        c1076o.m2156a(C4741c.f18761j);
        c1076o.m2156a(new C4744f(applicationContext, 5, 6));
        c1076o.m2156a(C4741c.f18762k);
        c1076o.m2156a(C4741c.f18763l);
        c1076o.m2156a(C4741c.f18764m);
        c1076o.m2156a(new C4744f(applicationContext));
        c1076o.m2156a(new C4744f(applicationContext, 10, 11));
        c1076o.m2156a(C4741c.f18755d);
        c1076o.m2156a(C4741c.f18756e);
        c1076o.m2156a(C4741c.f18757f);
        c1076o.m2156a(C4741c.f18758g);
        c1076o.m2156a(new C4744f(applicationContext, 21, 22));
        c1076o.f3812k = false;
        c1076o.f3813l = true;
        Executor executor = c1076o.f3807f;
        if (executor == null && c1076o.f3808g == null) {
            ExecutorC10653a executorC10653a = C10654b.f45401c;
            c1076o.f3808g = executorC10653a;
            c1076o.f3807f = executorC10653a;
        } else if (executor != null && c1076o.f3808g == null) {
            c1076o.f3808g = executor;
        } else if (executor == null) {
            c1076o.f3807f = c1076o.f3808g;
        }
        HashSet hashSet = c1076o.f3817p;
        LinkedHashSet linkedHashSet = c1076o.f3816o;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(intValue))) {
                    throw new IllegalArgumentException(AbstractC10303E.m16467u(intValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
                }
            }
        }
        InterfaceC1903b interfaceC1903b = c1076o.f3809h;
        if (interfaceC1903b == null) {
            interfaceC1903b = new C0027a(14);
        }
        InterfaceC1903b interfaceC1903b2 = interfaceC1903b;
        if (c1076o.f3814m > 0) {
            if (c1076o.f3803b != null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        }
        boolean z10 = c1076o.f3810i;
        int i10 = c1076o.f3811j;
        if (i10 == 0) {
            throw null;
        }
        Context context2 = c1076o.f3802a;
        if (i10 != 1) {
            i8 = i10;
            c6 = 0;
        } else {
            Object systemService = context2.getSystemService("activity");
            c6 = 0;
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            i8 = (activityManager == null || activityManager.isLowRamDevice()) ? 2 : 3;
        }
        Executor executor2 = c1076o.f3807f;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = c1076o.f3808g;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        C1066e c1066e = new C1066e(context2, c1076o.f3803b, interfaceC1903b2, c1076o.f3815n, arrayList, z10, i8, executor2, executor3, c1076o.f3812k, c1076o.f3813l, linkedHashSet, c1076o.f3805d, c1076o.f3806e);
        Package r42 = WorkDatabase.class.getPackage();
        AbstractC5444k.m9025e(r42);
        String name = r42.getName();
        String canonicalName = WorkDatabase.class.getCanonicalName();
        AbstractC5444k.m9025e(canonicalName);
        AbstractC5444k.m9027g(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            AbstractC5444k.m9027g(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String concat = AbstractC7056w.m12389G0(canonicalName, '.', '_').concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? concat : name + '.' + concat, true, WorkDatabase.class.getClassLoader());
            AbstractC5444k.m9026f(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            WorkDatabase workDatabase = (WorkDatabase) cls.getDeclaredConstructor(null).newInstance(null);
            workDatabase.getClass();
            workDatabase.f25401d = workDatabase.mo10815e(c1066e);
            Set mo10819i = workDatabase.mo10819i();
            BitSet bitSet = new BitSet();
            Iterator it2 = mo10819i.iterator();
            while (true) {
                boolean hasNext = it2.hasNext();
                LinkedHashMap linkedHashMap = workDatabase.f25405h;
                ArrayList arrayList2 = c1066e.f3778n;
                if (hasNext) {
                    Class cls2 = (Class) it2.next();
                    int size = arrayList2.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i11 = size - 1;
                            if (cls2.isAssignableFrom(arrayList2.get(size).getClass())) {
                                bitSet.set(size);
                                break;
                            }
                            if (i11 < 0) {
                                break;
                            }
                            size = i11;
                        }
                    }
                    size = -1;
                    if (size < 0) {
                        throw new IllegalArgumentException(("A required auto migration spec (" + cls2.getCanonicalName() + ") is missing in the database configuration.").toString());
                    }
                    linkedHashMap.put(cls2, arrayList2.get(size));
                } else {
                    int size2 = arrayList2.size() - 1;
                    if (size2 >= 0) {
                        while (true) {
                            int i12 = size2 - 1;
                            if (!bitSet.get(size2)) {
                                throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                            }
                            if (i12 < 0) {
                                break;
                            }
                            size2 = i12;
                        }
                    }
                    for (AbstractC1242a abstractC1242a : workDatabase.mo10817g(linkedHashMap)) {
                        int i13 = abstractC1242a.f4303a;
                        C1077p c1077p = c1066e.f3768d;
                        LinkedHashMap linkedHashMap2 = c1077p.f3818a;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i13))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i13));
                            if (map == null) {
                                map = C1119A.f3913m;
                            }
                            z8 = map.containsKey(Integer.valueOf(abstractC1242a.f4304b));
                        } else {
                            z8 = false;
                        }
                        if (!z8) {
                            AbstractC1242a[] abstractC1242aArr = new AbstractC1242a[1];
                            abstractC1242aArr[c6] = abstractC1242a;
                            c1077p.m2157a(abstractC1242aArr);
                        }
                    }
                    workDatabase.m10818h().setWriteAheadLoggingEnabled(c1066e.f3771g == 3);
                    workDatabase.f25404g = c1066e.f3769e;
                    workDatabase.f25399b = c1066e.f3772h;
                    workDatabase.f25400c = new ExecutorC1083v(c1066e.f3773i);
                    workDatabase.f25403f = c1066e.f3770f;
                    Map mo10820j = workDatabase.mo10820j();
                    BitSet bitSet2 = new BitSet();
                    Iterator it3 = mo10820j.entrySet().iterator();
                    while (true) {
                        boolean hasNext2 = it3.hasNext();
                        ArrayList arrayList3 = c1066e.f3777m;
                        if (!hasNext2) {
                            int size3 = arrayList3.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i14 = size3 - 1;
                                    if (!bitSet2.get(size3)) {
                                        throw new IllegalArgumentException("Unexpected type converter " + arrayList3.get(size3) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                    }
                                    if (i14 < 0) {
                                        break;
                                    }
                                    size3 = i14;
                                }
                            }
                            Context applicationContext2 = context.getApplicationContext();
                            AbstractC5444k.m9027g(applicationContext2, "context.applicationContext");
                            C3636q c3636q = new C3636q(applicationContext2, c6507p);
                            C4743e c4743e = new C4743e(context.getApplicationContext(), c4500a, c6507p, workDatabase);
                            int i15 = C4758t.f18828u;
                            int i16 = Build.VERSION.SDK_INT;
                            String str = AbstractC4748j.f18791a;
                            if (i16 >= 23) {
                                interfaceC4745g = new C5651d(context, workDatabase, c4500a);
                                AbstractC6843j.m12164a(context, SystemJobService.class, true);
                                C4521v.m7575e().m7577a(str, "Created SystemJobScheduler and enabled SystemJobService");
                            } else {
                                try {
                                    Class<?> cls3 = Class.forName("androidx.work.impl.background.gcm.GcmScheduler");
                                    Class<?>[] clsArr = new Class[2];
                                    clsArr[c6] = Context.class;
                                    clsArr[1] = C4491G.class;
                                    Constructor<?> constructor = cls3.getConstructor(clsArr);
                                    Object[] objArr = new Object[2];
                                    objArr[c6] = context;
                                    objArr[1] = c4491g;
                                    interfaceC4745g = (InterfaceC4745g) constructor.newInstance(objArr);
                                    C4521v.m7575e().m7577a(str, "Created androidx.work.impl.background.gcm.GcmScheduler");
                                } catch (Throwable th) {
                                    C4521v.m7575e().m7578b(str, "Unable to create GCM Scheduler", th);
                                    interfaceC4745g = null;
                                }
                                if (interfaceC4745g == null) {
                                    interfaceC4745g = new C5246j(context);
                                    AbstractC6843j.m12164a(context, SystemAlarmService.class, true);
                                    C4521v.m7575e().m7577a(str, "Created SystemAlarmScheduler");
                                }
                            }
                            InterfaceC4745g interfaceC4745g2 = interfaceC4745g;
                            C4897c c4897c = new C4897c(context, c4500a, c3636q, c4743e, new C6494c(c4743e, c6507p), c6507p);
                            InterfaceC4745g[] interfaceC4745gArr = new InterfaceC4745g[2];
                            interfaceC4745gArr[c6] = interfaceC4745g2;
                            interfaceC4745gArr[1] = c4897c;
                            return new C4757s(context.getApplicationContext(), c4500a, c6507p, workDatabase, AbstractC1148q.m2345h0(interfaceC4745gArr), c4743e, c3636q);
                        }
                        Map.Entry entry = (Map.Entry) it3.next();
                        Class cls4 = (Class) entry.getKey();
                        for (Class cls5 : (List) entry.getValue()) {
                            int size4 = arrayList3.size() - 1;
                            if (size4 >= 0) {
                                while (true) {
                                    int i17 = size4 - 1;
                                    if (cls5.isAssignableFrom(arrayList3.get(size4).getClass())) {
                                        bitSet2.set(size4);
                                        break;
                                    }
                                    if (i17 < 0) {
                                        break;
                                    }
                                    size4 = i17;
                                }
                                if (size4 < 0) {
                                    throw new IllegalArgumentException(("A required type converter (" + cls5 + ") for " + cls4.getCanonicalName() + " is missing in the database configuration.").toString());
                                }
                                workDatabase.f25409l.put(cls5, arrayList3.get(size4));
                            }
                            size4 = -1;
                            if (size4 < 0) {
                            }
                        }
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + WorkDatabase.class.getCanonicalName() + ". " + concat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + WorkDatabase.class.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + WorkDatabase.class.getCanonicalName());
        }
    }

    /* renamed from: C */
    public static String m7861C(String str) {
        AbstractC5444k.m9028h(str, "stored");
        if (!AbstractC7056w.m12391I0(str, "gzip:", false)) {
            return str;
        }
        String m12363l1 = AbstractC7049p.m12363l1(str, "gzip:");
        C3591m c3591m = C3591m.f12992p;
        C3591m m5105j = C2792A.m5105j(m12363l1);
        if (m5105j == null) {
            throw new IllegalArgumentException("Invalid Base64");
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new GZIPInputStream(new ByteArrayInputStream(m5105j.mo6604r())), AbstractC7034a.f28352a), 8192);
        try {
            String m6318Y = AbstractC3487a.m6318Y(bufferedReader);
            bufferedReader.close();
            return m6318Y;
        } finally {
        }
    }

    /* renamed from: D */
    public static final Object m7862D(C0307x c0307x, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        return c0307x.mo728d(new C0439i(interfaceC5044e, null), interfaceC2717d);
    }

    /* renamed from: E */
    public static String m7863E(String str) {
        AbstractC5444k.m9028h(str, "raw");
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        if (bytes.length < 131072) {
            return str;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bytes);
                gZIPOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                AbstractC5444k.m9025e(byteArray);
                C3591m c3591m = C3591m.f12992p;
                return AbstractC5147m.m8427F("gzip:", C2792A.m5116v(byteArray).mo6591a());
            } finally {
            }
        } finally {
        }
    }

    /* renamed from: F */
    public static final LinkedHashMap m7864F(List list, Map map, List list2) {
        EnumC3394i0 enumC3394i0;
        AbstractC5444k.m9028h(list, "downloads");
        AbstractC5444k.m9028h(map, "exportStatuses");
        AbstractC5444k.m9028h(list2, "exported");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(((C3395i1) it.next()).m6088a(), new C3419n0(EnumC3394i0.f12266q, Float.valueOf(1.0f)));
        }
        Iterator it2 = list.iterator();
        while (true) {
            Float f8 = null;
            if (!it2.hasNext()) {
                break;
            }
            C3374e0 c3374e0 = (C3374e0) it2.next();
            int ordinal = c3374e0.m6063h().ordinal();
            if (ordinal == 1) {
                enumC3394i0 = EnumC3394i0.f12263n;
            } else if (ordinal == 2) {
                enumC3394i0 = EnumC3394i0.f12266q;
            } else if (ordinal == 3) {
                enumC3394i0 = EnumC3394i0.f12267r;
            } else if (ordinal != 4) {
                enumC3394i0 = ordinal != 6 ? EnumC3394i0.f12262m : EnumC3394i0.f12264o;
            }
            String m6058c = c3374e0.m6058c();
            Float m6061f = c3374e0.m6061f();
            if (m6061f != null) {
                if (enumC3394i0 != EnumC3394i0.f12263n && enumC3394i0 != EnumC3394i0.f12264o) {
                    m6061f = null;
                }
                if (m6061f != null) {
                    f8 = Float.valueOf(AbstractC3487a.m6300D(m6061f.floatValue() / 100.0f, 0.0f, 1.0f));
                    linkedHashMap.put(m6058c, new C3419n0(enumC3394i0, f8));
                }
            }
            Float valueOf = Float.valueOf(1.0f);
            if (enumC3394i0 == EnumC3394i0.f12266q) {
                f8 = valueOf;
            }
            linkedHashMap.put(m6058c, new C3419n0(enumC3394i0, f8));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            C3365c1 c3365c1 = (C3365c1) entry.getValue();
            int ordinal2 = c3365c1.m6012c().ordinal();
            if (ordinal2 == 0) {
                C3419n0 c3419n0 = (C3419n0) linkedHashMap.get(str);
                if ((c3419n0 != null ? c3419n0.m6106a() : null) == EnumC3394i0.f12266q) {
                    linkedHashMap.put(str, new C3419n0(EnumC3394i0.f12265p, null));
                }
            } else if (ordinal2 == 1) {
                linkedHashMap.put(str, new C3419n0(EnumC3394i0.f12265p, c3365c1.m6011b() != null ? Float.valueOf(AbstractC3487a.m6300D(r11.intValue() / 100.0f, 0.0f, 1.0f)) : null));
            } else if (ordinal2 == 2) {
                linkedHashMap.put(str, new C3419n0(EnumC3394i0.f12266q, Float.valueOf(1.0f)));
            } else {
                if (ordinal2 != 3) {
                    throw new C0907f();
                }
                EnumC3394i0 enumC3394i02 = EnumC3394i0.f12262m;
                linkedHashMap.put(str, new C3419n0());
            }
        }
        return linkedHashMap;
    }

    /* renamed from: G */
    public static void m7865G() {
        if (PlaybackService.f26556M.f1533a.getAndSet(false)) {
            C3057n0.f11008a.m5415e("PlaybackService playback cache bypass cleared");
        }
    }

    /* renamed from: H */
    public static InterfaceC2721h m7866H(InterfaceC2721h interfaceC2721h, InterfaceC2722i interfaceC2722i) {
        AbstractC5444k.m9028h(interfaceC2722i, "key");
        if (AbstractC5444k.m9023c(interfaceC2721h.getKey(), interfaceC2722i)) {
            return interfaceC2721h;
        }
        return null;
    }

    /* renamed from: I */
    public static final C0973l m7867I(C0663U c0663u, int i8, long j8, C0987z c0987z, long j9, EnumC11999d0 enumC11999d0, InterfaceC7724c interfaceC7724c, C7729h c7729h, EnumC6458m enumC6458m, boolean z8, int i9) {
        return new C0973l(i8, i9, c0663u.m1533a(i8, j8), j9, c0987z.mo992c(i8), enumC11999d0, interfaceC7724c, c7729h, enumC6458m, z8);
    }

    /* renamed from: J */
    public static final C11428g m7868J() {
        C11428g c11428g = f18829m;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.ClosedCaption", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(19.0f, 4.0f);
        c5144k0.m8411o(5.0f, 4.0f);
        c5144k0.m8407k(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        c5144k0.m8421y(12.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8411o(21.0f, 6.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(11.0f, 11.0f);
        c5144k0.m8411o(9.5f, 11.0f);
        c5144k0.m8421y(-0.5f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(9.5f, 13.0f);
        c5144k0.m8411o(11.0f, 13.0f);
        c5144k0.m8421y(1.0f);
        c5144k0.m8407k(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        c5144k0.m8411o(7.0f, 15.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8407k(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8407k(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        c5144k0.m8421y(1.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(18.0f, 11.0f);
        c5144k0.m8410n(-1.5f);
        c5144k0.m8421y(-0.5f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(3.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8411o(16.5f, 13.0f);
        c5144k0.m8411o(18.0f, 13.0f);
        c5144k0.m8421y(1.0f);
        c5144k0.m8407k(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        c5144k0.m8410n(-3.0f);
        c5144k0.m8407k(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c5144k0.m8421y(-4.0f);
        c5144k0.m8407k(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c5144k0.m8410n(3.0f);
        c5144k0.m8407k(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        c5144k0.m8421y(1.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f18829m = m18651b;
        return m18651b;
    }

    /* renamed from: K */
    public static final Object m7869K(C3223k c3223k, C3235w c3235w) {
        Object obj = c3223k.f11622m.get(c3235w);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* renamed from: L */
    public static InterfaceC2717d m7870L(InterfaceC2717d interfaceC2717d) {
        AbstractC5444k.m9028h(interfaceC2717d, "<this>");
        AbstractC3097c abstractC3097c = interfaceC2717d instanceof AbstractC3097c ? (AbstractC3097c) interfaceC2717d : null;
        if (abstractC3097c == null || (interfaceC2717d = abstractC3097c.f11113o) != null) {
            return interfaceC2717d;
        }
        InterfaceC2719f interfaceC2719f = (InterfaceC2719f) abstractC3097c.mo620h().mo3363z(C2718e.f9704m);
        InterfaceC2717d c10210h = interfaceC2719f != null ? new C10210h((AbstractC7719z) interfaceC2719f, abstractC3097c) : abstractC3097c;
        abstractC3097c.f11113o = c10210h;
        return c10210h;
    }

    /* renamed from: M */
    public static List m7871M(Object obj) {
        List singletonList = Collections.singletonList(obj);
        AbstractC5444k.m9027g(singletonList, "singletonList(...)");
        return singletonList;
    }

    /* renamed from: N */
    public static InterfaceC2723j m7872N(InterfaceC2721h interfaceC2721h, InterfaceC2722i interfaceC2722i) {
        AbstractC5444k.m9028h(interfaceC2722i, "key");
        return AbstractC5444k.m9023c(interfaceC2721h.getKey(), interfaceC2722i) ? C2724k.f9706m : interfaceC2721h;
    }

    /* renamed from: Q */
    public static final AbstractC11205b m7873Q(int i8, int i9, C5155q c5155q) {
        TypedValue typedValue;
        boolean z8;
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        c5155q.m8530l(AndroidCompositionLocals_androidKt.f24547a);
        Resources resources = context.getResources();
        C2995d c2995d = (C2995d) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24550d);
        synchronized (c2995d) {
            typedValue = (TypedValue) c2995d.f10824a.m17424f(i8);
            z8 = true;
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i8, typedValue, true);
                C10838r c10838r = c2995d.f10824a;
                int m17422d = c10838r.m17422d(i8);
                Object[] objArr = c10838r.f46078c;
                Object obj = objArr[m17422d];
                c10838r.f46077b[m17422d] = i8;
                objArr[m17422d] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && AbstractC7049p.m12345T0(charSequence, ".xml")) {
            c5155q.m8506Y(-803040357);
            Resources.Theme theme = context.getTheme();
            int i10 = typedValue.changingConfigurations;
            C2994c c2994c = (C2994c) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24549c);
            C2993b c2993b = new C2993b(theme, i8);
            WeakReference weakReference = (WeakReference) c2994c.f10823a.get(c2993b);
            C2992a c2992a = weakReference != null ? (C2992a) weakReference.get() : null;
            if (c2992a == null) {
                XmlResourceParser xml = resources.getXml(i8);
                AbstractC11709b.m18921a(xml);
                if (!AbstractC5444k.m9023c(xml.getName(), "vector")) {
                    throw new IllegalArgumentException("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                }
                c2992a = AbstractC4587d.m7627E(theme, resources, xml, i10);
                c2994c.f10823a.put(c2993b, new WeakReference(c2992a));
            }
            C11420J m16140s0 = AbstractC10108l.m16140s0(c2992a.m5281b(), c5155q);
            c5155q.m8536q(false);
            return m16140s0;
        }
        c5155q.m8506Y(-802884675);
        Object theme2 = context.getTheme();
        boolean m8520g = c5155q.m8520g(charSequence);
        if ((((i9 & 14) ^ 6) <= 4 || !c5155q.m8516e(i8)) && (i9 & 6) != 4) {
            z8 = false;
        }
        boolean m8520g2 = m8520g | z8 | c5155q.m8520g(theme2);
        Object m8497O = c5155q.m8497O();
        if (m8520g2 || m8497O == C5145l.f20694a) {
            try {
                Drawable drawable = resources.getDrawable(i8, null);
                AbstractC5444k.m9026f(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
                m8497O = new C10532h(((BitmapDrawable) drawable).getBitmap());
                c5155q.m8525i0(m8497O);
            } catch (Exception e3) {
                throw new C0899A("Error attempting to load resource: " + ((Object) charSequence), e3);
            }
        }
        C10532h c10532h = (C10532h) m8497O;
        C11204a c11204a = new C11204a(c10532h, AbstractC3487a.m6332g(c10532h.f44691a.getWidth(), c10532h.f44691a.getHeight()));
        c5155q.m8536q(false);
        return c11204a;
    }

    /* renamed from: R */
    public static InterfaceC2723j m7874R(InterfaceC2721h interfaceC2721h, InterfaceC2723j interfaceC2723j) {
        AbstractC5444k.m9028h(interfaceC2723j, "context");
        return interfaceC2723j == C2724k.f9706m ? interfaceC2721h : (InterfaceC2723j) interfaceC2723j.mo3361m(interfaceC2721h, new C2720g());
    }

    /* renamed from: S */
    public static C0717b m7875S(MappedByteBuffer mappedByteBuffer) {
        long j8;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i8 = duplicate.getShort() & 65535;
        if (i8 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i9 = 0;
        while (true) {
            if (i9 >= i8) {
                j8 = -1;
                break;
            }
            int i10 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j8 = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i10) {
                break;
            }
            i9++;
        }
        if (j8 != -1) {
            duplicate.position(duplicate.position() + ((int) (j8 - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j9 = duplicate.getInt() & 4294967295L;
            for (int i11 = 0; i11 < j9; i11++) {
                int i12 = duplicate.getInt();
                long j10 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i12 || 1701669481 == i12) {
                    duplicate.position((int) (j10 + j8));
                    C0717b c0717b = new C0717b();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    c0717b.f2508p = duplicate;
                    c0717b.f2505m = position;
                    int i13 = position - duplicate.getInt(position);
                    c0717b.f2506n = i13;
                    c0717b.f2507o = ((ByteBuffer) c0717b.f2508p).getShort(i13);
                    return c0717b;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* renamed from: T */
    public static final void m7876T(Object[] objArr, int i8, int i9) {
        AbstractC5444k.m9028h(objArr, "<this>");
        while (i8 < i9) {
            objArr[i8] = null;
            i8++;
        }
    }

    /* renamed from: U */
    public static final Object m7877U(InterfaceC1396n interfaceC1396n, C10334d c10334d, AbstractC3097c abstractC3097c) {
        InterfaceC1166a interfaceC1166a;
        Object mo2385u;
        boolean z8 = ((AbstractC7737p) interfaceC1396n).f31625m.f31637y;
        C0900B c0900b = C0900B.f3255a;
        if (z8) {
            AbstractC1383g0 m3015p = AbstractC1382g.m3015p(interfaceC1396n);
            if (((AbstractC7737p) interfaceC1396n).f31625m.f31637y) {
                InterfaceC1166a interfaceC1166a2 = (InterfaceC1166a) AbstractC1382g.m3006g(interfaceC1396n, C1174i.f4004B);
                if (interfaceC1166a2 == null) {
                    interfaceC1166a2 = new C1175j(interfaceC1396n);
                }
                interfaceC1166a = interfaceC1166a2;
            } else {
                interfaceC1166a = null;
            }
            if (interfaceC1166a != null && (mo2385u = interfaceC1166a.mo2385u(m3015p, new C0972k(c10334d, 1, m3015p), abstractC3097c)) == EnumC2975a.f10724m) {
                return mo2385u;
            }
        }
        return c0900b;
    }

    /* renamed from: V */
    public static final void m7878V(C11212g c11212g, C3228p c3228p) {
        Object obj = c3228p.m5622i().f11622m.get(C3231s.f11662g);
        if (obj == null) {
            obj = null;
        }
        if (obj != null) {
            throw new ClassCastException();
        }
        C3228p m5623j = c3228p.m5623j();
        if (m5623j == null) {
            return;
        }
        Object obj2 = m5623j.m5622i().f11622m.get(C3231s.f11660e);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            Object obj3 = m5623j.m5622i().f11622m.get(C3231s.f11661f);
            C3214b c3214b = (C3214b) (obj3 != null ? obj3 : null);
            if (c3214b == null || (c3214b.f11580a >= 0 && c3214b.f11581b >= 0)) {
                if (c3228p.m5622i().f11622m.containsKey(C3231s.f11649A)) {
                    ArrayList arrayList = new ArrayList();
                    List m5614h = C3228p.m5614h(m5623j, 4);
                    int size = m5614h.size();
                    int i8 = 0;
                    for (int i9 = 0; i9 < size; i9++) {
                        C3228p c3228p2 = (C3228p) m5614h.get(i9);
                        if (c3228p2.m5622i().f11622m.containsKey(C3231s.f11649A)) {
                            arrayList.add(c3228p2);
                            if (c3228p2.f11630c.m2880t() < c3228p.f11630c.m2880t()) {
                                i8++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean m7899u = m7899u(arrayList);
                    int i10 = m7899u ? 0 : i8;
                    int i11 = m7899u ? i8 : 0;
                    Object obj4 = c3228p.m5622i().f11622m.get(C3231s.f11649A);
                    if (obj4 == null) {
                        obj4 = Boolean.FALSE;
                    }
                    c11212g.f47666a.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, 1, i11, 1, false, ((Boolean) obj4).booleanValue()));
                }
            }
        }
    }

    /* renamed from: W */
    public static void m7879W() {
        C3057n0.f11008a.m5415e("PlaybackService.stopActivePlayback");
        m7865G();
        PlaybackService.f26569Z.set(false);
        InterfaceC4684e0 interfaceC4684e0 = PlaybackService.f26566W;
        if (interfaceC4684e0 != null) {
            interfaceC4684e0.stop();
            interfaceC4684e0.mo5655E();
        }
    }

    /* renamed from: X */
    public static final InterfaceC7738q m7880X(InterfaceC7738q interfaceC7738q, C3625f c3625f, C3617M c3617m, InterfaceC5042c interfaceC5042c, int i8, boolean z8, int i9, int i10, InterfaceC4859h interfaceC4859h, List list, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3) {
        return interfaceC7738q.mo483j(C7735n.f31624m).mo483j(new TextAnnotatedStringElement(c3625f, c3617m, interfaceC4859h, interfaceC5042c, i8, z8, i9, i10, list, interfaceC5042c2, interfaceC5042c3));
    }

    /* renamed from: Y */
    public static final void m7881Y(Object obj) {
        if (obj instanceof C0913l) {
            throw ((C0913l) obj).f3270m;
        }
    }

    /* renamed from: Z */
    public static final C0229f0 m7882Z(C10110b c10110b) {
        return new C0229f0(c10110b.f43290a, c10110b.f43291b, c10110b.f43292c, c10110b.f43293d);
    }

    /* renamed from: a0 */
    public static final AbstractC6201Y m7883a0(C5438e c5438e, InterfaceC6210d0 interfaceC6210d0, String str, InterfaceC6204a0 interfaceC6204a0, AbstractC2997b abstractC2997b, C5155q c5155q) {
        C0307x c0307x;
        AbstractC6201Y m11272D;
        c5155q.m8507Z(1673618944);
        AbstractC5444k.m9028h(abstractC2997b, "extras");
        if (interfaceC6204a0 != null) {
            C6208c0 mo3696g = interfaceC6210d0.mo3696g();
            AbstractC5444k.m9028h(mo3696g, "store");
            c0307x = new C0307x(mo3696g, interfaceC6204a0, abstractC2997b);
        } else {
            boolean z8 = interfaceC6210d0 instanceof InterfaceC6217j;
            if (z8) {
                C6208c0 mo3696g2 = interfaceC6210d0.mo3696g();
                InterfaceC6204a0 mo3693d = ((InterfaceC6217j) interfaceC6210d0).mo3693d();
                AbstractC5444k.m9028h(mo3696g2, "store");
                AbstractC5444k.m9028h(mo3693d, "factory");
                c0307x = new C0307x(mo3696g2, mo3693d, abstractC2997b);
            } else {
                InterfaceC6204a0 mo3693d2 = z8 ? ((InterfaceC6217j) interfaceC6210d0).mo3693d() : C3237b.f11689a;
                AbstractC2997b mo3694e = z8 ? ((InterfaceC6217j) interfaceC6210d0).mo3694e() : C2996a.f10825b;
                AbstractC5444k.m9028h(mo3693d2, "factory");
                AbstractC5444k.m9028h(mo3694e, "extras");
                c0307x = new C0307x(interfaceC6210d0.mo3696g(), mo3693d2, mo3694e);
            }
        }
        C6491A c6491a = (C6491A) c0307x.f990n;
        if (str != null) {
            m11272D = c6491a.m11272D(c5438e, str);
        } else {
            String m9016b = c5438e.m9016b();
            if (m9016b == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            m11272D = c6491a.m11272D(c5438e, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(m9016b));
        }
        c5155q.m8536q(false);
        return m11272D;
    }

    /* renamed from: b0 */
    public static final Iterator m7884b0(Iterator it, int i8, int i9) {
        AbstractC5444k.m9028h(it, "iterator");
        return !it.hasNext() ? C1156y.f3958m : AbstractC3487a.m6316V(new C1131M(i8, i9, it, null));
    }

    /* renamed from: c0 */
    public static Object m7885c0(InterfaceC5044e interfaceC5044e, Object obj, InterfaceC2717d interfaceC2717d) {
        AbstractC5444k.m9028h(interfaceC5044e, "<this>");
        InterfaceC2723j mo620h = interfaceC2717d.mo620h();
        Object c2978d = mo620h == C2724k.f9706m ? new C2978d(interfaceC2717d) : new C2979e(interfaceC2717d, mo620h);
        AbstractC5433A.m9010d(2, interfaceC5044e);
        return interfaceC5044e.mo3i(obj, c2978d);
    }

    /* renamed from: d */
    public static final void m7886d(C3625f c3625f, InterfaceC7738q interfaceC7738q, C3617M c3617m, C4317X c4317x, int i8, boolean z8, int i9, int i10, C1119A c1119a, C5155q c5155q, int i11) {
        int i12;
        C4317X c4317x2;
        int i13;
        c5155q.m8509a0(-1064305212);
        if ((i11 & 6) == 0) {
            i12 = (c5155q.m8520g(c3625f) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= c5155q.m8520g(c3617m) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            c4317x2 = c4317x;
            i12 |= c5155q.m8524i(c4317x2) ? 2048 : 1024;
        } else {
            c4317x2 = c4317x;
        }
        if ((i11 & 24576) == 0) {
            i13 = i8;
            i12 |= c5155q.m8516e(i13) ? 16384 : 8192;
        } else {
            i13 = i8;
        }
        if ((196608 & i11) == 0) {
            i12 |= c5155q.m8522h(z8) ? 131072 : 65536;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c5155q.m8516e(i9) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i12 |= c5155q.m8516e(i10) ? 8388608 : 4194304;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c5155q.m8524i(c1119a) ? 67108864 : 33554432;
        }
        int i14 = i12 | 805306368;
        if ((306783379 & i14) == 306783378 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC5779a.m9582Z(i10, i9);
            AbstractC0203L.m524y(c5155q.m8530l(AbstractC3111H.f11141a));
            c5155q.m8506Y(-1584467526);
            c5155q.m8536q(false);
            boolean m3917b = AbstractC1857g.m3917b(c3625f);
            boolean m19548y = AbstractC12295c.m19548y(c3625f);
            if (m3917b || m19548y) {
                c5155q.m8506Y(-1583391888);
                boolean z9 = (i14 & 14) == 4;
                Object m8497O = c5155q.m8497O();
                Object obj = C5145l.f20694a;
                if (z9 || m8497O == obj) {
                    m8497O = AbstractC5157r.m8564S(c3625f, C5112U.f20651r);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
                C3625f c3625f2 = (C3625f) interfaceC5122Z.getValue();
                InterfaceC4859h interfaceC4859h = (InterfaceC4859h) c5155q.m8530l(AbstractC1652w0.f5729i);
                boolean m8520g = c5155q.m8520g(interfaceC5122Z);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g || m8497O2 == obj) {
                    m8497O2 = new C1867l(0, interfaceC5122Z);
                    c5155q.m8525i0(m8497O2);
                }
                int i15 = i14 << 6;
                m7889j(interfaceC7738q, c3625f2, c4317x, m3917b, c1119a, c3617m, i8, z8, i9, i10, interfaceC4859h, (InterfaceC5042c) m8497O2, c5155q, ((i14 >> 3) & 910) | ((i14 >> 12) & 57344) | ((i14 << 9) & 458752) | (3670016 & i15) | (29360128 & i15) | (234881024 & i15) | (i15 & 1879048192), (i14 >> 21) & 896);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-1584294453);
                InterfaceC7738q m7880X = m7880X(AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), c3625f, c3617m, c4317x2, i13, z8, i9, i10, (InterfaceC4859h) c5155q.m8530l(AbstractC1652w0.f5729i), null, null, null);
                C1833U c1833u = C1833U.f6562a;
                int i16 = c5155q.f20740P;
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m7880X);
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC1392l.f4899d.getClass();
                InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(interfaceC5040a);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c1833u);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                    AbstractC10303E.m16437A(i16, c5155q, i16, c1386i);
                }
                c5155q.m8536q(true);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1869m(c3625f, interfaceC7738q, c3617m, c4317x, i8, z8, i9, i10, c1119a, i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x006b  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7887e(String str, InterfaceC7738q interfaceC7738q, C3617M c3617m, InterfaceC5042c interfaceC5042c, int i8, boolean z8, int i9, int i10, C5155q c5155q, int i11, int i12) {
        int i13;
        InterfaceC5042c interfaceC5042c2;
        int i14;
        int i15;
        int i16;
        boolean z9;
        int i17;
        int i18;
        InterfaceC5042c interfaceC5042c3;
        boolean z10;
        int i19;
        boolean z11;
        int i20;
        InterfaceC7738q mo483j;
        boolean z12;
        int i21;
        int i22;
        InterfaceC5042c interfaceC5042c4;
        c5155q.m8509a0(-1186827822);
        if ((i11 & 6) == 0) {
            i13 = (c5155q.m8520g(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c5155q.m8520g(c3617m) ? 256 : 128;
        }
        int i23 = i12 & 8;
        if (i23 != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            interfaceC5042c2 = interfaceC5042c;
            i13 |= c5155q.m8524i(interfaceC5042c2) ? 2048 : 1024;
            i14 = i12 & 16;
            if (i14 == 0) {
                i13 |= 24576;
            } else if ((i11 & 24576) == 0) {
                i15 = i8;
                i13 |= c5155q.m8516e(i15) ? 16384 : 8192;
                i16 = i12 & 32;
                if (i16 != 0) {
                    i13 |= 196608;
                } else if ((196608 & i11) == 0) {
                    z9 = z8;
                    i13 |= c5155q.m8522h(z9) ? 131072 : 65536;
                    if ((1572864 & i11) == 0) {
                        i13 |= c5155q.m8516e(i9) ? 1048576 : 524288;
                    }
                    i17 = i12 & 128;
                    if (i17 == 0) {
                        i13 |= 12582912;
                    } else if ((12582912 & i11) == 0) {
                        i18 = i10;
                        i13 |= c5155q.m8516e(i18) ? 8388608 : 4194304;
                        if (((i13 | 100663296) & 38347923) == 38347922 || !c5155q.m8487E()) {
                            InterfaceC5042c interfaceC5042c5 = i23 != 0 ? null : interfaceC5042c2;
                            if (i14 != 0) {
                                i15 = 1;
                            }
                            boolean z13 = i16 != 0 ? true : z9;
                            if (i17 != 0) {
                                i18 = 1;
                            }
                            AbstractC5779a.m9582Z(i18, i9);
                            if (c5155q.m8530l(AbstractC3111H.f11141a) != null) {
                                throw new ClassCastException();
                            }
                            c5155q.m8506Y(-1588686502);
                            c5155q.m8536q(false);
                            if (interfaceC5042c5 != null) {
                                c5155q.m8506Y(-1588564052);
                                int i24 = i15;
                                int i25 = i18;
                                mo483j = m7880X(AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071), new C3625f(str, null, 6), c3617m, interfaceC5042c5, i24, z13, i9, i25, (InterfaceC4859h) c5155q.m8530l(AbstractC1652w0.f5729i), null, null, null);
                                interfaceC5042c3 = interfaceC5042c5;
                                c5155q.m8536q(false);
                                i20 = i24;
                                z10 = z13;
                                i19 = i25;
                                z11 = true;
                            } else {
                                int i26 = i15;
                                int i27 = i18;
                                interfaceC5042c3 = interfaceC5042c5;
                                c5155q.m8506Y(-1587866335);
                                z10 = z13;
                                i19 = i27;
                                z11 = true;
                                i20 = i26;
                                mo483j = AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071).mo483j(new TextStringSimpleElement(str, c3617m, (InterfaceC4859h) c5155q.m8530l(AbstractC1652w0.f5729i), i26, z10, i9, i19));
                                c5155q.m8536q(false);
                            }
                            C1833U c1833u = C1833U.f6562a;
                            int i28 = c5155q.f20740P;
                            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
                            InterfaceC5142j0 m8533n = c5155q.m8533n();
                            InterfaceC1392l.f4899d.getClass();
                            C1388j c1388j = C1390k.f4891b;
                            c5155q.m8513c0();
                            if (c5155q.f20739O) {
                                c5155q.m8532m(c1388j);
                            } else {
                                c5155q.m8531l0();
                            }
                            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c1833u);
                            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                            C1386i c1386i = C1390k.f4896g;
                            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i28))) {
                                AbstractC10303E.m16437A(i28, c5155q, i28, c1386i);
                            }
                            c5155q.m8536q(z11);
                            int i29 = i20;
                            z12 = z10;
                            i21 = i29;
                            i22 = i19;
                            interfaceC5042c4 = interfaceC5042c3;
                        } else {
                            c5155q.m8500S();
                            interfaceC5042c4 = interfaceC5042c2;
                            i21 = i15;
                            z12 = z9;
                            i22 = i18;
                        }
                        C5154p0 m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            m8541v.f20721d = new C1865k(str, interfaceC7738q, c3617m, interfaceC5042c4, i21, z12, i9, i22, i11, i12);
                            return;
                        }
                        return;
                    }
                    i18 = i10;
                    if (((i13 | 100663296) & 38347923) == 38347922) {
                    }
                    if (i23 != 0) {
                    }
                    if (i14 != 0) {
                    }
                    if (i16 != 0) {
                    }
                    if (i17 != 0) {
                    }
                    AbstractC5779a.m9582Z(i18, i9);
                    if (c5155q.m8530l(AbstractC3111H.f11141a) != null) {
                    }
                }
                z9 = z8;
                if ((1572864 & i11) == 0) {
                }
                i17 = i12 & 128;
                if (i17 == 0) {
                }
                i18 = i10;
                if (((i13 | 100663296) & 38347923) == 38347922) {
                }
                if (i23 != 0) {
                }
                if (i14 != 0) {
                }
                if (i16 != 0) {
                }
                if (i17 != 0) {
                }
                AbstractC5779a.m9582Z(i18, i9);
                if (c5155q.m8530l(AbstractC3111H.f11141a) != null) {
                }
            }
            i15 = i8;
            i16 = i12 & 32;
            if (i16 != 0) {
            }
            z9 = z8;
            if ((1572864 & i11) == 0) {
            }
            i17 = i12 & 128;
            if (i17 == 0) {
            }
            i18 = i10;
            if (((i13 | 100663296) & 38347923) == 38347922) {
            }
            if (i23 != 0) {
            }
            if (i14 != 0) {
            }
            if (i16 != 0) {
            }
            if (i17 != 0) {
            }
            AbstractC5779a.m9582Z(i18, i9);
            if (c5155q.m8530l(AbstractC3111H.f11141a) != null) {
            }
        }
        interfaceC5042c2 = interfaceC5042c;
        i14 = i12 & 16;
        if (i14 == 0) {
        }
        i15 = i8;
        i16 = i12 & 32;
        if (i16 != 0) {
        }
        z9 = z8;
        if ((1572864 & i11) == 0) {
        }
        i17 = i12 & 128;
        if (i17 == 0) {
        }
        i18 = i10;
        if (((i13 | 100663296) & 38347923) == 38347922) {
        }
        if (i23 != 0) {
        }
        if (i14 != 0) {
        }
        if (i16 != 0) {
        }
        if (i17 != 0) {
        }
        AbstractC5779a.m9582Z(i18, i9);
        if (c5155q.m8530l(AbstractC3111H.f11141a) != null) {
        }
    }

    /* renamed from: i */
    public static final void m7888i(C0148v c0148v, C5155q c5155q, int i8) {
        C5155q c5155q2;
        C0148v c0148v2;
        C0148v c0148v3 = c0148v;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(294589392);
        int i9 = i8 | (c5155q3.m8520g(c0148v3) ? 4 : 2);
        if ((i9 & 3) == 2 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            c5155q2 = c5155q3;
            c0148v2 = c0148v3;
        } else {
            C7066h m6321a0 = AbstractC3487a.m6321a0(c5155q3);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c0148v3.m19616b().f52309e, c5155q3);
            Object obj = (Collection) ((List) m8606z.getValue());
            boolean booleanValue = ((Boolean) c5155q3.m8530l(AbstractC1555K0.f5456a)).booleanValue();
            boolean m8520g = c5155q3.m8520g(obj);
            Object m8497O = c5155q3.m8497O();
            Object obj2 = C5145l.f20694a;
            Object obj3 = m8497O;
            if (m8520g || m8497O == obj2) {
                C7365r c7365r = new C7365r();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : (Iterable) obj) {
                    C12391m c12391m = (C12391m) obj4;
                    if (booleanValue || c12391m.f52296t.f24891d.compareTo(EnumC6223p.f24879p) >= 0) {
                        arrayList.add(obj4);
                    }
                }
                c7365r.addAll(arrayList);
                c5155q3.m8525i0(c7365r);
                obj3 = c7365r;
            }
            C7365r c7365r2 = (C7365r) obj3;
            m7892m(c7365r2, (List) m8606z.getValue(), c5155q3, 0);
            InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(c0148v3.m19616b().f52310f, c5155q3);
            Object m8497O2 = c5155q3.m8497O();
            if (m8497O2 == obj2) {
                m8497O2 = new C7365r();
                c5155q3.m8525i0(m8497O2);
            }
            C7365r c7365r3 = (C7365r) m8497O2;
            c5155q3.m8506Y(1361037007);
            ListIterator listIterator = c7365r2.listIterator();
            C5155q c5155q4 = c5155q3;
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    break;
                }
                C12391m c12391m2 = (C12391m) c1325c.next();
                AbstractC12403y abstractC12403y = c12391m2.f52290n;
                AbstractC5444k.m9026f(abstractC12403y, "null cannot be cast to non-null type androidx.navigation.compose.DialogNavigator.Destination");
                C0147u c0147u = (C0147u) abstractC12403y;
                boolean m8524i = ((i9 & 14) == 4) | c5155q4.m8524i(c12391m2);
                Object m8497O3 = c5155q4.m8497O();
                if (m8524i || m8497O3 == obj2) {
                    m8497O3 = new C0137k(c0148v3, 0, c12391m2);
                    c5155q4.m8525i0(m8497O3);
                }
                C7388o m369l = c0147u.m369l();
                C7066h c7066h = m6321a0;
                C6928a m12224b = AbstractC6929b.m12224b(1129586364, new C0141o(c12391m2, c0148v3, m6321a0, c7365r3, c0147u), c5155q4);
                C5155q c5155q5 = c5155q4;
                AbstractC6463r.m11186f((InterfaceC5040a) m8497O3, m369l, m12224b, c5155q5, 384, 0);
                c0148v3 = c0148v;
                c7365r3 = c7365r3;
                c5155q4 = c5155q5;
                m6321a0 = c7066h;
            }
            C7365r c7365r4 = c7365r3;
            c5155q2 = c5155q4;
            c0148v2 = c0148v3;
            c5155q2.m8536q(false);
            Set set = (Set) m8606z2.getValue();
            boolean m8520g2 = c5155q2.m8520g(m8606z2) | ((i9 & 14) == 4);
            Object m8497O4 = c5155q2.m8497O();
            if (m8520g2 || m8497O4 == obj2) {
                m8497O4 = new C0142p(m8606z2, c0148v2, c7365r4, null);
                c5155q2.m8525i0(m8497O4);
            }
            AbstractC5157r.m8586h(set, c7365r4, (InterfaceC5044e) m8497O4, c5155q2);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0143q(c0148v2, i8, 0);
        }
    }

    /* renamed from: j */
    public static final void m7889j(InterfaceC7738q interfaceC7738q, C3625f c3625f, C4317X c4317x, boolean z8, C1119A c1119a, C3617M c3617m, int i8, boolean z9, int i9, int i10, InterfaceC4859h interfaceC4859h, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i11, int i12) {
        int i13;
        int i14;
        C1832T0 c1832t0;
        InterfaceC5040a interfaceC5040a;
        C0911j c0911j;
        InterfaceC5040a interfaceC5040a2;
        InterfaceC5122Z interfaceC5122Z;
        InterfaceC5042c interfaceC5042c2;
        Object c1834u0;
        boolean z10;
        c5155q.m8509a0(645129368);
        if ((i11 & 6) == 0) {
            i13 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c5155q.m8520g(c3625f) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c5155q.m8524i(c4317x) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c5155q.m8522h(z8) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c5155q.m8524i(c1119a) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i13 |= c5155q.m8520g(c3617m) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c5155q.m8516e(i8) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c5155q.m8522h(z9) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c5155q.m8516e(i9) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= c5155q.m8516e(i10) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = i12 | (c5155q.m8524i(interfaceC4859h) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c5155q.m8524i(null) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= c5155q.m8524i(null) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c5155q.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        int i15 = i14;
        if ((i13 & 306783379) == 306783378 && (i15 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean m19548y = AbstractC12295c.m19548y(c3625f);
            Object obj = C5145l.f20694a;
            if (m19548y) {
                c5155q.m8506Y(-619323167);
                boolean z11 = (i13 & 112) == 32;
                Object m8497O = c5155q.m8497O();
                if (z11 || m8497O == obj) {
                    m8497O = new C1832T0(c3625f);
                    c5155q.m8525i0(m8497O);
                }
                c1832t0 = (C1832T0) m8497O;
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-619265198);
                c5155q.m8536q(false);
                c1832t0 = null;
            }
            if (AbstractC12295c.m19548y(c3625f)) {
                c5155q.m8506Y(-619074547);
                boolean m8520g = ((i13 & 112) == 32) | c5155q.m8520g(c1832t0);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g || m8497O2 == obj) {
                    m8497O2 = new C0137k(c1832t0, 7, c3625f);
                    c5155q.m8525i0(m8497O2);
                }
                interfaceC5040a = (InterfaceC5040a) m8497O2;
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-618966357);
                boolean z12 = (i13 & 112) == 32;
                Object m8497O3 = c5155q.m8497O();
                if (z12 || m8497O3 == obj) {
                    m8497O3 = new C0399L(4, c3625f);
                    c5155q.m8525i0(m8497O3);
                }
                interfaceC5040a = (InterfaceC5040a) m8497O3;
                c5155q.m8536q(false);
            }
            InterfaceC5040a interfaceC5040a3 = interfaceC5040a;
            if (z8) {
                c0911j = AbstractC1857g.f6626a;
                interfaceC5040a2 = interfaceC5040a3;
            } else {
                interfaceC5040a2 = interfaceC5040a3;
                c0911j = new C0911j(null, null);
            }
            List list = (List) c0911j.f3268m;
            List list2 = (List) c0911j.f3269n;
            if (z8) {
                c5155q.m8506Y(-618671702);
                Object m8497O4 = c5155q.m8497O();
                if (m8497O4 == obj) {
                    m8497O4 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                interfaceC5122Z = (InterfaceC5122Z) m8497O4;
            } else {
                c5155q.m8506Y(-618591630);
                c5155q.m8536q(false);
                interfaceC5122Z = null;
            }
            if (z8) {
                c5155q.m8506Y(-618506565);
                boolean m8520g2 = c5155q.m8520g(interfaceC5122Z);
                Object m8497O5 = c5155q.m8497O();
                if (m8520g2 || m8497O5 == obj) {
                    m8497O5 = new C1867l(1, interfaceC5122Z);
                    c5155q.m8525i0(m8497O5);
                }
                c5155q.m8536q(false);
                interfaceC5042c2 = (InterfaceC5042c) m8497O5;
            } else {
                c5155q.m8506Y(-618442830);
                c5155q.m8536q(false);
                interfaceC5042c2 = null;
            }
            InterfaceC7738q m10267b = AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 131071);
            C3625f c3625f2 = (C3625f) interfaceC5040a2.mo15a();
            int i16 = i13;
            boolean m8524i = ((i13 & 896) == 256) | c5155q.m8524i(c1832t0);
            Object m8497O6 = c5155q.m8497O();
            if (m8524i || m8497O6 == obj) {
                m8497O6 = new C0208P(c1832t0, 11, c4317x);
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC7738q m7880X = m7880X(m10267b, c3625f2, c3617m, (InterfaceC5042c) m8497O6, i8, z9, i9, i10, interfaceC4859h, list, interfaceC5042c2, interfaceC5042c);
            if (z8) {
                c5155q.m8506Y(-617202116);
                boolean m8524i2 = c5155q.m8524i(c1832t0);
                Object m8497O7 = c5155q.m8497O();
                if (m8524i2 || m8497O7 == obj) {
                    m8497O7 = new C1871n(c1832t0, 1);
                    c5155q.m8525i0(m8497O7);
                }
                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O7;
                boolean m8520g3 = c5155q.m8520g(interfaceC5122Z);
                Object m8497O8 = c5155q.m8497O();
                if (m8520g3 || m8497O8 == obj) {
                    m8497O8 = new C0510r(1, interfaceC5122Z);
                    c5155q.m8525i0(m8497O8);
                }
                c1834u0 = new C1834U0(interfaceC5040a4, 0, (InterfaceC5040a) m8497O8);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-617362851);
                boolean m8524i3 = c5155q.m8524i(c1832t0);
                Object m8497O9 = c5155q.m8497O();
                if (m8524i3 || m8497O9 == obj) {
                    m8497O9 = new C1871n(c1832t0, 0);
                    c5155q.m8525i0(m8497O9);
                }
                c1834u0 = new C1866k0(0, (InterfaceC5040a) m8497O9);
                c5155q.m8536q(false);
            }
            int i17 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m7880X);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a5 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a5);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c1834u0);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q, i17, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            if (c1832t0 == null) {
                c5155q.m8506Y(-515480539);
                z10 = false;
            } else {
                z10 = false;
                c5155q.m8506Y(537560924);
                c1832t0.m3880a(0, c5155q);
            }
            c5155q.m8536q(z10);
            if (list2 == null) {
                c5155q.m8506Y(-515428893);
            } else {
                c5155q.m8506Y(-515428892);
                AbstractC1857g.m3916a(c3625f, list2, c5155q, (i16 >> 3) & 14);
            }
            c5155q.m8536q(z10);
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1873o(interfaceC7738q, c3625f, c4317x, z8, c1119a, c3617m, i8, z9, i9, i10, interfaceC4859h, interfaceC5042c, i11, i12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016b  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7890k(InterfaceC7738q interfaceC7738q, C0396I c0396i, InterfaceC0251q0 interfaceC0251q0, boolean z8, boolean z9, InterfaceC11990a0 interfaceC11990a0, boolean z10, C7728g c7728g, InterfaceC0232h interfaceC0232h, C7729h c7729h, InterfaceC0226e interfaceC0226e, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8, int i9, int i10) {
        int i11;
        int i12;
        InterfaceC0232h interfaceC0232h2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        C7728g c7728g2;
        C7729h c7729h2;
        InterfaceC0226e interfaceC0226e2;
        boolean z11;
        Object m8497O;
        Object obj;
        InterfaceC6564c interfaceC6564c;
        boolean z12;
        Object m8497O2;
        Object m8497O3;
        int i19;
        boolean m8520g;
        Object c0420t;
        C7728g c7728g3;
        int i20;
        int i21;
        C0396I c0396i2;
        InterfaceC6564c interfaceC6564c2;
        InterfaceC0232h interfaceC0232h3;
        InterfaceC0226e interfaceC0226e3;
        int i22;
        boolean z13;
        boolean z14;
        Object m8497O4;
        InterfaceC0232h interfaceC0232h4;
        C7728g c7728g4;
        C7729h c7729h3;
        InterfaceC0226e interfaceC0226e4;
        C5154p0 m8541v;
        c5155q.m8509a0(620764179);
        if ((i8 & 6) == 0) {
            i11 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i11 = i8;
        }
        if ((i8 & 48) == 0) {
            i11 |= c5155q.m8520g(c0396i) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i11 |= c5155q.m8520g(interfaceC0251q0) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i11 |= c5155q.m8522h(z8) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i11 |= c5155q.m8522h(z9) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i11 |= c5155q.m8520g(interfaceC11990a0) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i11 |= c5155q.m8522h(z10) ? 1048576 : 524288;
        }
        int i23 = i11 | 12582912;
        int i24 = i10 & 256;
        if (i24 != 0) {
            i23 = i11 | 113246208;
        } else if ((i8 & 100663296) == 0) {
            i23 |= c5155q.m8520g(c7728g) ? 67108864 : 33554432;
            i12 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i12 == 0) {
                i23 |= 805306368;
                interfaceC0232h2 = interfaceC0232h;
            } else {
                interfaceC0232h2 = interfaceC0232h;
                if ((i8 & 805306368) == 0) {
                    i23 |= c5155q.m8520g(interfaceC0232h2) ? 536870912 : 268435456;
                }
            }
            i13 = i23;
            i14 = i10 & 1024;
            if (i14 == 0) {
                i16 = i9 | 6;
                i15 = i14;
            } else if ((i9 & 6) == 0) {
                i15 = i14;
                i16 = i9 | (c5155q.m8520g(c7729h) ? 4 : 2);
            } else {
                i15 = i14;
                i16 = i9;
            }
            i17 = i10 & 2048;
            if (i17 == 0) {
                i16 |= 48;
            } else if ((i9 & 48) == 0) {
                i16 |= c5155q.m8520g(interfaceC0226e) ? 32 : 16;
            }
            if ((i9 & 384) == 0) {
                i16 |= c5155q.m8524i(interfaceC5042c) ? 256 : 128;
            }
            i18 = i16;
            if ((i13 & 306783379) != 306783378 && (i18 & 147) == 146 && c5155q.m8487E()) {
                c5155q.m8500S();
                c7728g4 = c7728g;
                c7729h3 = c7729h;
                interfaceC0226e4 = interfaceC0226e;
                interfaceC0232h4 = interfaceC0232h2;
            } else {
                c7728g2 = i24 == 0 ? null : c7728g;
                if (i12 != 0) {
                    interfaceC0232h2 = null;
                }
                c7729h2 = i15 == 0 ? null : c7729h;
                interfaceC0226e2 = i17 == 0 ? null : interfaceC0226e;
                int i25 = (i13 >> 3) & 14;
                int i26 = i25 | ((i18 >> 3) & 112);
                InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
                z11 = (((i26 & 14) ^ 6) <= 4 && c5155q.m8520g(c0396i)) || (i26 & 6) == 4;
                m8497O = c5155q.m8497O();
                obj = C5145l.f20694a;
                if (!z11 || m8497O == obj) {
                    C0404d c0404d = new C0404d();
                    c0404d.f1395a = AbstractC5157r.m8562Q(Integer.MAX_VALUE);
                    c0404d.f1396b = AbstractC5157r.m8562Q(Integer.MAX_VALUE);
                    C5112U c5112u = C5112U.f20649p;
                    m8497O = new C0416p(0, 0, InterfaceC5113U0.class, AbstractC5157r.m8553H(new C0417q(AbstractC5157r.m8553H(new C0126S(1, m8571Z), c5112u), c0396i, c0404d, 0), c5112u), "value", "getValue()Ljava/lang/Object;");
                    c5155q.m8525i0(m8497O);
                }
                interfaceC6564c = (InterfaceC6564c) m8497O;
                int i27 = i25 | ((i13 >> 9) & 112);
                z12 = ((((i27 & 112) ^ 48) <= 32 && c5155q.m8522h(z9)) || (i27 & 48) == 32) | ((((i27 & 14) ^ 6) <= 4 && c5155q.m8520g(c0396i)) || (i27 & 6) == 4);
                m8497O2 = c5155q.m8497O();
                if (!z12 || m8497O2 == obj) {
                    m8497O2 = new C0405e(c0396i, z9, 0);
                    c5155q.m8525i0(m8497O2);
                }
                InterfaceC0680f0 interfaceC0680f0 = (InterfaceC0680f0) m8497O2;
                m8497O3 = c5155q.m8497O();
                if (m8497O3 == obj) {
                    m8497O3 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
                }
                C10207e c10207e = ((C5171y) m8497O3).f20858m;
                InterfaceC10501I interfaceC10501I = (InterfaceC10501I) c5155q.m8530l(AbstractC1652w0.f5725e);
                boolean z15 = !((Boolean) c5155q.m8530l(AbstractC1652w0.f5740t)).booleanValue();
                i19 = i13 & 7168;
                int i28 = i13 >> 6;
                int i29 = i18 << 21;
                int i30 = (i13 & 65520) | (i28 & 458752) | (i28 & 3670016) | (i29 & 29360128) | (i29 & 234881024) | (i13 & 1879048192);
                m8520g = ((((1879048192 & i30) ^ 805306368) <= 536870912 && c5155q.m8520g(interfaceC0232h2)) || (i30 & 805306368) == 536870912) | ((((i30 & 896) ^ 384) <= 256 && c5155q.m8520g(interfaceC0251q0)) || (i30 & 384) == 256) | ((((i30 & 112) ^ 48) <= 32 && c5155q.m8520g(c0396i)) || (i30 & 48) == 32) | ((((i30 & 7168) ^ 3072) <= 2048 && c5155q.m8522h(z8)) || (i30 & 3072) == 2048) | ((((57344 & i30) ^ 24576) <= 16384 && c5155q.m8522h(z9)) || (i30 & 24576) == 16384) | ((((i30 & 3670016) ^ 1572864) <= 1048576 && c5155q.m8520g(c7728g2)) || (i30 & 1572864) == 1048576) | ((((i30 & 29360128) ^ 12582912) <= 8388608 && c5155q.m8520g(c7729h2)) || (i30 & 12582912) == 8388608) | ((((i30 & 234881024) ^ 100663296) <= 67108864 && c5155q.m8520g(interfaceC0226e2)) || (i30 & 100663296) == 67108864) | c5155q.m8520g(interfaceC10501I) | c5155q.m8522h(z15);
                Object m8497O5 = c5155q.m8497O();
                if (!m8520g || m8497O5 == obj) {
                    InterfaceC0232h interfaceC0232h5 = interfaceC0232h2;
                    c7728g3 = c7728g2;
                    i20 = i19;
                    i21 = 4;
                    c0420t = new C0420t(c0396i, z9, interfaceC0251q0, z8, interfaceC6564c, interfaceC0232h5, interfaceC0226e2, z15, c10207e, interfaceC10501I, c7728g3, c7729h2);
                    c0396i2 = c0396i;
                    interfaceC6564c2 = interfaceC6564c;
                    interfaceC0232h3 = interfaceC0232h5;
                    interfaceC0226e3 = interfaceC0226e2;
                    c5155q.m8525i0(c0420t);
                } else {
                    c0396i2 = c0396i;
                    c0420t = m8497O5;
                    interfaceC0226e3 = interfaceC0226e2;
                    interfaceC0232h3 = interfaceC0232h2;
                    i20 = i19;
                    i21 = 4;
                    interfaceC6564c2 = interfaceC6564c;
                    c7728g3 = c7728g2;
                }
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) c0420t;
                EnumC11999d0 enumC11999d0 = !z9 ? EnumC11999d0.f50656m : EnumC11999d0.f50657n;
                InterfaceC7738q m10239a = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0396i2.f1352l).mo483j(c0396i2.f1353m), interfaceC6564c2, interfaceC0680f0, enumC11999d0, z10, z8);
                InterfaceC6564c interfaceC6564c3 = interfaceC6564c2;
                i22 = i25 | ((i13 >> 18) & 112);
                boolean z16 = (((i22 & 14) ^ 6) <= i21 && c5155q.m8520g(c0396i2)) || (i22 & 6) == i21;
                if (((i22 & 112) ^ 48) > 32 && c5155q.m8516e(0)) {
                    z13 = true;
                    z14 = z16 | z13;
                    m8497O4 = c5155q.m8497O();
                    if (!z14 || m8497O4 == obj) {
                        m8497O4 = new C0407g(c0396i2);
                        c5155q.m8525i0(m8497O4);
                    }
                    AbstractC0653J.m1517d(interfaceC6564c3, AbstractC10102f.m16077y0(AbstractC0653J.m1526p(m10239a, (C0407g) m8497O4, c0396i2.f1355o, z8, (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z10, c5155q, 512 | i20 | (i13 & 3670016)).mo483j(c0396i2.f1354n.f24433k), c0396i, enumC11999d0, z10, z8, interfaceC11990a0, c0396i2.f1347g, null, c5155q, 64), c0396i.f1356p, interfaceC5044e, c5155q, 0);
                    interfaceC0232h4 = interfaceC0232h3;
                    c7728g4 = c7728g3;
                    c7729h3 = c7729h2;
                    interfaceC0226e4 = interfaceC0226e3;
                }
                z13 = false;
                z14 = z16 | z13;
                m8497O4 = c5155q.m8497O();
                if (!z14) {
                }
                m8497O4 = new C0407g(c0396i2);
                c5155q.m8525i0(m8497O4);
                AbstractC0653J.m1517d(interfaceC6564c3, AbstractC10102f.m16077y0(AbstractC0653J.m1526p(m10239a, (C0407g) m8497O4, c0396i2.f1355o, z8, (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z10, c5155q, 512 | i20 | (i13 & 3670016)).mo483j(c0396i2.f1354n.f24433k), c0396i, enumC11999d0, z10, z8, interfaceC11990a0, c0396i2.f1347g, null, c5155q, 64), c0396i.f1356p, interfaceC5044e, c5155q, 0);
                interfaceC0232h4 = interfaceC0232h3;
                c7728g4 = c7728g3;
                c7729h3 = c7729h2;
                interfaceC0226e4 = interfaceC0226e3;
            }
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
                m8541v.f20721d = new C0418r(interfaceC7738q, c0396i, interfaceC0251q0, z8, z9, interfaceC11990a0, z10, c7728g4, interfaceC0232h4, c7729h3, interfaceC0226e4, interfaceC5042c, i8, i9, i10);
                return;
            }
            return;
        }
        i12 = i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i12 == 0) {
        }
        i13 = i23;
        i14 = i10 & 1024;
        if (i14 == 0) {
        }
        i17 = i10 & 2048;
        if (i17 == 0) {
        }
        if ((i9 & 384) == 0) {
        }
        i18 = i16;
        if ((i13 & 306783379) != 306783378) {
        }
        if (i24 == 0) {
        }
        if (i12 != 0) {
        }
        if (i15 == 0) {
        }
        if (i17 == 0) {
        }
        int i252 = (i13 >> 3) & 14;
        int i262 = i252 | ((i18 >> 3) & 112);
        InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
        if (((i262 & 14) ^ 6) <= 4) {
        }
        m8497O = c5155q.m8497O();
        obj = C5145l.f20694a;
        if (!z11) {
        }
        C0404d c0404d2 = new C0404d();
        c0404d2.f1395a = AbstractC5157r.m8562Q(Integer.MAX_VALUE);
        c0404d2.f1396b = AbstractC5157r.m8562Q(Integer.MAX_VALUE);
        C5112U c5112u2 = C5112U.f20649p;
        m8497O = new C0416p(0, 0, InterfaceC5113U0.class, AbstractC5157r.m8553H(new C0417q(AbstractC5157r.m8553H(new C0126S(1, m8571Z2), c5112u2), c0396i, c0404d2, 0), c5112u2), "value", "getValue()Ljava/lang/Object;");
        c5155q.m8525i0(m8497O);
        interfaceC6564c = (InterfaceC6564c) m8497O;
        int i272 = i252 | ((i13 >> 9) & 112);
        if (((i272 & 14) ^ 6) <= 4) {
        }
        z12 = ((((i272 & 112) ^ 48) <= 32 && c5155q.m8522h(z9)) || (i272 & 48) == 32) | ((((i272 & 14) ^ 6) <= 4 && c5155q.m8520g(c0396i)) || (i272 & 6) == 4);
        m8497O2 = c5155q.m8497O();
        if (!z12) {
        }
        m8497O2 = new C0405e(c0396i, z9, 0);
        c5155q.m8525i0(m8497O2);
        InterfaceC0680f0 interfaceC0680f02 = (InterfaceC0680f0) m8497O2;
        m8497O3 = c5155q.m8497O();
        if (m8497O3 == obj) {
        }
        C10207e c10207e2 = ((C5171y) m8497O3).f20858m;
        InterfaceC10501I interfaceC10501I2 = (InterfaceC10501I) c5155q.m8530l(AbstractC1652w0.f5725e);
        boolean z152 = !((Boolean) c5155q.m8530l(AbstractC1652w0.f5740t)).booleanValue();
        i19 = i13 & 7168;
        int i282 = i13 >> 6;
        int i292 = i18 << 21;
        int i302 = (i13 & 65520) | (i282 & 458752) | (i282 & 3670016) | (i292 & 29360128) | (i292 & 234881024) | (i13 & 1879048192);
        if (((i302 & 112) ^ 48) <= 32) {
        }
        m8520g = ((((1879048192 & i302) ^ 805306368) <= 536870912 && c5155q.m8520g(interfaceC0232h2)) || (i302 & 805306368) == 536870912) | ((((i302 & 896) ^ 384) <= 256 && c5155q.m8520g(interfaceC0251q0)) || (i302 & 384) == 256) | ((((i302 & 112) ^ 48) <= 32 && c5155q.m8520g(c0396i)) || (i302 & 48) == 32) | ((((i302 & 7168) ^ 3072) <= 2048 && c5155q.m8522h(z8)) || (i302 & 3072) == 2048) | ((((57344 & i302) ^ 24576) <= 16384 && c5155q.m8522h(z9)) || (i302 & 24576) == 16384) | ((((i302 & 3670016) ^ 1572864) <= 1048576 && c5155q.m8520g(c7728g2)) || (i302 & 1572864) == 1048576) | ((((i302 & 29360128) ^ 12582912) <= 8388608 && c5155q.m8520g(c7729h2)) || (i302 & 12582912) == 8388608) | ((((i302 & 234881024) ^ 100663296) <= 67108864 && c5155q.m8520g(interfaceC0226e2)) || (i302 & 100663296) == 67108864) | c5155q.m8520g(interfaceC10501I2) | c5155q.m8522h(z152);
        Object m8497O52 = c5155q.m8497O();
        if (m8520g) {
        }
        InterfaceC0232h interfaceC0232h52 = interfaceC0232h2;
        c7728g3 = c7728g2;
        i20 = i19;
        i21 = 4;
        c0420t = new C0420t(c0396i, z9, interfaceC0251q0, z8, interfaceC6564c, interfaceC0232h52, interfaceC0226e2, z152, c10207e2, interfaceC10501I2, c7728g3, c7729h2);
        c0396i2 = c0396i;
        interfaceC6564c2 = interfaceC6564c;
        interfaceC0232h3 = interfaceC0232h52;
        interfaceC0226e3 = interfaceC0226e2;
        c5155q.m8525i0(c0420t);
        InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) c0420t;
        EnumC11999d0 enumC11999d02 = !z9 ? EnumC11999d0.f50656m : EnumC11999d0.f50657n;
        InterfaceC7738q m10239a2 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0396i2.f1352l).mo483j(c0396i2.f1353m), interfaceC6564c2, interfaceC0680f02, enumC11999d02, z10, z8);
        InterfaceC6564c interfaceC6564c32 = interfaceC6564c2;
        i22 = i252 | ((i13 >> 18) & 112);
        if (((i22 & 14) ^ 6) <= i21) {
        }
        if (((i22 & 112) ^ 48) > 32) {
            z13 = true;
            z14 = z16 | z13;
            m8497O4 = c5155q.m8497O();
            if (!z14) {
            }
            m8497O4 = new C0407g(c0396i2);
            c5155q.m8525i0(m8497O4);
            AbstractC0653J.m1517d(interfaceC6564c32, AbstractC10102f.m16077y0(AbstractC0653J.m1526p(m10239a2, (C0407g) m8497O4, c0396i2.f1355o, z8, (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l), enumC11999d02, z10, c5155q, 512 | i20 | (i13 & 3670016)).mo483j(c0396i2.f1354n.f24433k), c0396i, enumC11999d02, z10, z8, interfaceC11990a0, c0396i2.f1347g, null, c5155q, 64), c0396i.f1356p, interfaceC5044e2, c5155q, 0);
            interfaceC0232h4 = interfaceC0232h3;
            c7728g4 = c7728g3;
            c7729h3 = c7729h2;
            interfaceC0226e4 = interfaceC0226e3;
            m8541v = c5155q.m8541v();
            if (m8541v != null) {
            }
        }
        z13 = false;
        z14 = z16 | z13;
        m8497O4 = c5155q.m8497O();
        if (!z14) {
        }
        m8497O4 = new C0407g(c0396i2);
        c5155q.m8525i0(m8497O4);
        AbstractC0653J.m1517d(interfaceC6564c32, AbstractC10102f.m16077y0(AbstractC0653J.m1526p(m10239a2, (C0407g) m8497O4, c0396i2.f1355o, z8, (EnumC6458m) c5155q.m8530l(AbstractC1652w0.f5732l), enumC11999d02, z10, c5155q, 512 | i20 | (i13 & 3670016)).mo483j(c0396i2.f1354n.f24433k), c0396i, enumC11999d02, z10, z8, interfaceC11990a0, c0396i2.f1347g, null, c5155q, 64), c0396i.f1356p, interfaceC5044e2, c5155q, 0);
        interfaceC0232h4 = interfaceC0232h3;
        c7728g4 = c7728g3;
        c7729h3 = c7729h2;
        interfaceC0226e4 = interfaceC0226e3;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:176:0x02fe, code lost:
    
        if (r57.m8514d(r7) == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x033d, code lost:
    
        if (r57.m8520g(r14) == false) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0361, code lost:
    
        if (r57.m8516e(r2) == false) goto L238;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x037b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03fb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0427 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x049f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x032b  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7891l(InterfaceC7738q interfaceC7738q, C0966e c0966e, C0253r0 c0253r0, boolean z8, EnumC11999d0 enumC11999d0, C12286i c12286i, boolean z9, int i8, float f8, C0974m c0974m, C0962a c0962a, InterfaceC5042c interfaceC5042c, C7728g c7728g, C7729h c7729h, C12292o c12292o, C6928a c6928a, C5155q c5155q, int i9, int i10) {
        int i11;
        int i12;
        C7728g c7728g2;
        C7729h c7729h2;
        float f9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        C12292o c12292o2;
        boolean z14;
        int i13;
        boolean z15;
        boolean m8520g;
        Object c0946b;
        Object obj;
        int i14;
        int i15;
        int i16;
        int i17;
        C5155q c5155q2;
        C0966e c0966e2;
        InterfaceC6564c interfaceC6564c;
        boolean z16;
        boolean m8522h;
        Object m8497O;
        boolean z17;
        Object m8497O2;
        boolean m8520g2;
        Object m8497O3;
        boolean z18;
        Object m8497O4;
        C0966e c0966e3;
        C0962a c0962a2;
        int i18 = i8;
        c5155q.m8509a0(538371694);
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q.m8520g(interfaceC7738q) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q.m8520g(c0966e) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q.m8520g(c0253r0) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q.m8522h(z8) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i11 |= c5155q.m8520g(enumC11999d0) ? 16384 : 8192;
        }
        if ((i9 & 196608) == 0) {
            i11 |= c5155q.m8520g(c12286i) ? 131072 : 65536;
        }
        if ((i9 & 1572864) == 0) {
            i11 |= c5155q.m8522h(z9) ? 1048576 : 524288;
        }
        if ((i9 & 12582912) == 0) {
            i11 |= c5155q.m8516e(i18) ? 8388608 : 4194304;
        }
        if ((i9 & 100663296) == 0) {
            i11 |= c5155q.m8514d(f8) ? 67108864 : 33554432;
        }
        if ((i9 & 805306368) == 0) {
            i11 |= c5155q.m8520g(c0974m) ? 536870912 : 268435456;
        }
        int i19 = i11;
        if ((i10 & 6) == 0) {
            i12 = i10 | (c5155q.m8524i(c0962a) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c5155q.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            c7728g2 = c7728g;
            i12 |= c5155q.m8520g(c7728g2) ? 256 : 128;
        } else {
            c7728g2 = c7728g;
        }
        if ((i10 & 3072) == 0) {
            c7729h2 = c7729h;
            i12 |= c5155q.m8520g(c7729h2) ? 2048 : 1024;
        } else {
            c7729h2 = c7729h;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c5155q.m8520g(c12292o) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c5155q.m8524i(c6928a) ? 131072 : 65536;
        }
        if ((i19 & 306783379) == 306783378 && (i12 & 74899) == 74898 && c5155q.m8487E()) {
            c5155q.m8500S();
            c0962a2 = c0962a;
            c0966e3 = c0966e;
        } else {
            if (i18 < 0) {
                throw new IllegalArgumentException(AbstractC10303E.m16467u(i18, "beyondViewportPageCount should be greater than or equal to 0, you selected ").toString());
            }
            int i20 = i19 & 112;
            boolean z19 = i20 == 32;
            Object m8497O5 = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (z19 || m8497O5 == obj2) {
                m8497O5 = new C0968g(c0966e, 1);
                c5155q.m8525i0(m8497O5);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O5;
            int i21 = i19 >> 3;
            int i22 = i21 & 14;
            int i23 = i12 >> 12;
            int i24 = i22 | (i23 & 112) | ((i12 << 3) & 896);
            InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(c6928a, c5155q);
            InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC5042c, c5155q);
            boolean m8520g3 = ((((i24 & 14) ^ 6) > 4 && c5155q.m8520g(c0966e)) || (i24 & 6) == 4) | c5155q.m8520g(m8571Z) | c5155q.m8520g(m8571Z2) | c5155q.m8520g(interfaceC5040a);
            Object m8497O6 = c5155q.m8497O();
            if (m8520g3 || m8497O6 == obj2) {
                C5112U c5112u = C5112U.f20649p;
                m8497O6 = new C0416p(0, 1, InterfaceC5113U0.class, AbstractC5157r.m8553H(new C0972k(AbstractC5157r.m8553H(new C0417q(m8571Z, m8571Z2, interfaceC5040a, 2), c5112u), 0, c0966e), c5112u), "value", "getValue()Ljava/lang/Object;");
                c5155q.m8525i0(m8497O6);
            }
            InterfaceC6564c interfaceC6564c2 = (InterfaceC6564c) m8497O6;
            Object m8497O7 = c5155q.m8497O();
            if (m8497O7 == obj2) {
                m8497O7 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O7).f20858m;
            boolean z20 = i20 == 32;
            Object m8497O8 = c5155q.m8497O();
            if (z20 || m8497O8 == obj2) {
                m8497O8 = new C0968g(c0966e, 0);
                c5155q.m8525i0(m8497O8);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O8;
            int i25 = i19 & 7168;
            int i26 = i19 >> 6;
            int i27 = (65520 & i19) | (i26 & 458752) | (i26 & 3670016) | (i26 & 29360128);
            int i28 = i12 << 18;
            int i29 = i27 | (i28 & 234881024) | (i28 & 1879048192);
            boolean z21 = ((((i29 & 896) ^ 384) > 256 && c5155q.m8520g(c0253r0)) || (i29 & 384) == 256) | ((((i29 & 112) ^ 48) > 32 && c5155q.m8520g(c0966e)) || (i29 & 48) == 32) | ((((i29 & 7168) ^ 3072) > 2048 && c5155q.m8522h(z8)) || (i29 & 3072) == 2048) | ((((57344 & i29) ^ 24576) > 16384 && c5155q.m8520g(enumC11999d0)) || (i29 & 24576) == 16384) | ((((234881024 & i29) ^ 100663296) > 67108864 && c5155q.m8520g(c7728g2)) || (i29 & 100663296) == 67108864) | ((((1879048192 & i29) ^ 805306368) > 536870912 && c5155q.m8520g(c7729h2)) || (i29 & 805306368) == 536870912);
            if (((i29 & 3670016) ^ 1572864) > 1048576) {
                f9 = f8;
            } else {
                f9 = f8;
            }
            if ((i29 & 1572864) != 1048576) {
                z10 = false;
                z11 = z10 | z21;
                if (((29360128 & i29) ^ 12582912) > 8388608 && c5155q.m8520g(c0974m)) {
                    z12 = z11;
                    z13 = true;
                    boolean z22 = z12 | z13;
                    if (((i23 & 14) ^ 6) > 4) {
                        c12292o2 = c12292o;
                    } else {
                        c12292o2 = c12292o;
                    }
                    if ((i23 & 6) != 4) {
                        z14 = false;
                        boolean m8520g4 = z22 | z14 | c5155q.m8520g(interfaceC5040a2);
                        if (((i29 & 458752) ^ 196608) <= 131072) {
                            i13 = i8;
                        } else {
                            i13 = i8;
                        }
                        if ((i29 & 196608) != 131072) {
                            z15 = false;
                            m8520g = m8520g4 | z15 | c5155q.m8520g(c10207e);
                            Object m8497O9 = c5155q.m8497O();
                            if (!m8520g || m8497O9 == obj2) {
                                i18 = i8;
                                obj = obj2;
                                i14 = i19;
                                i15 = i25;
                                i16 = 4;
                                i17 = i20;
                                c5155q2 = c5155q;
                                c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
                                c0966e2 = c0966e;
                                interfaceC6564c = interfaceC6564c2;
                                c5155q2.m8525i0(c0946b);
                            } else {
                                obj = obj2;
                                i18 = i13;
                                c0946b = m8497O9;
                                interfaceC6564c = interfaceC6564c2;
                                i14 = i19;
                                i15 = i25;
                                i16 = 4;
                                i17 = i20;
                                c5155q2 = c5155q;
                                c0966e2 = c0966e;
                            }
                            InterfaceC5044e interfaceC5044e = (InterfaceC5044e) c0946b;
                            EnumC11999d0 enumC11999d02 = EnumC11999d0.f50656m;
                            z16 = enumC11999d0 == enumC11999d02;
                            m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
                            m8497O = c5155q2.m8497O();
                            Object obj3 = obj;
                            if (!m8522h || m8497O == obj3) {
                                m8497O = new C0405e(c0966e2, z16, 1);
                                c5155q2.m8525i0(m8497O);
                            }
                            InterfaceC0680f0 interfaceC0680f0 = (InterfaceC0680f0) m8497O;
                            int i30 = i17;
                            z17 = (i30 == 32) | ((i14 & 458752) == 131072);
                            m8497O2 = c5155q2.m8497O();
                            if (!z17 || m8497O2 == obj3) {
                                m8497O2 = new C0961Q(c12286i, c0966e2);
                                c5155q2.m8525i0(m8497O2);
                            }
                            C0961Q c0961q = (C0961Q) m8497O2;
                            InterfaceC11998d interfaceC11998d = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
                            m8520g2 = (i30 == 32) | c5155q2.m8520g(interfaceC11998d);
                            m8497O3 = c5155q2.m8497O();
                            if (!m8520g2 || m8497O3 == obj3) {
                                m8497O3 = new C0976o(c0966e2, interfaceC11998d);
                                c5155q2.m8525i0(m8497O3);
                            }
                            C0976o c0976o = (C0976o) m8497O3;
                            InterfaceC7738q m10239a = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f0, enumC11999d0, z9, z8);
                            InterfaceC6564c interfaceC6564c3 = interfaceC6564c;
                            boolean z23 = enumC11999d0 == enumC11999d02;
                            C7735n c7735n = C7735n.f31624m;
                            InterfaceC7738q mo483j = z9 ? m10239a.mo483j(AbstractC3225m.m5612a(c7735n, false, new C0983v(z23, c0966e2, c10207e))) : m10239a.mo483j(c7735n);
                            int i31 = i22 | ((i14 >> 18) & 112);
                            z18 = ((((i31 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i31 & 6) == i16) | ((((i31 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i31 & 48) == 32);
                            m8497O4 = c5155q2.m8497O();
                            if (!z18 || m8497O4 == obj3) {
                                m8497O4 = new C0975n(c0966e2, i18);
                                c5155q2.m8525i0(m8497O4);
                            }
                            C0966e c0966e4 = c0966e2;
                            c0966e3 = c0966e4;
                            c0962a2 = c0962a;
                            AbstractC0653J.m1517d(interfaceC6564c3, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e4, enumC11999d0, z9, z8, c0961q, c0966e2.f3458q, c0976o, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e4, null, null, new C0971j(c0966e4, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e, c5155q, 0);
                        }
                        z15 = true;
                        m8520g = m8520g4 | z15 | c5155q.m8520g(c10207e);
                        Object m8497O92 = c5155q.m8497O();
                        if (m8520g) {
                        }
                        i18 = i8;
                        obj = obj2;
                        i14 = i19;
                        i15 = i25;
                        i16 = 4;
                        i17 = i20;
                        c5155q2 = c5155q;
                        c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
                        c0966e2 = c0966e;
                        interfaceC6564c = interfaceC6564c2;
                        c5155q2.m8525i0(c0946b);
                        InterfaceC5044e interfaceC5044e2 = (InterfaceC5044e) c0946b;
                        EnumC11999d0 enumC11999d022 = EnumC11999d0.f50656m;
                        if (enumC11999d0 == enumC11999d022) {
                        }
                        m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
                        m8497O = c5155q2.m8497O();
                        Object obj32 = obj;
                        if (!m8522h) {
                        }
                        m8497O = new C0405e(c0966e2, z16, 1);
                        c5155q2.m8525i0(m8497O);
                        InterfaceC0680f0 interfaceC0680f02 = (InterfaceC0680f0) m8497O;
                        int i302 = i17;
                        z17 = (i302 == 32) | ((i14 & 458752) == 131072);
                        m8497O2 = c5155q2.m8497O();
                        if (!z17) {
                        }
                        m8497O2 = new C0961Q(c12286i, c0966e2);
                        c5155q2.m8525i0(m8497O2);
                        C0961Q c0961q2 = (C0961Q) m8497O2;
                        InterfaceC11998d interfaceC11998d2 = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
                        m8520g2 = (i302 == 32) | c5155q2.m8520g(interfaceC11998d2);
                        m8497O3 = c5155q2.m8497O();
                        if (!m8520g2) {
                        }
                        m8497O3 = new C0976o(c0966e2, interfaceC11998d2);
                        c5155q2.m8525i0(m8497O3);
                        C0976o c0976o2 = (C0976o) m8497O3;
                        InterfaceC7738q m10239a2 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f02, enumC11999d0, z9, z8);
                        InterfaceC6564c interfaceC6564c32 = interfaceC6564c;
                        if (enumC11999d0 == enumC11999d022) {
                        }
                        C7735n c7735n2 = C7735n.f31624m;
                        if (z9) {
                        }
                        int i312 = i22 | ((i14 >> 18) & 112);
                        if (((i312 & 112) ^ 48) > 32) {
                            z18 = ((((i312 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i312 & 6) == i16) | ((((i312 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i312 & 48) == 32);
                            m8497O4 = c5155q2.m8497O();
                            if (!z18) {
                            }
                            m8497O4 = new C0975n(c0966e2, i18);
                            c5155q2.m8525i0(m8497O4);
                            C0966e c0966e42 = c0966e2;
                            c0966e3 = c0966e42;
                            c0962a2 = c0962a;
                            AbstractC0653J.m1517d(interfaceC6564c32, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e42, enumC11999d0, z9, z8, c0961q2, c0966e2.f3458q, c0976o2, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e42, null, null, new C0971j(c0966e42, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e2, c5155q, 0);
                        }
                        z18 = ((((i312 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i312 & 6) == i16) | ((((i312 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i312 & 48) == 32);
                        m8497O4 = c5155q2.m8497O();
                        if (!z18) {
                        }
                        m8497O4 = new C0975n(c0966e2, i18);
                        c5155q2.m8525i0(m8497O4);
                        C0966e c0966e422 = c0966e2;
                        c0966e3 = c0966e422;
                        c0962a2 = c0962a;
                        AbstractC0653J.m1517d(interfaceC6564c32, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e422, enumC11999d0, z9, z8, c0961q2, c0966e2.f3458q, c0976o2, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e422, null, null, new C0971j(c0966e422, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e2, c5155q, 0);
                    }
                    z14 = true;
                    boolean m8520g42 = z22 | z14 | c5155q.m8520g(interfaceC5040a2);
                    if (((i29 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i29 & 196608) != 131072) {
                    }
                    z15 = true;
                    m8520g = m8520g42 | z15 | c5155q.m8520g(c10207e);
                    Object m8497O922 = c5155q.m8497O();
                    if (m8520g) {
                    }
                    i18 = i8;
                    obj = obj2;
                    i14 = i19;
                    i15 = i25;
                    i16 = 4;
                    i17 = i20;
                    c5155q2 = c5155q;
                    c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
                    c0966e2 = c0966e;
                    interfaceC6564c = interfaceC6564c2;
                    c5155q2.m8525i0(c0946b);
                    InterfaceC5044e interfaceC5044e22 = (InterfaceC5044e) c0946b;
                    EnumC11999d0 enumC11999d0222 = EnumC11999d0.f50656m;
                    if (enumC11999d0 == enumC11999d0222) {
                    }
                    m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
                    m8497O = c5155q2.m8497O();
                    Object obj322 = obj;
                    if (!m8522h) {
                    }
                    m8497O = new C0405e(c0966e2, z16, 1);
                    c5155q2.m8525i0(m8497O);
                    InterfaceC0680f0 interfaceC0680f022 = (InterfaceC0680f0) m8497O;
                    int i3022 = i17;
                    z17 = (i3022 == 32) | ((i14 & 458752) == 131072);
                    m8497O2 = c5155q2.m8497O();
                    if (!z17) {
                    }
                    m8497O2 = new C0961Q(c12286i, c0966e2);
                    c5155q2.m8525i0(m8497O2);
                    C0961Q c0961q22 = (C0961Q) m8497O2;
                    InterfaceC11998d interfaceC11998d22 = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
                    m8520g2 = (i3022 == 32) | c5155q2.m8520g(interfaceC11998d22);
                    m8497O3 = c5155q2.m8497O();
                    if (!m8520g2) {
                    }
                    m8497O3 = new C0976o(c0966e2, interfaceC11998d22);
                    c5155q2.m8525i0(m8497O3);
                    C0976o c0976o22 = (C0976o) m8497O3;
                    InterfaceC7738q m10239a22 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f022, enumC11999d0, z9, z8);
                    InterfaceC6564c interfaceC6564c322 = interfaceC6564c;
                    if (enumC11999d0 == enumC11999d0222) {
                    }
                    C7735n c7735n22 = C7735n.f31624m;
                    if (z9) {
                    }
                    int i3122 = i22 | ((i14 >> 18) & 112);
                    z18 = ((((i3122 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i3122 & 6) == i16) | ((((i3122 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i3122 & 48) == 32);
                    m8497O4 = c5155q2.m8497O();
                    if (!z18) {
                    }
                    m8497O4 = new C0975n(c0966e2, i18);
                    c5155q2.m8525i0(m8497O4);
                    C0966e c0966e4222 = c0966e2;
                    c0966e3 = c0966e4222;
                    c0962a2 = c0962a;
                    AbstractC0653J.m1517d(interfaceC6564c322, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e4222, enumC11999d0, z9, z8, c0961q22, c0966e2.f3458q, c0976o22, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e4222, null, null, new C0971j(c0966e4222, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e22, c5155q, 0);
                }
                z12 = z11;
                if ((i29 & 12582912) != 8388608) {
                    z13 = false;
                    boolean z222 = z12 | z13;
                    if (((i23 & 14) ^ 6) > 4) {
                    }
                    if ((i23 & 6) != 4) {
                    }
                    z14 = true;
                    boolean m8520g422 = z222 | z14 | c5155q.m8520g(interfaceC5040a2);
                    if (((i29 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i29 & 196608) != 131072) {
                    }
                    z15 = true;
                    m8520g = m8520g422 | z15 | c5155q.m8520g(c10207e);
                    Object m8497O9222 = c5155q.m8497O();
                    if (m8520g) {
                    }
                    i18 = i8;
                    obj = obj2;
                    i14 = i19;
                    i15 = i25;
                    i16 = 4;
                    i17 = i20;
                    c5155q2 = c5155q;
                    c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
                    c0966e2 = c0966e;
                    interfaceC6564c = interfaceC6564c2;
                    c5155q2.m8525i0(c0946b);
                    InterfaceC5044e interfaceC5044e222 = (InterfaceC5044e) c0946b;
                    EnumC11999d0 enumC11999d02222 = EnumC11999d0.f50656m;
                    if (enumC11999d0 == enumC11999d02222) {
                    }
                    m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
                    m8497O = c5155q2.m8497O();
                    Object obj3222 = obj;
                    if (!m8522h) {
                    }
                    m8497O = new C0405e(c0966e2, z16, 1);
                    c5155q2.m8525i0(m8497O);
                    InterfaceC0680f0 interfaceC0680f0222 = (InterfaceC0680f0) m8497O;
                    int i30222 = i17;
                    z17 = (i30222 == 32) | ((i14 & 458752) == 131072);
                    m8497O2 = c5155q2.m8497O();
                    if (!z17) {
                    }
                    m8497O2 = new C0961Q(c12286i, c0966e2);
                    c5155q2.m8525i0(m8497O2);
                    C0961Q c0961q222 = (C0961Q) m8497O2;
                    InterfaceC11998d interfaceC11998d222 = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
                    m8520g2 = (i30222 == 32) | c5155q2.m8520g(interfaceC11998d222);
                    m8497O3 = c5155q2.m8497O();
                    if (!m8520g2) {
                    }
                    m8497O3 = new C0976o(c0966e2, interfaceC11998d222);
                    c5155q2.m8525i0(m8497O3);
                    C0976o c0976o222 = (C0976o) m8497O3;
                    InterfaceC7738q m10239a222 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f0222, enumC11999d0, z9, z8);
                    InterfaceC6564c interfaceC6564c3222 = interfaceC6564c;
                    if (enumC11999d0 == enumC11999d02222) {
                    }
                    C7735n c7735n222 = C7735n.f31624m;
                    if (z9) {
                    }
                    int i31222 = i22 | ((i14 >> 18) & 112);
                    z18 = ((((i31222 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i31222 & 6) == i16) | ((((i31222 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i31222 & 48) == 32);
                    m8497O4 = c5155q2.m8497O();
                    if (!z18) {
                    }
                    m8497O4 = new C0975n(c0966e2, i18);
                    c5155q2.m8525i0(m8497O4);
                    C0966e c0966e42222 = c0966e2;
                    c0966e3 = c0966e42222;
                    c0962a2 = c0962a;
                    AbstractC0653J.m1517d(interfaceC6564c3222, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e42222, enumC11999d0, z9, z8, c0961q222, c0966e2.f3458q, c0976o222, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e42222, null, null, new C0971j(c0966e42222, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e222, c5155q, 0);
                }
                z13 = true;
                boolean z2222 = z12 | z13;
                if (((i23 & 14) ^ 6) > 4) {
                }
                if ((i23 & 6) != 4) {
                }
                z14 = true;
                boolean m8520g4222 = z2222 | z14 | c5155q.m8520g(interfaceC5040a2);
                if (((i29 & 458752) ^ 196608) <= 131072) {
                }
                if ((i29 & 196608) != 131072) {
                }
                z15 = true;
                m8520g = m8520g4222 | z15 | c5155q.m8520g(c10207e);
                Object m8497O92222 = c5155q.m8497O();
                if (m8520g) {
                }
                i18 = i8;
                obj = obj2;
                i14 = i19;
                i15 = i25;
                i16 = 4;
                i17 = i20;
                c5155q2 = c5155q;
                c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
                c0966e2 = c0966e;
                interfaceC6564c = interfaceC6564c2;
                c5155q2.m8525i0(c0946b);
                InterfaceC5044e interfaceC5044e2222 = (InterfaceC5044e) c0946b;
                EnumC11999d0 enumC11999d022222 = EnumC11999d0.f50656m;
                if (enumC11999d0 == enumC11999d022222) {
                }
                m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
                m8497O = c5155q2.m8497O();
                Object obj32222 = obj;
                if (!m8522h) {
                }
                m8497O = new C0405e(c0966e2, z16, 1);
                c5155q2.m8525i0(m8497O);
                InterfaceC0680f0 interfaceC0680f02222 = (InterfaceC0680f0) m8497O;
                int i302222 = i17;
                z17 = (i302222 == 32) | ((i14 & 458752) == 131072);
                m8497O2 = c5155q2.m8497O();
                if (!z17) {
                }
                m8497O2 = new C0961Q(c12286i, c0966e2);
                c5155q2.m8525i0(m8497O2);
                C0961Q c0961q2222 = (C0961Q) m8497O2;
                InterfaceC11998d interfaceC11998d2222 = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
                m8520g2 = (i302222 == 32) | c5155q2.m8520g(interfaceC11998d2222);
                m8497O3 = c5155q2.m8497O();
                if (!m8520g2) {
                }
                m8497O3 = new C0976o(c0966e2, interfaceC11998d2222);
                c5155q2.m8525i0(m8497O3);
                C0976o c0976o2222 = (C0976o) m8497O3;
                InterfaceC7738q m10239a2222 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f02222, enumC11999d0, z9, z8);
                InterfaceC6564c interfaceC6564c32222 = interfaceC6564c;
                if (enumC11999d0 == enumC11999d022222) {
                }
                C7735n c7735n2222 = C7735n.f31624m;
                if (z9) {
                }
                int i312222 = i22 | ((i14 >> 18) & 112);
                z18 = ((((i312222 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i312222 & 6) == i16) | ((((i312222 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i312222 & 48) == 32);
                m8497O4 = c5155q2.m8497O();
                if (!z18) {
                }
                m8497O4 = new C0975n(c0966e2, i18);
                c5155q2.m8525i0(m8497O4);
                C0966e c0966e422222 = c0966e2;
                c0966e3 = c0966e422222;
                c0962a2 = c0962a;
                AbstractC0653J.m1517d(interfaceC6564c32222, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e422222, enumC11999d0, z9, z8, c0961q2222, c0966e2.f3458q, c0976o2222, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e422222, null, null, new C0971j(c0966e422222, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e2222, c5155q, 0);
            }
            z10 = true;
            z11 = z10 | z21;
            if (((29360128 & i29) ^ 12582912) > 8388608) {
                z12 = z11;
                z13 = true;
                boolean z22222 = z12 | z13;
                if (((i23 & 14) ^ 6) > 4) {
                }
                if ((i23 & 6) != 4) {
                }
                z14 = true;
                boolean m8520g42222 = z22222 | z14 | c5155q.m8520g(interfaceC5040a2);
                if (((i29 & 458752) ^ 196608) <= 131072) {
                }
                if ((i29 & 196608) != 131072) {
                }
                z15 = true;
                m8520g = m8520g42222 | z15 | c5155q.m8520g(c10207e);
                Object m8497O922222 = c5155q.m8497O();
                if (m8520g) {
                }
                i18 = i8;
                obj = obj2;
                i14 = i19;
                i15 = i25;
                i16 = 4;
                i17 = i20;
                c5155q2 = c5155q;
                c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
                c0966e2 = c0966e;
                interfaceC6564c = interfaceC6564c2;
                c5155q2.m8525i0(c0946b);
                InterfaceC5044e interfaceC5044e22222 = (InterfaceC5044e) c0946b;
                EnumC11999d0 enumC11999d0222222 = EnumC11999d0.f50656m;
                if (enumC11999d0 == enumC11999d0222222) {
                }
                m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
                m8497O = c5155q2.m8497O();
                Object obj322222 = obj;
                if (!m8522h) {
                }
                m8497O = new C0405e(c0966e2, z16, 1);
                c5155q2.m8525i0(m8497O);
                InterfaceC0680f0 interfaceC0680f022222 = (InterfaceC0680f0) m8497O;
                int i3022222 = i17;
                z17 = (i3022222 == 32) | ((i14 & 458752) == 131072);
                m8497O2 = c5155q2.m8497O();
                if (!z17) {
                }
                m8497O2 = new C0961Q(c12286i, c0966e2);
                c5155q2.m8525i0(m8497O2);
                C0961Q c0961q22222 = (C0961Q) m8497O2;
                InterfaceC11998d interfaceC11998d22222 = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
                m8520g2 = (i3022222 == 32) | c5155q2.m8520g(interfaceC11998d22222);
                m8497O3 = c5155q2.m8497O();
                if (!m8520g2) {
                }
                m8497O3 = new C0976o(c0966e2, interfaceC11998d22222);
                c5155q2.m8525i0(m8497O3);
                C0976o c0976o22222 = (C0976o) m8497O3;
                InterfaceC7738q m10239a22222 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f022222, enumC11999d0, z9, z8);
                InterfaceC6564c interfaceC6564c322222 = interfaceC6564c;
                if (enumC11999d0 == enumC11999d0222222) {
                }
                C7735n c7735n22222 = C7735n.f31624m;
                if (z9) {
                }
                int i3122222 = i22 | ((i14 >> 18) & 112);
                z18 = ((((i3122222 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i3122222 & 6) == i16) | ((((i3122222 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i3122222 & 48) == 32);
                m8497O4 = c5155q2.m8497O();
                if (!z18) {
                }
                m8497O4 = new C0975n(c0966e2, i18);
                c5155q2.m8525i0(m8497O4);
                C0966e c0966e4222222 = c0966e2;
                c0966e3 = c0966e4222222;
                c0962a2 = c0962a;
                AbstractC0653J.m1517d(interfaceC6564c322222, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e4222222, enumC11999d0, z9, z8, c0961q22222, c0966e2.f3458q, c0976o22222, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e4222222, null, null, new C0971j(c0966e4222222, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e22222, c5155q, 0);
            }
            z12 = z11;
            if ((i29 & 12582912) != 8388608) {
            }
            z13 = true;
            boolean z222222 = z12 | z13;
            if (((i23 & 14) ^ 6) > 4) {
            }
            if ((i23 & 6) != 4) {
            }
            z14 = true;
            boolean m8520g422222 = z222222 | z14 | c5155q.m8520g(interfaceC5040a2);
            if (((i29 & 458752) ^ 196608) <= 131072) {
            }
            if ((i29 & 196608) != 131072) {
            }
            z15 = true;
            m8520g = m8520g422222 | z15 | c5155q.m8520g(c10207e);
            Object m8497O9222222 = c5155q.m8497O();
            if (m8520g) {
            }
            i18 = i8;
            obj = obj2;
            i14 = i19;
            i15 = i25;
            i16 = 4;
            i17 = i20;
            c5155q2 = c5155q;
            c0946b = new C0946B(c0966e, enumC11999d0, c0253r0, z8, f9, c0974m, interfaceC6564c2, interfaceC5040a2, c7729h2, c7728g, i18, c12292o2, c10207e);
            c0966e2 = c0966e;
            interfaceC6564c = interfaceC6564c2;
            c5155q2.m8525i0(c0946b);
            InterfaceC5044e interfaceC5044e222222 = (InterfaceC5044e) c0946b;
            EnumC11999d0 enumC11999d02222222 = EnumC11999d0.f50656m;
            if (enumC11999d0 == enumC11999d02222222) {
            }
            m8522h = (((i22 ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i21 & 6) == i16) | c5155q2.m8522h(z16);
            m8497O = c5155q2.m8497O();
            Object obj3222222 = obj;
            if (!m8522h) {
            }
            m8497O = new C0405e(c0966e2, z16, 1);
            c5155q2.m8525i0(m8497O);
            InterfaceC0680f0 interfaceC0680f0222222 = (InterfaceC0680f0) m8497O;
            int i30222222 = i17;
            z17 = (i30222222 == 32) | ((i14 & 458752) == 131072);
            m8497O2 = c5155q2.m8497O();
            if (!z17) {
            }
            m8497O2 = new C0961Q(c12286i, c0966e2);
            c5155q2.m8525i0(m8497O2);
            C0961Q c0961q222222 = (C0961Q) m8497O2;
            InterfaceC11998d interfaceC11998d222222 = (InterfaceC11998d) c5155q2.m8530l(AbstractC12007g.f50680a);
            m8520g2 = (i30222222 == 32) | c5155q2.m8520g(interfaceC11998d222222);
            m8497O3 = c5155q2.m8497O();
            if (!m8520g2) {
            }
            m8497O3 = new C0976o(c0966e2, interfaceC11998d222222);
            c5155q2.m8525i0(m8497O3);
            C0976o c0976o222222 = (C0976o) m8497O3;
            InterfaceC7738q m10239a222222 = AbstractC6082c.m10239a(interfaceC7738q.mo483j(c0966e2.f3466y).mo483j(c0966e2.f3464w), interfaceC6564c, interfaceC0680f0222222, enumC11999d0, z9, z8);
            InterfaceC6564c interfaceC6564c3222222 = interfaceC6564c;
            if (enumC11999d0 == enumC11999d02222222) {
            }
            C7735n c7735n222222 = C7735n.f31624m;
            if (z9) {
            }
            int i31222222 = i22 | ((i14 >> 18) & 112);
            z18 = ((((i31222222 & 14) ^ 6) <= i16 && c5155q2.m8520g(c0966e2)) || (i31222222 & 6) == i16) | ((((i31222222 & 112) ^ 48) > 32 && c5155q2.m8516e(i18)) || (i31222222 & 48) == 32);
            m8497O4 = c5155q2.m8497O();
            if (!z18) {
            }
            m8497O4 = new C0975n(c0966e2, i18);
            c5155q2.m8525i0(m8497O4);
            C0966e c0966e42222222 = c0966e2;
            c0966e3 = c0966e42222222;
            c0962a2 = c0962a;
            AbstractC0653J.m1517d(interfaceC6564c3222222, AbstractC6098a.m10270a(AbstractC10102f.m16077y0(AbstractC0653J.m1526p(mo483j, (C0975n) m8497O4, c0966e2.f3463v, z8, (EnumC6458m) c5155q2.m8530l(AbstractC1652w0.f5732l), enumC11999d0, z9, c5155q2, 512 | i15 | ((i14 << 3) & 458752) | (i14 & 3670016)), c0966e42222222, enumC11999d0, z9, z8, c0961q222222, c0966e2.f3458q, c0976o222222, c5155q, 0).mo483j(new SuspendPointerInputElement(c0966e42222222, null, null, new C0971j(c0966e42222222, null), 6)), c0962a2, null), c0966e3.f3462u, interfaceC5044e222222, c5155q, 0);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0967f(interfaceC7738q, c0966e3, c0253r0, z8, enumC11999d0, c12286i, z9, i18, f8, c0974m, c0962a2, interfaceC5042c, c7728g, c7729h, c12292o, c6928a, i9, i10);
        }
    }

    /* renamed from: m */
    public static final void m7892m(C7365r c7365r, Collection collection, C5155q c5155q, int i8) {
        c5155q.m8509a0(1537894851);
        if ((((c5155q.m8524i(c7365r) ? 4 : 2) | i8 | (c5155q.m8524i(collection) ? 32 : 16)) & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean booleanValue = ((Boolean) c5155q.m8530l(AbstractC1555K0.f5456a)).booleanValue();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                C12391m c12391m = (C12391m) it.next();
                C6232y c6232y = c12391m.f52296t;
                boolean m8522h = c5155q.m8522h(booleanValue) | c5155q.m8524i(c7365r) | c5155q.m8524i(c12391m);
                Object m8497O = c5155q.m8497O();
                if (m8522h || m8497O == C5145l.f20694a) {
                    m8497O = new C0146t(c7365r, c12391m, booleanValue);
                    c5155q.m8525i0(m8497O);
                }
                AbstractC5157r.m8576c(c6232y, (InterfaceC5042c) m8497O, c5155q);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0140n(c7365r, collection, i8, 1);
        }
    }

    /* renamed from: n */
    public static final void m7893n(C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        C0252r c0252r = C0252r.f842c;
        int i8 = c5155q.f20740P;
        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, interfaceC7738q);
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j = C1390k.f4891b;
        C6491A c6491a = c5155q.f20741a;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
            c5155q.m8532m(c1388j);
        } else {
            c5155q.m8531l0();
        }
        AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c0252r);
        AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
        AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
        C1386i c1386i = C1390k.f4896g;
        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
            AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
        }
        c5155q.m8536q(true);
    }

    /* renamed from: o */
    public static final C12363D m7894o(Context context) {
        AbstractC5444k.m9028h(context, "context");
        C12363D c12363d = new C12363D(context);
        C12378T c12378t = c12363d.f52219v;
        c12378t.m19619a(new C0133g(c12378t));
        c12363d.f52219v.m19619a(new C0135i());
        c12363d.f52219v.m19619a(new C0148v());
        return c12363d;
    }

    /* renamed from: p */
    public static final ArrayList m7895p(List list, InterfaceC5040a interfaceC5040a) {
        if (!((Boolean) interfaceC5040a.mo15a()).booleanValue()) {
            return null;
        }
        C1846a0 c1846a0 = new C1846a0(2);
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i8 = 0; i8 < size; i8++) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list.get(i8);
            Object mo2102h = interfaceC0996I.mo2102h();
            AbstractC5444k.m9026f(mo2102h, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            C1836V0 m3879b = ((C1838W0) mo2102h).m3892i().m3879b(c1846a0);
            int m3890i = m3879b.m3890i();
            int m3890i2 = m3879b.m3890i();
            int m3888g = m3879b.m3888g();
            int m3888g2 = m3879b.m3888g();
            int min = Math.min(m3890i, 262142);
            int i9 = Integer.MAX_VALUE;
            int min2 = m3890i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(m3890i2, 262142);
            int m6475o = AbstractC3489c.m6475o(min2 == Integer.MAX_VALUE ? min : min2);
            if (m3888g2 != Integer.MAX_VALUE) {
                i9 = Math.min(m6475o, m3888g2);
            }
            arrayList.add(new C0911j(interfaceC0996I.mo2100d(AbstractC3489c.m6449b(min, min2, Math.min(m6475o, m3888g), i9)), m3879b.m3889h()));
        }
        return arrayList;
    }

    /* renamed from: q */
    public static final boolean m7896q(Object[] objArr, int i8, int i9, List list) {
        if (i9 == list.size()) {
            for (int i10 = 0; i10 < i9; i10++) {
                if (AbstractC5444k.m9023c(objArr[i8 + i10], list.get(i10))) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: r */
    public static final String m7897r(Object[] objArr, int i8, int i9, AbstractC1140i abstractC1140i) {
        StringBuilder sb = new StringBuilder((i9 * 3) + 2);
        sb.append("[");
        for (int i10 = 0; i10 < i9; i10++) {
            if (i10 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i8 + i10];
            if (obj == abstractC1140i) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String sb2 = sb.toString();
        AbstractC5444k.m9027g(sb2, "toString(...)");
        return sb2;
    }

    /* renamed from: t */
    public static C1326d m7898t(List list) {
        AbstractC5444k.m9028h(list, "builder");
        C1326d c1326d = (C1326d) list;
        c1326d.m2797m();
        c1326d.f4576o = true;
        return c1326d.f4575n > 0 ? c1326d : C1326d.f4573p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [F6.z] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* renamed from: u */
    public static final boolean m7899u(ArrayList arrayList) {
        Collection collection;
        long j8;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                collection = C1157z.f3959m;
            } else {
                collection = new ArrayList();
                Object obj = arrayList.get(0);
                int m2344g0 = AbstractC1148q.m2344g0(arrayList);
                int i8 = 0;
                while (i8 < m2344g0) {
                    i8++;
                    Object obj2 = arrayList.get(i8);
                    C3228p c3228p = (C3228p) obj2;
                    C3228p c3228p2 = (C3228p) obj;
                    collection.add(new C10333c(AbstractC10102f.m16042I(Math.abs(C10333c.m16533f(c3228p2.m5619e().m16541b()) - C10333c.m16533f(c3228p.m5619e().m16541b())), Math.abs(C10333c.m16534g(c3228p2.m5619e().m16541b()) - C10333c.m16534g(c3228p.m5619e().m16541b())))));
                    obj = obj2;
                }
            }
            if (collection.size() == 1) {
                j8 = ((C10333c) AbstractC1147p.m2299K0(collection)).f44133a;
            } else {
                if (collection.isEmpty()) {
                    throw new UnsupportedOperationException("Empty collection can't be reduced.");
                }
                Object m2299K0 = AbstractC1147p.m2299K0(collection);
                int m2344g02 = AbstractC1148q.m2344g0(collection);
                if (1 <= m2344g02) {
                    int i9 = 1;
                    while (true) {
                        m2299K0 = new C10333c(C10333c.m16537j(((C10333c) m2299K0).f44133a, ((C10333c) collection.get(i9)).f44133a));
                        if (i9 == m2344g02) {
                            break;
                        }
                        i9++;
                    }
                }
                j8 = ((C10333c) m2299K0).f44133a;
            }
            if (C10333c.m16534g(j8) >= C10333c.m16533f(j8)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: v */
    public static final void m7900v(int i8, int i9) {
        if (i8 <= 0 || i9 <= 0) {
            throw new IllegalArgumentException((i8 != i9 ? AbstractC0203L.m510k(i8, i9, "Both size ", " and step ", " must be greater than zero.") : AbstractC0203L.m513n("size ", i8, " must be greater than zero.")).toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0552x m7901x(Context context) {
        ProviderInfo providerInfo;
        C10679d c10679d;
        ApplicationInfo applicationInfo;
        C0027a c0532d = Build.VERSION.SDK_INT >= 28 ? new C0532d(5) : new C0027a(5);
        PackageManager packageManager = context.getPackageManager();
        AbstractC8970b.m15024i(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo != null) {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] mo36j = c0532d.mo36j(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : mo36j) {
                    arrayList.add(signature.toByteArray());
                }
                c10679d = new C10679d(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e3) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e3);
            }
            if (c10679d != null) {
                return null;
            }
            return new C0552x(new C0551w(context, c10679d));
        }
        c10679d = null;
        if (c10679d != null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y */
    public static InterfaceC2717d m7902y(InterfaceC2717d interfaceC2717d, InterfaceC2717d interfaceC2717d2, InterfaceC5044e interfaceC5044e) {
        AbstractC5444k.m9028h(interfaceC5044e, "<this>");
        if (interfaceC5044e instanceof AbstractC3095a) {
            return ((AbstractC3095a) interfaceC5044e).mo4m(interfaceC2717d2, interfaceC2717d);
        }
        InterfaceC2723j mo620h = interfaceC2717d2.mo620h();
        return mo620h == C2724k.f9706m ? new C2976b(interfaceC2717d2, interfaceC2717d, interfaceC5044e) : new C2977c(interfaceC2717d2, mo620h, interfaceC5044e, interfaceC2717d);
    }

    /* renamed from: z */
    public static final C0913l m7903z(Throwable th) {
        AbstractC5444k.m9028h(th, "exception");
        return new C0913l(th);
    }

    /* renamed from: O */
    public abstract View mo3730O(int i8);

    /* renamed from: P */
    public abstract boolean mo3731P();

    /* renamed from: s */
    public abstract int mo486s(int i8, EnumC6458m enumC6458m);

    /* renamed from: w */
    public abstract List mo4920w(String str, List list);
}
